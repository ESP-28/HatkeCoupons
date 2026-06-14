package com.buyhatke.coupons.domain.repository

import com.buyhatke.coupons.domain.model.Coupon
import com.buyhatke.coupons.util.NetworkResult

interface CouponRepository {
    suspend fun getCoupons(pos: Int): NetworkResult<List<Coupon>>
}
