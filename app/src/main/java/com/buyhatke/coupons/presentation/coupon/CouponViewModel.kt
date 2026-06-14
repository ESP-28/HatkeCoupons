package com.buyhatke.coupons.presentation.coupon

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.buyhatke.coupons.domain.model.Coupon
import com.buyhatke.coupons.domain.usecase.ApplyCouponsUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.receiveAsFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class CouponViewModel @Inject constructor(
    private val applyCoupons: ApplyCouponsUseCase,
) : ViewModel() {

    private val _progressState = MutableStateFlow<ProgressUiState>(ProgressUiState.Idle)
    val progressState: StateFlow<ProgressUiState> = _progressState.asStateFlow()

    private val _events = Channel<CouponEvent>(Channel.BUFFERED)
    val events = _events.receiveAsFlow()

    // Suspending bridge: BrowserActivity calls this to deliver JS results
    private var applyCallback: ((ApplyCouponsUseCase.ApplyResult) -> Unit)? = null

    fun startApplying(
        coupons: List<Coupon>,
        injectFn: (Coupon) -> Unit,
        awaitResult: suspend (Coupon) -> ApplyCouponsUseCase.ApplyResult,
    ) {
        viewModelScope.launch {
            applyCoupons.invoke(coupons) { coupon ->
                injectFn(coupon)
                awaitResult(coupon)
            }.collect { progress ->
                _progressState.value = ProgressUiState.InProgress(
                    coupons = progress.coupons,
                    bestSoFar = progress.bestSoFar,
                    applied = progress.applied,
                    total = progress.total,
                )
                if (progress.isComplete) {
                    _events.send(CouponEvent.ShowResult(progress.coupons, progress.bestSoFar))
                }
            }
        }
    }

    sealed class ProgressUiState {
        data object Idle : ProgressUiState()
        data class InProgress(
            val coupons: List<Coupon>,
            val bestSoFar: Coupon?,
            val applied: Int,
            val total: Int,
        ) : ProgressUiState()
    }

    sealed class CouponEvent {
        data class ShowResult(val coupons: List<Coupon>, val bestCoupon: Coupon?) : CouponEvent()
    }
}
