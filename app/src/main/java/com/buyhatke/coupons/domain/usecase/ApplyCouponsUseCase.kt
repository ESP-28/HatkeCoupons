package com.buyhatke.coupons.domain.usecase

import com.buyhatke.coupons.domain.model.Coupon
import com.buyhatke.coupons.domain.model.CouponState
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import javax.inject.Inject

/**
 * Orchestrates the coupon application sequence, emitting progress updates.
 * Actual DOM injection is handled by the WebView layer; this use case drives
 * the ordering and state transitions.
 */
class ApplyCouponsUseCase @Inject constructor(
    private val getBestCoupon: GetBestCouponUseCase
) {

    /**
     * Emits a sequence of [ApplyProgress] updates as each coupon is processed.
     * The [applyFn] suspending lambda performs the actual JS injection and returns the discount.
     */
    fun invoke(
        coupons: List<Coupon>,
        applyFn: suspend (Coupon) -> ApplyResult
    ): Flow<ApplyProgress> = flow {
        val mutable = coupons.map { it.copy(state = CouponState.PENDING) }.toMutableList()
        emit(ApplyProgress(mutable.toList(), null, 0, coupons.size))

        mutable.forEachIndexed { index, coupon ->
            // Mark as TRYING
            mutable[index] = coupon.copy(state = CouponState.TRYING)
            emit(ApplyProgress(mutable.toList(), getBestCoupon(mutable), index + 1, coupons.size))

            // Attempt application
            val result = applyFn(coupon)
            mutable[index] = when (result) {
                is ApplyResult.Success -> coupon.copy(
                    state = CouponState.SUCCESS,
                    appliedDiscount = result.discountAmount
                )
                is ApplyResult.Failure -> coupon.copy(state = CouponState.FAILED)
            }

            emit(ApplyProgress(mutable.toList(), getBestCoupon(mutable), index + 1, coupons.size))
        }

        // Final emission
        val best = getBestCoupon(mutable)
        emit(ApplyProgress(mutable.toList(), best, coupons.size, coupons.size, isComplete = true))
    }

    sealed class ApplyResult {
        data class Success(val discountAmount: Double) : ApplyResult()
        data class Failure(val reason: String) : ApplyResult()
    }

    data class ApplyProgress(
        val coupons: List<Coupon>,
        val bestSoFar: Coupon?,
        val applied: Int,
        val total: Int,
        val isComplete: Boolean = false
    )
}
