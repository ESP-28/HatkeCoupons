package com.buyhatke.coupons.presentation.browser

import android.util.Log
import android.webkit.JavascriptInterface
import java.lang.ref.WeakReference

/**
 * JavaScript-to-Kotlin bridge. All methods annotated with @JavascriptInterface are
 * callable from injected JS as `AndroidBridge.<methodName>(...)`.
 * Uses WeakReference to avoid leaking the Activity.
 */
class CouponBridge(listener: Listener) {

    private val weakListener = WeakReference(listener)

    @JavascriptInterface
    fun onCheckoutDetected(url: String) {
        Log.d(TAG, "Checkout detected at: $url")
        weakListener.get()?.onCheckoutDetected(url)
    }

    @JavascriptInterface
    fun onCouponApplySuccess(couponCode: String, discountText: String) {
        Log.d(TAG, "Coupon applied: $couponCode → discount: $discountText")
        weakListener.get()?.onCouponApplySuccess(couponCode, discountText)
    }

    @JavascriptInterface
    fun onCouponApplyError(couponCode: String, reason: String) {
        Log.d(TAG, "Coupon failed: $couponCode reason: $reason")
        weakListener.get()?.onCouponApplyError(couponCode, reason)
    }

    @JavascriptInterface
    fun onCartTotalRead(totalText: String) {
        Log.d(TAG, "Cart total: $totalText")
        weakListener.get()?.onCartTotalRead(totalText)
    }

    interface Listener {
        fun onCheckoutDetected(url: String)
        fun onCouponApplySuccess(couponCode: String, discountText: String)
        fun onCouponApplyError(couponCode: String, reason: String)
        fun onCartTotalRead(totalText: String)
    }

    companion object {
        const val BRIDGE_NAME = "AndroidBridge"
        private const val TAG = "CouponBridge"
    }
}
