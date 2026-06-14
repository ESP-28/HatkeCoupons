package com.buyhatke.coupons.presentation.browser

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.buyhatke.coupons.domain.model.Coupon
import com.buyhatke.coupons.domain.usecase.ApplyCouponsUseCase
import com.buyhatke.coupons.domain.usecase.FetchCouponsUseCase
import com.buyhatke.coupons.domain.usecase.GetBestCouponUseCase
import com.buyhatke.coupons.util.NetworkResult
import com.buyhatke.coupons.util.SiteDetector
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.CompletableDeferred
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.receiveAsFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class BrowserViewModel @Inject constructor(
    private val fetchCoupons: FetchCouponsUseCase,
    private val applyCoupons: ApplyCouponsUseCase,
    private val getBestCoupon: GetBestCouponUseCase,
) : ViewModel() {

    private val _uiState = MutableStateFlow<BrowserUiState>(BrowserUiState.Browsing)
    val uiState: StateFlow<BrowserUiState> = _uiState.asStateFlow()

    private val _events = Channel<BrowserEvent>(Channel.BUFFERED)
    val events = _events.receiveAsFlow()

    private var sitePos: Int = -1

    // Used to signal the JS injection result back to the coroutine waiting for it
    private var pendingCouponResult: CompletableDeferred<ApplyCouponsUseCase.ApplyResult>? = null

    fun setSitePos(pos: Int) { sitePos = pos }

    fun onCheckoutPageDetected() {
        if (_uiState.value !is BrowserUiState.CheckoutDetected) {
            _uiState.value = BrowserUiState.CheckoutDetected
            viewModelScope.launch { _events.send(BrowserEvent.ShowBubble) }
        }
    }

    fun onPageChanged(url: String) {
        val site = SiteDetector.detectSite(url)
        val isCheckout = SiteDetector.isCheckoutPage(url)
        if (isCheckout && site != SiteDetector.Site.UNKNOWN) {
            onCheckoutPageDetected()
        } else if (_uiState.value is BrowserUiState.CheckoutDetected) {
            _uiState.value = BrowserUiState.Browsing
            viewModelScope.launch { _events.send(BrowserEvent.HideBubble) }
        }
    }

    fun startCouponFlow() {
        if (sitePos < 0) return
        viewModelScope.launch {
            _uiState.value = BrowserUiState.FetchingCoupons
            when (val result = fetchCoupons(sitePos)) {
                is NetworkResult.Success -> {
                    val coupons = result.data
                    if (coupons.isEmpty()) {
                        _events.send(BrowserEvent.ShowNoCouponsMessage)
                        _uiState.value = BrowserUiState.CheckoutDetected
                        return@launch
                    }
                    _events.send(BrowserEvent.ShowCouponProgress(coupons))
                    _uiState.value = BrowserUiState.ApplyingCoupons
                }
                is NetworkResult.Error -> {
                    _uiState.value = BrowserUiState.CheckoutDetected
                    _events.send(BrowserEvent.ShowError(result.message))
                }
                is NetworkResult.Loading -> Unit
            }
        }
    }

    /** Called by BrowserActivity when JS reports a coupon was applied successfully. */
    fun onJsCouponSuccess(couponCode: String, discountText: String) {
        val discount = discountText.replace("[^0-9.]".toRegex(), "").toDoubleOrNull() ?: 0.0
        pendingCouponResult?.complete(ApplyCouponsUseCase.ApplyResult.Success(discount))
    }

    /** Called by BrowserActivity when JS reports a coupon failed. */
    fun onJsCouponError(couponCode: String, reason: String) {
        pendingCouponResult?.complete(ApplyCouponsUseCase.ApplyResult.Failure(reason))
    }

    /** Suspends until the JS bridge reports back for the given coupon. */
    suspend fun awaitCouponResult(): ApplyCouponsUseCase.ApplyResult {
        val deferred = CompletableDeferred<ApplyCouponsUseCase.ApplyResult>()
        pendingCouponResult = deferred
        return deferred.await().also { pendingCouponResult = null }
    }

    sealed class BrowserUiState {
        data object Browsing : BrowserUiState()
        data object CheckoutDetected : BrowserUiState()
        data object FetchingCoupons : BrowserUiState()
        data object ApplyingCoupons : BrowserUiState()
    }

    sealed class BrowserEvent {
        data object ShowBubble : BrowserEvent()
        data object HideBubble : BrowserEvent()
        data class ShowCouponProgress(val coupons: List<Coupon>) : BrowserEvent()
        data class ShowError(val message: String) : BrowserEvent()
        data object ShowNoCouponsMessage : BrowserEvent()
    }
}
