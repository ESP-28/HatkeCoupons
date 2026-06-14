package com.buyhatke.coupons.util;

/**
 * Generates JavaScript snippets for coupon operations inside the WebView.
 * All scripts are wrapped in try/catch and report back via AndroidBridge.
 */
@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u00c6\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u000e\u0010\t\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u0004R\u0011\u0010\u0003\u001a\u00020\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006R\u0011\u0010\u0007\u001a\u00020\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0006\u00a8\u0006\u000b"}, d2 = {"Lcom/buyhatke/coupons/util/CouponJsInjector;", "", "()V", "CHECKOUT_OBSERVER_JS", "", "getCHECKOUT_OBSERVER_JS", "()Ljava/lang/String;", "READ_CART_TOTAL_JS", "getREAD_CART_TOTAL_JS", "buildApplyCouponJs", "couponCode", "app_debug"})
public final class CouponJsInjector {
    
    /**
     * Mutation observer script — injected on every page load.
     * Calls AndroidBridge.onCheckoutDetected() when checkout DOM elements appear.
     */
    @org.jetbrains.annotations.NotNull()
    private static final java.lang.String CHECKOUT_OBSERVER_JS = null;
    
    /**
     * Reads the current cart total from the page DOM.
     */
    @org.jetbrains.annotations.NotNull()
    private static final java.lang.String READ_CART_TOTAL_JS = null;
    @org.jetbrains.annotations.NotNull()
    public static final com.buyhatke.coupons.util.CouponJsInjector INSTANCE = null;
    
    private CouponJsInjector() {
        super();
    }
    
    /**
     * Mutation observer script — injected on every page load.
     * Calls AndroidBridge.onCheckoutDetected() when checkout DOM elements appear.
     */
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String getCHECKOUT_OBSERVER_JS() {
        return null;
    }
    
    /**
     * Applies a coupon code to the cart.
     * Tries multiple common DOM selector patterns in a fallback chain.
     * Reports result via AndroidBridge.onCouponApplySuccess/Error.
     */
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String buildApplyCouponJs(@org.jetbrains.annotations.NotNull()
    java.lang.String couponCode) {
        return null;
    }
    
    /**
     * Reads the current cart total from the page DOM.
     */
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String getREAD_CART_TOTAL_JS() {
        return null;
    }
}