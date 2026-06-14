package com.buyhatke.coupons.domain.usecase

import com.buyhatke.coupons.domain.model.Coupon
import com.buyhatke.coupons.domain.model.CouponState
import javax.inject.Inject

class GetBestCouponUseCase @Inject constructor() {

    /**
     * Returns the coupon with the highest applied discount from the list of tried coupons.
     * Only considers coupons that have state SUCCESS and appliedDiscount > 0.
     */
    operator fun invoke(coupons: List<Coupon>): Coupon? =
        coupons
            .filter { it.state == CouponState.SUCCESS && it.appliedDiscount > 0 }
            .maxByOrNull { it.appliedDiscount }
            ?: coupons.filter { it.state == CouponState.SUCCESS }.firstOrNull()
}
