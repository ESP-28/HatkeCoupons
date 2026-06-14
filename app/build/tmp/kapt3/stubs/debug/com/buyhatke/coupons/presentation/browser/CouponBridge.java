package com.buyhatke.coupons.presentation.browser;

import android.util.Log;
import android.webkit.JavascriptInterface;
import java.lang.ref.WeakReference;

/**
 * JavaScript-to-Kotlin bridge. All methods annotated with @JavascriptInterface are
 * callable from injected JS as `AndroidBridge.<methodName>(...)`.
 * Uses WeakReference to avoid leaking the Activity.
 */
@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\u0018\u0000 \u00132\u00020\u0001:\u0002\u0013\u0014B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0007J\u0010\u0010\f\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\u000bH\u0007J\u0018\u0010\u000e\u001a\u00020\t2\u0006\u0010\u000f\u001a\u00020\u000b2\u0006\u0010\u0010\u001a\u00020\u000bH\u0007J\u0018\u0010\u0011\u001a\u00020\t2\u0006\u0010\u000f\u001a\u00020\u000b2\u0006\u0010\u0012\u001a\u00020\u000bH\u0007R\u001c\u0010\u0005\u001a\u0010\u0012\f\u0012\n \u0007*\u0004\u0018\u00010\u00030\u00030\u0006X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0015"}, d2 = {"Lcom/buyhatke/coupons/presentation/browser/CouponBridge;", "", "listener", "Lcom/buyhatke/coupons/presentation/browser/CouponBridge$Listener;", "(Lcom/buyhatke/coupons/presentation/browser/CouponBridge$Listener;)V", "weakListener", "Ljava/lang/ref/WeakReference;", "kotlin.jvm.PlatformType", "onCartTotalRead", "", "totalText", "", "onCheckoutDetected", "url", "onCouponApplyError", "couponCode", "reason", "onCouponApplySuccess", "discountText", "Companion", "Listener", "app_debug"})
public final class CouponBridge {
    @org.jetbrains.annotations.NotNull()
    private final java.lang.ref.WeakReference<com.buyhatke.coupons.presentation.browser.CouponBridge.Listener> weakListener = null;
    @org.jetbrains.annotations.NotNull()
    public static final java.lang.String BRIDGE_NAME = "AndroidBridge";
    @org.jetbrains.annotations.NotNull()
    private static final java.lang.String TAG = "CouponBridge";
    @org.jetbrains.annotations.NotNull()
    public static final com.buyhatke.coupons.presentation.browser.CouponBridge.Companion Companion = null;
    
    public CouponBridge(@org.jetbrains.annotations.NotNull()
    com.buyhatke.coupons.presentation.browser.CouponBridge.Listener listener) {
        super();
    }
    
    @android.webkit.JavascriptInterface()
    public final void onCheckoutDetected(@org.jetbrains.annotations.NotNull()
    java.lang.String url) {
    }
    
    @android.webkit.JavascriptInterface()
    public final void onCouponApplySuccess(@org.jetbrains.annotations.NotNull()
    java.lang.String couponCode, @org.jetbrains.annotations.NotNull()
    java.lang.String discountText) {
    }
    
    @android.webkit.JavascriptInterface()
    public final void onCouponApplyError(@org.jetbrains.annotations.NotNull()
    java.lang.String couponCode, @org.jetbrains.annotations.NotNull()
    java.lang.String reason) {
    }
    
    @android.webkit.JavascriptInterface()
    public final void onCartTotalRead(@org.jetbrains.annotations.NotNull()
    java.lang.String totalText) {
    }
    
    @kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082T\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0006"}, d2 = {"Lcom/buyhatke/coupons/presentation/browser/CouponBridge$Companion;", "", "()V", "BRIDGE_NAME", "", "TAG", "app_debug"})
    public static final class Companion {
        
        private Companion() {
            super();
        }
    }
    
    @kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u0005H&J\u0018\u0010\b\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\u0005H&J\u0018\u0010\u000b\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\u0005H&\u00a8\u0006\r"}, d2 = {"Lcom/buyhatke/coupons/presentation/browser/CouponBridge$Listener;", "", "onCartTotalRead", "", "totalText", "", "onCheckoutDetected", "url", "onCouponApplyError", "couponCode", "reason", "onCouponApplySuccess", "discountText", "app_debug"})
    public static abstract interface Listener {
        
        public abstract void onCheckoutDetected(@org.jetbrains.annotations.NotNull()
        java.lang.String url);
        
        public abstract void onCouponApplySuccess(@org.jetbrains.annotations.NotNull()
        java.lang.String couponCode, @org.jetbrains.annotations.NotNull()
        java.lang.String discountText);
        
        public abstract void onCouponApplyError(@org.jetbrains.annotations.NotNull()
        java.lang.String couponCode, @org.jetbrains.annotations.NotNull()
        java.lang.String reason);
        
        public abstract void onCartTotalRead(@org.jetbrains.annotations.NotNull()
        java.lang.String totalText);
    }
}