package com.buyhatke.coupons.data.api

import com.buyhatke.coupons.data.model.CouponResponseDto
import com.buyhatke.coupons.util.Constants
import retrofit2.http.GET
import retrofit2.http.Query

interface CouponApiService {

    @GET(Constants.COUPON_ENDPOINT)
    suspend fun getCoupons(@Query("pos") pos: Int): CouponResponseDto
}
