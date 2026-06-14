package com.buyhatke.coupons.data.model

import com.squareup.moshi.Json
import com.squareup.moshi.JsonClass

/**
 * DTO for a single coupon from the BuyHatke API.
 * Fields marked nullable to handle missing/partial responses gracefully.
 */
@JsonClass(generateAdapter = true)
data class CouponDto(
    @Json(name = "coupon_code") val couponCode: String?,
    @Json(name = "code") val code: String?,
    @Json(name = "title") val title: String?,
    @Json(name = "description") val description: String?,
    @Json(name = "desc") val desc: String?,
    @Json(name = "discount") val discount: String?,
    @Json(name = "discount_amount") val discountAmount: String?,
    @Json(name = "min_cart_value") val minCartValue: String?,
    @Json(name = "min_amount") val minAmount: String?,
    @Json(name = "expiry") val expiry: String?,
    @Json(name = "expiry_date") val expiryDate: String?,
    @Json(name = "type") val type: String?,
    @Json(name = "category") val category: String?,
    @Json(name = "store") val store: String?,
    @Json(name = "id") val id: String?,
) {
    /** Resolves the actual coupon code across various field name conventions. */
    val resolvedCode: String
        get() = couponCode?.takeIf { it.isNotBlank() }
            ?: code?.takeIf { it.isNotBlank() }
            ?: ""

    /** Resolves the display description. */
    val resolvedDescription: String
        get() = description?.takeIf { it.isNotBlank() }
            ?: title?.takeIf { it.isNotBlank() }
            ?: desc?.takeIf { it.isNotBlank() }
            ?: ""

    /** Resolves minimum cart value across field names. */
    val resolvedMinCartValue: String
        get() = minCartValue?.takeIf { it.isNotBlank() }
            ?: minAmount?.takeIf { it.isNotBlank() }
            ?: "0"

    /** Resolves discount value across field names. */
    val resolvedDiscount: String
        get() = discount?.takeIf { it.isNotBlank() }
            ?: discountAmount?.takeIf { it.isNotBlank() }
            ?: "0"

    /** Resolves expiry date across field names. */
    val resolvedExpiry: String
        get() = expiryDate?.takeIf { it.isNotBlank() }
            ?: expiry?.takeIf { it.isNotBlank() }
            ?: ""
}
