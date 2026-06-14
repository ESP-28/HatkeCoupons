package com.buyhatke.coupons.domain.usecase

import com.buyhatke.coupons.domain.model.Coupon
import com.buyhatke.coupons.domain.repository.CouponRepository
import com.buyhatke.coupons.util.NetworkResult
import javax.inject.Inject

class FetchCouponsUseCase @Inject constructor(
    private val repository: CouponRepository
) {
    suspend operator fun invoke(pos: Int): NetworkResult<List<Coupon>> =
        repository.getCoupons(pos)
}
