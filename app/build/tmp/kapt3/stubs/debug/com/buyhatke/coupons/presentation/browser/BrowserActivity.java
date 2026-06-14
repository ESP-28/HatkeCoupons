package com.buyhatke.coupons.presentation.browser;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.provider.Settings;
import android.util.Log;
import android.view.View;
import android.webkit.WebChromeClient;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import androidx.appcompat.app.AlertDialog;
import androidx.lifecycle.Lifecycle;
import androidx.localbroadcastmanager.content.LocalBroadcastManager;
import com.buyhatke.coupons.R;
import com.buyhatke.coupons.databinding.ActivityBrowserBinding;
import com.buyhatke.coupons.domain.model.Coupon;
import com.buyhatke.coupons.domain.usecase.ApplyCouponsUseCase;
import com.buyhatke.coupons.presentation.common.BaseActivity;
import com.buyhatke.coupons.presentation.coupon.CouponProgressBottomSheet;
import com.buyhatke.coupons.presentation.overlay.FloatingBubbleService;
import com.buyhatke.coupons.util.Constants;
import com.buyhatke.coupons.util.CouponJsInjector;
import com.buyhatke.coupons.util.SiteDetector;
import dagger.hilt.android.AndroidEntryPoint;
import kotlinx.coroutines.Dispatchers;

@dagger.hilt.android.AndroidEntryPoint()
@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\b\u0005\b\u0007\u0018\u0000 32\u00020\u00012\u00020\u00022\u00020\u0003:\u0003345B\u0005\u00a2\u0006\u0002\u0010\u0004J\b\u0010\u0011\u001a\u00020\u0012H\u0002J\b\u0010\u0013\u001a\u00020\u0012H\u0002J\u0010\u0010\u0014\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u0016H\u0002J\b\u0010\u0017\u001a\u00020\u0012H\u0002J\u0010\u0010\u0018\u001a\u00020\u00122\u0006\u0010\u0019\u001a\u00020\u001aH\u0016J\u0010\u0010\u001b\u001a\u00020\u00122\u0006\u0010\u001c\u001a\u00020\u0016H\u0016J\u0010\u0010\u001d\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u0016H\u0016J\u0018\u0010\u001e\u001a\u00020\u00122\u0006\u0010\u001f\u001a\u00020\u00162\u0006\u0010 \u001a\u00020\u0016H\u0016J\u0018\u0010!\u001a\u00020\u00122\u0006\u0010\u001f\u001a\u00020\u00162\u0006\u0010\"\u001a\u00020\u0016H\u0016J\u0012\u0010#\u001a\u00020\u00122\b\u0010$\u001a\u0004\u0018\u00010%H\u0014J\b\u0010&\u001a\u00020\u0012H\u0014J\b\u0010\'\u001a\u00020\u0012H\u0014J\b\u0010(\u001a\u00020\u0012H\u0014J\b\u0010)\u001a\u00020\u0012H\u0002J\u0018\u0010*\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010+\u001a\u00020,H\u0002J\b\u0010-\u001a\u00020\u0012H\u0002J\b\u0010.\u001a\u00020\u0012H\u0002J\u0016\u0010/\u001a\u00020\u00122\f\u00100\u001a\b\u0012\u0004\u0012\u00020\u001a01H\u0002J\b\u00102\u001a\u00020\u0012H\u0002R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082.\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082.\u00a2\u0006\u0002\n\u0000R\u001b\u0010\u000b\u001a\u00020\f8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\r\u0010\u000e\u00a8\u00066"}, d2 = {"Lcom/buyhatke/coupons/presentation/browser/BrowserActivity;", "Lcom/buyhatke/coupons/presentation/common/BaseActivity;", "Lcom/buyhatke/coupons/presentation/browser/CouponBridge$Listener;", "Lcom/buyhatke/coupons/presentation/coupon/CouponProgressBottomSheet$Callback;", "()V", "binding", "Lcom/buyhatke/coupons/databinding/ActivityBrowserBinding;", "bubbleTapReceiver", "Landroid/content/BroadcastReceiver;", "localBroadcastManager", "Landroidx/localbroadcastmanager/content/LocalBroadcastManager;", "viewModel", "Lcom/buyhatke/coupons/presentation/browser/BrowserViewModel;", "getViewModel", "()Lcom/buyhatke/coupons/presentation/browser/BrowserViewModel;", "viewModel$delegate", "Lkotlin/Lazy;", "destroyWebView", "", "hideBubble", "loadUrl", "url", "", "observeViewModel", "onApplyCoupon", "coupon", "Lcom/buyhatke/coupons/domain/model/Coupon;", "onCartTotalRead", "totalText", "onCheckoutDetected", "onCouponApplyError", "couponCode", "reason", "onCouponApplySuccess", "discountText", "onCreate", "savedInstanceState", "Landroid/os/Bundle;", "onDestroy", "onStart", "onStop", "requestOverlayPermission", "setupToolbar", "sitePos", "", "setupWebView", "showBubble", "showCouponProgress", "coupons", "", "stopBubbleService", "Companion", "HatkeWebChromeClient", "HatkeWebViewClient", "app_debug"})
public final class BrowserActivity extends com.buyhatke.coupons.presentation.common.BaseActivity implements com.buyhatke.coupons.presentation.browser.CouponBridge.Listener, com.buyhatke.coupons.presentation.coupon.CouponProgressBottomSheet.Callback {
    private com.buyhatke.coupons.databinding.ActivityBrowserBinding binding;
    @org.jetbrains.annotations.NotNull()
    private final kotlin.Lazy viewModel$delegate = null;
    private androidx.localbroadcastmanager.content.LocalBroadcastManager localBroadcastManager;
    @org.jetbrains.annotations.NotNull()
    private final android.content.BroadcastReceiver bubbleTapReceiver = null;
    @org.jetbrains.annotations.NotNull()
    public static final java.lang.String EXTRA_URL = "extra_url";
    @org.jetbrains.annotations.NotNull()
    public static final java.lang.String EXTRA_SITE_POS = "extra_site_pos";
    @org.jetbrains.annotations.NotNull()
    private static final java.lang.String TAG = "BrowserActivity";
    @org.jetbrains.annotations.NotNull()
    public static final com.buyhatke.coupons.presentation.browser.BrowserActivity.Companion Companion = null;
    
    public BrowserActivity() {
        super();
    }
    
    private final com.buyhatke.coupons.presentation.browser.BrowserViewModel getViewModel() {
        return null;
    }
    
    @java.lang.Override()
    protected void onCreate(@org.jetbrains.annotations.Nullable()
    android.os.Bundle savedInstanceState) {
    }
    
    @java.lang.Override()
    protected void onStart() {
    }
    
    @java.lang.Override()
    protected void onStop() {
    }
    
    @java.lang.Override()
    protected void onDestroy() {
    }
    
    private final void setupToolbar(java.lang.String url, int sitePos) {
    }
    
    @kotlin.Suppress(names = {"SetJavaScriptEnabled"})
    private final void setupWebView() {
    }
    
    private final void loadUrl(java.lang.String url) {
    }
    
    private final void observeViewModel() {
    }
    
    private final void showBubble() {
    }
    
    private final void hideBubble() {
    }
    
    private final void stopBubbleService() {
    }
    
    private final void requestOverlayPermission() {
    }
    
    private final void showCouponProgress(java.util.List<com.buyhatke.coupons.domain.model.Coupon> coupons) {
    }
    
    /**
     * Called by CouponProgressBottomSheet when it needs to inject a coupon.
     */
    @java.lang.Override()
    public void onApplyCoupon(@org.jetbrains.annotations.NotNull()
    com.buyhatke.coupons.domain.model.Coupon coupon) {
    }
    
    @java.lang.Override()
    public void onCheckoutDetected(@org.jetbrains.annotations.NotNull()
    java.lang.String url) {
    }
    
    @java.lang.Override()
    public void onCouponApplySuccess(@org.jetbrains.annotations.NotNull()
    java.lang.String couponCode, @org.jetbrains.annotations.NotNull()
    java.lang.String discountText) {
    }
    
    @java.lang.Override()
    public void onCouponApplyError(@org.jetbrains.annotations.NotNull()
    java.lang.String couponCode, @org.jetbrains.annotations.NotNull()
    java.lang.String reason) {
    }
    
    @java.lang.Override()
    public void onCartTotalRead(@org.jetbrains.annotations.NotNull()
    java.lang.String totalText) {
    }
    
    private final void destroyWebView() {
    }
    
    @kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0082T\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0007"}, d2 = {"Lcom/buyhatke/coupons/presentation/browser/BrowserActivity$Companion;", "", "()V", "EXTRA_SITE_POS", "", "EXTRA_URL", "TAG", "app_debug"})
    public static final class Companion {
        
        private Companion() {
            super();
        }
    }
    
    @kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0082\u0004\u0018\u00002\u00020\u0001B\u0005\u00a2\u0006\u0002\u0010\u0002J\u0018\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0016J\u0018\u0010\t\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u000bH\u0016\u00a8\u0006\f"}, d2 = {"Lcom/buyhatke/coupons/presentation/browser/BrowserActivity$HatkeWebChromeClient;", "Landroid/webkit/WebChromeClient;", "(Lcom/buyhatke/coupons/presentation/browser/BrowserActivity;)V", "onProgressChanged", "", "view", "Landroid/webkit/WebView;", "newProgress", "", "onReceivedTitle", "title", "", "app_debug"})
    final class HatkeWebChromeClient extends android.webkit.WebChromeClient {
        
        public HatkeWebChromeClient() {
            super();
        }
        
        @java.lang.Override()
        public void onProgressChanged(@org.jetbrains.annotations.NotNull()
        android.webkit.WebView view, int newProgress) {
        }
        
        @java.lang.Override()
        public void onReceivedTitle(@org.jetbrains.annotations.NotNull()
        android.webkit.WebView view, @org.jetbrains.annotations.NotNull()
        java.lang.String title) {
        }
    }
    
    @kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\b\u0082\u0004\u0018\u00002\u00020\u0001B\u0005\u00a2\u0006\u0002\u0010\u0002J\u0018\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0016J\"\u0010\t\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\b\u0010\n\u001a\u0004\u0018\u00010\u000bH\u0016J \u0010\f\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H\u0016J\u0018\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\u000eH\u0016J\u0018\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0017\u00a8\u0006\u0013"}, d2 = {"Lcom/buyhatke/coupons/presentation/browser/BrowserActivity$HatkeWebViewClient;", "Landroid/webkit/WebViewClient;", "(Lcom/buyhatke/coupons/presentation/browser/BrowserActivity;)V", "onPageFinished", "", "view", "Landroid/webkit/WebView;", "url", "", "onPageStarted", "favicon", "Landroid/graphics/Bitmap;", "onReceivedError", "request", "Landroid/webkit/WebResourceRequest;", "error", "Landroid/webkit/WebResourceError;", "shouldOverrideUrlLoading", "", "app_debug"})
    final class HatkeWebViewClient extends android.webkit.WebViewClient {
        
        public HatkeWebViewClient() {
            super();
        }
        
        @java.lang.Override()
        public void onPageStarted(@org.jetbrains.annotations.NotNull()
        android.webkit.WebView view, @org.jetbrains.annotations.NotNull()
        java.lang.String url, @org.jetbrains.annotations.Nullable()
        android.graphics.Bitmap favicon) {
        }
        
        @java.lang.Override()
        public void onPageFinished(@org.jetbrains.annotations.NotNull()
        android.webkit.WebView view, @org.jetbrains.annotations.NotNull()
        java.lang.String url) {
        }
        
        @java.lang.Override()
        public void onReceivedError(@org.jetbrains.annotations.NotNull()
        android.webkit.WebView view, @org.jetbrains.annotations.NotNull()
        android.webkit.WebResourceRequest request, @org.jetbrains.annotations.NotNull()
        android.webkit.WebResourceError error) {
        }
        
        @java.lang.Override()
        @java.lang.Deprecated()
        public boolean shouldOverrideUrlLoading(@org.jetbrains.annotations.NotNull()
        android.webkit.WebView view, @org.jetbrains.annotations.NotNull()
        java.lang.String url) {
            return false;
        }
        
        @java.lang.Override()
        public boolean shouldOverrideUrlLoading(@org.jetbrains.annotations.NotNull()
        android.webkit.WebView view, @org.jetbrains.annotations.NotNull()
        android.webkit.WebResourceRequest request) {
            return false;
        }
    }
}