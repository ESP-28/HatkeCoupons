package com.buyhatke.coupons.domain.model

import android.os.Parcelable
import kotlinx.parcelize.Parcelize

/** Domain model representing a single coupon. Parcelable for passing across Activity/Fragment boundaries. */
@Parcelize
data class Coupon(
    val code: String,
    val description: String,
    val discountRaw: String,
    val discountAmount: Double,
    val minCartValue: Double,
    val expiryDate: String,
    val type: String,
    val category: String,
    val state: CouponState = CouponState.PENDING,
    val appliedDiscount: Double = 0.0,
) : Parcelable

/** The current state of a coupon during the application flow. */
enum class CouponState { PENDING, TRYING, SUCCESS, FAILED }
