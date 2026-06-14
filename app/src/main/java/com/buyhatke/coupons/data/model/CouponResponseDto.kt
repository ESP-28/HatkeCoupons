package com.buyhatke.coupons.data.model

import com.squareup.moshi.Json
import com.squareup.moshi.JsonClass

/**
 * Top-level API response wrapper. Tries several common envelope shapes so the app
 * works even if the API changes its structure slightly.
 */
@JsonClass(generateAdapter = true)
data class CouponResponseDto(
    @Json(name = "status") val status: String?,
    @Json(name = "message") val message: String?,
    // Common response envelope keys — API may use any of these
    @Json(name = "coupons") val coupons: List<CouponDto>?,
    @Json(name = "data") val data: List<CouponDto>?,
    @Json(name = "result") val result: List<CouponDto>?,
    @Json(name = "coupon_list") val couponListRaw: List<CouponDto>?,
) {
    /**
     * Returns the coupon list regardless of which envelope key the server used.
     * Falls back to an empty list rather than null.
     */
    fun getCouponList(): List<CouponDto> =
        coupons?.takeIf { it.isNotEmpty() }
            ?: data?.takeIf { it.isNotEmpty() }
            ?: result?.takeIf { it.isNotEmpty() }
            ?: couponListRaw?.takeIf { it.isNotEmpty() }
            ?: emptyList()
}
