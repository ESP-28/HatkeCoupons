package com.buyhatke.coupons.presentation.browser;

import androidx.lifecycle.ViewModel;
import com.buyhatke.coupons.domain.model.Coupon;
import com.buyhatke.coupons.domain.usecase.ApplyCouponsUseCase;
import com.buyhatke.coupons.domain.usecase.FetchCouponsUseCase;
import com.buyhatke.coupons.domain.usecase.GetBestCouponUseCase;
import com.buyhatke.coupons.util.NetworkResult;
import com.buyhatke.coupons.util.SiteDetector;
import dagger.hilt.android.lifecycle.HiltViewModel;
import kotlinx.coroutines.flow.StateFlow;
import javax.inject.Inject;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u000b\b\u0007\u0018\u00002\u00020\u0001:\u0002+,B\u001f\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u00a2\u0006\u0002\u0010\bJ\u000e\u0010\u001c\u001a\u00020\u0015H\u0086@\u00a2\u0006\u0002\u0010\u001dJ\u0006\u0010\u001e\u001a\u00020\u001fJ\u0016\u0010 \u001a\u00020\u001f2\u0006\u0010!\u001a\u00020\"2\u0006\u0010#\u001a\u00020\"J\u0016\u0010$\u001a\u00020\u001f2\u0006\u0010!\u001a\u00020\"2\u0006\u0010%\u001a\u00020\"J\u000e\u0010&\u001a\u00020\u001f2\u0006\u0010\'\u001a\u00020\"J\u000e\u0010(\u001a\u00020\u001f2\u0006\u0010)\u001a\u00020\u0017J\u0006\u0010*\u001a\u00020\u001fR\u0014\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\nX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0014\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\rX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0017\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0010\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0016\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\u0015\u0018\u00010\u0014X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0017X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0017\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0019\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001b\u00a8\u0006-"}, d2 = {"Lcom/buyhatke/coupons/presentation/browser/BrowserViewModel;", "Landroidx/lifecycle/ViewModel;", "fetchCoupons", "Lcom/buyhatke/coupons/domain/usecase/FetchCouponsUseCase;", "applyCoupons", "Lcom/buyhatke/coupons/domain/usecase/ApplyCouponsUseCase;", "getBestCoupon", "Lcom/buyhatke/coupons/domain/usecase/GetBestCouponUseCase;", "(Lcom/buyhatke/coupons/domain/usecase/FetchCouponsUseCase;Lcom/buyhatke/coupons/domain/usecase/ApplyCouponsUseCase;Lcom/buyhatke/coupons/domain/usecase/GetBestCouponUseCase;)V", "_events", "Lkotlinx/coroutines/channels/Channel;", "Lcom/buyhatke/coupons/presentation/browser/BrowserViewModel$BrowserEvent;", "_uiState", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lcom/buyhatke/coupons/presentation/browser/BrowserViewModel$BrowserUiState;", "events", "Lkotlinx/coroutines/flow/Flow;", "getEvents", "()Lkotlinx/coroutines/flow/Flow;", "pendingCouponResult", "Lkotlinx/coroutines/CompletableDeferred;", "Lcom/buyhatke/coupons/domain/usecase/ApplyCouponsUseCase$ApplyResult;", "sitePos", "", "uiState", "Lkotlinx/coroutines/flow/StateFlow;", "getUiState", "()Lkotlinx/coroutines/flow/StateFlow;", "awaitCouponResult", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "onCheckoutPageDetected", "", "onJsCouponError", "couponCode", "", "reason", "onJsCouponSuccess", "discountText", "onPageChanged", "url", "setSitePos", "pos", "startCouponFlow", "BrowserEvent", "BrowserUiState", "app_debug"})
@dagger.hilt.android.lifecycle.HiltViewModel()
public final class BrowserViewModel extends androidx.lifecycle.ViewModel {
    @org.jetbrains.annotations.NotNull()
    private final com.buyhatke.coupons.domain.usecase.FetchCouponsUseCase fetchCoupons = null;
    @org.jetbrains.annotations.NotNull()
    private final com.buyhatke.coupons.domain.usecase.ApplyCouponsUseCase applyCoupons = null;
    @org.jetbrains.annotations.NotNull()
    private final com.buyhatke.coupons.domain.usecase.GetBestCouponUseCase getBestCoupon = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.MutableStateFlow<com.buyhatke.coupons.presentation.browser.BrowserViewModel.BrowserUiState> _uiState = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.StateFlow<com.buyhatke.coupons.presentation.browser.BrowserViewModel.BrowserUiState> uiState = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.channels.Channel<com.buyhatke.coupons.presentation.browser.BrowserViewModel.BrowserEvent> _events = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.Flow<com.buyhatke.coupons.presentation.browser.BrowserViewModel.BrowserEvent> events = null;
    private int sitePos = -1;
    @org.jetbrains.annotations.Nullable()
    private kotlinx.coroutines.CompletableDeferred<com.buyhatke.coupons.domain.usecase.ApplyCouponsUseCase.ApplyResult> pendingCouponResult;
    
    @javax.inject.Inject()
    public BrowserViewModel(@org.jetbrains.annotations.NotNull()
    com.buyhatke.coupons.domain.usecase.FetchCouponsUseCase fetchCoupons, @org.jetbrains.annotations.NotNull()
    com.buyhatke.coupons.domain.usecase.ApplyCouponsUseCase applyCoupons, @org.jetbrains.annotations.NotNull()
    com.buyhatke.coupons.domain.usecase.GetBestCouponUseCase getBestCoupon) {
        super();
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.StateFlow<com.buyhatke.coupons.presentation.browser.BrowserViewModel.BrowserUiState> getUiState() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.Flow<com.buyhatke.coupons.presentation.browser.BrowserViewModel.BrowserEvent> getEvents() {
        return null;
    }
    
    public final void setSitePos(int pos) {
    }
    
    public final void onCheckoutPageDetected() {
    }
    
    public final void onPageChanged(@org.jetbrains.annotations.NotNull()
    java.lang.String url) {
    }
    
    public final void startCouponFlow() {
    }
    
    /**
     * Called by BrowserActivity when JS reports a coupon was applied successfully.
     */
    public final void onJsCouponSuccess(@org.jetbrains.annotations.NotNull()
    java.lang.String couponCode, @org.jetbrains.annotations.NotNull()
    java.lang.String discountText) {
    }
    
    /**
     * Called by BrowserActivity when JS reports a coupon failed.
     */
    public final void onJsCouponError(@org.jetbrains.annotations.NotNull()
    java.lang.String couponCode, @org.jetbrains.annotations.NotNull()
    java.lang.String reason) {
    }
    
    /**
     * Suspends until the JS bridge reports back for the given coupon.
     */
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object awaitCouponResult(@org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super com.buyhatke.coupons.domain.usecase.ApplyCouponsUseCase.ApplyResult> $completion) {
        return null;
    }
    
    @kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0005\u0003\u0004\u0005\u0006\u0007B\u0007\b\u0004\u00a2\u0006\u0002\u0010\u0002\u0082\u0001\u0005\b\t\n\u000b\f\u00a8\u0006\r"}, d2 = {"Lcom/buyhatke/coupons/presentation/browser/BrowserViewModel$BrowserEvent;", "", "()V", "HideBubble", "ShowBubble", "ShowCouponProgress", "ShowError", "ShowNoCouponsMessage", "Lcom/buyhatke/coupons/presentation/browser/BrowserViewModel$BrowserEvent$HideBubble;", "Lcom/buyhatke/coupons/presentation/browser/BrowserViewModel$BrowserEvent$ShowBubble;", "Lcom/buyhatke/coupons/presentation/browser/BrowserViewModel$BrowserEvent$ShowCouponProgress;", "Lcom/buyhatke/coupons/presentation/browser/BrowserViewModel$BrowserEvent$ShowError;", "Lcom/buyhatke/coupons/presentation/browser/BrowserViewModel$BrowserEvent$ShowNoCouponsMessage;", "app_debug"})
    public static abstract class BrowserEvent {
        
        private BrowserEvent() {
            super();
        }
        
        @kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u00c6\n\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u0013\u0010\u0003\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006H\u00d6\u0003J\t\u0010\u0007\u001a\u00020\bH\u00d6\u0001J\t\u0010\t\u001a\u00020\nH\u00d6\u0001\u00a8\u0006\u000b"}, d2 = {"Lcom/buyhatke/coupons/presentation/browser/BrowserViewModel$BrowserEvent$HideBubble;", "Lcom/buyhatke/coupons/presentation/browser/BrowserViewModel$BrowserEvent;", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "app_debug"})
        public static final class HideBubble extends com.buyhatke.coupons.presentation.browser.BrowserViewModel.BrowserEvent {
            @org.jetbrains.annotations.NotNull()
            public static final com.buyhatke.coupons.presentation.browser.BrowserViewModel.BrowserEvent.HideBubble INSTANCE = null;
            
            private HideBubble() {
            }
            
            @java.lang.Override()
            public boolean equals(@org.jetbrains.annotations.Nullable()
            java.lang.Object other) {
                return false;
            }
            
            @java.lang.Override()
            public int hashCode() {
                return 0;
            }
            
            @java.lang.Override()
            @org.jetbrains.annotations.NotNull()
            public java.lang.String toString() {
                return null;
            }
        }
        
        @kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u00c6\n\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u0013\u0010\u0003\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006H\u00d6\u0003J\t\u0010\u0007\u001a\u00020\bH\u00d6\u0001J\t\u0010\t\u001a\u00020\nH\u00d6\u0001\u00a8\u0006\u000b"}, d2 = {"Lcom/buyhatke/coupons/presentation/browser/BrowserViewModel$BrowserEvent$ShowBubble;", "Lcom/buyhatke/coupons/presentation/browser/BrowserViewModel$BrowserEvent;", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "app_debug"})
        public static final class ShowBubble extends com.buyhatke.coupons.presentation.browser.BrowserViewModel.BrowserEvent {
            @org.jetbrains.annotations.NotNull()
            public static final com.buyhatke.coupons.presentation.browser.BrowserViewModel.BrowserEvent.ShowBubble INSTANCE = null;
            
            private ShowBubble() {
            }
            
            @java.lang.Override()
            public boolean equals(@org.jetbrains.annotations.Nullable()
            java.lang.Object other) {
                return false;
            }
            
            @java.lang.Override()
            public int hashCode() {
                return 0;
            }
            
            @java.lang.Override()
            @org.jetbrains.annotations.NotNull()
            public java.lang.String toString() {
                return null;
            }
        }
        
        @kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0013\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u00a2\u0006\u0002\u0010\u0005J\u000f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\u00c6\u0003J\u0019\u0010\t\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\u00c6\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rH\u00d6\u0003J\t\u0010\u000e\u001a\u00020\u000fH\u00d6\u0001J\t\u0010\u0010\u001a\u00020\u0011H\u00d6\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u00a8\u0006\u0012"}, d2 = {"Lcom/buyhatke/coupons/presentation/browser/BrowserViewModel$BrowserEvent$ShowCouponProgress;", "Lcom/buyhatke/coupons/presentation/browser/BrowserViewModel$BrowserEvent;", "coupons", "", "Lcom/buyhatke/coupons/domain/model/Coupon;", "(Ljava/util/List;)V", "getCoupons", "()Ljava/util/List;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "app_debug"})
        public static final class ShowCouponProgress extends com.buyhatke.coupons.presentation.browser.BrowserViewModel.BrowserEvent {
            @org.jetbrains.annotations.NotNull()
            private final java.util.List<com.buyhatke.coupons.domain.model.Coupon> coupons = null;
            
            public ShowCouponProgress(@org.jetbrains.annotations.NotNull()
            java.util.List<com.buyhatke.coupons.domain.model.Coupon> coupons) {
            }
            
            @org.jetbrains.annotations.NotNull()
            public final java.util.List<com.buyhatke.coupons.domain.model.Coupon> getCoupons() {
                return null;
            }
            
            @org.jetbrains.annotations.NotNull()
            public final java.util.List<com.buyhatke.coupons.domain.model.Coupon> component1() {
                return null;
            }
            
            @org.jetbrains.annotations.NotNull()
            public final com.buyhatke.coupons.presentation.browser.BrowserViewModel.BrowserEvent.ShowCouponProgress copy(@org.jetbrains.annotations.NotNull()
            java.util.List<com.buyhatke.coupons.domain.model.Coupon> coupons) {
                return null;
            }
            
            @java.lang.Override()
            public boolean equals(@org.jetbrains.annotations.Nullable()
            java.lang.Object other) {
                return false;
            }
            
            @java.lang.Override()
            public int hashCode() {
                return 0;
            }
            
            @java.lang.Override()
            @org.jetbrains.annotations.NotNull()
            public java.lang.String toString() {
                return null;
            }
        }
        
        @kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\u0003H\u00c6\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003H\u00c6\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fH\u00d6\u0003J\t\u0010\r\u001a\u00020\u000eH\u00d6\u0001J\t\u0010\u000f\u001a\u00020\u0003H\u00d6\u0001R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006\u00a8\u0006\u0010"}, d2 = {"Lcom/buyhatke/coupons/presentation/browser/BrowserViewModel$BrowserEvent$ShowError;", "Lcom/buyhatke/coupons/presentation/browser/BrowserViewModel$BrowserEvent;", "message", "", "(Ljava/lang/String;)V", "getMessage", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "app_debug"})
        public static final class ShowError extends com.buyhatke.coupons.presentation.browser.BrowserViewModel.BrowserEvent {
            @org.jetbrains.annotations.NotNull()
            private final java.lang.String message = null;
            
            public ShowError(@org.jetbrains.annotations.NotNull()
            java.lang.String message) {
            }
            
            @org.jetbrains.annotations.NotNull()
            public final java.lang.String getMessage() {
                return null;
            }
            
            @org.jetbrains.annotations.NotNull()
            public final java.lang.String component1() {
                return null;
            }
            
            @org.jetbrains.annotations.NotNull()
            public final com.buyhatke.coupons.presentation.browser.BrowserViewModel.BrowserEvent.ShowError copy(@org.jetbrains.annotations.NotNull()
            java.lang.String message) {
                return null;
            }
            
            @java.lang.Override()
            public boolean equals(@org.jetbrains.annotations.Nullable()
            java.lang.Object other) {
                return false;
            }
            
            @java.lang.Override()
            public int hashCode() {
                return 0;
            }
            
            @java.lang.Override()
            @org.jetbrains.annotations.NotNull()
            public java.lang.String toString() {
                return null;
            }
        }
        
        @kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u00c6\n\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u0013\u0010\u0003\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006H\u00d6\u0003J\t\u0010\u0007\u001a\u00020\bH\u00d6\u0001J\t\u0010\t\u001a\u00020\nH\u00d6\u0001\u00a8\u0006\u000b"}, d2 = {"Lcom/buyhatke/coupons/presentation/browser/BrowserViewModel$BrowserEvent$ShowNoCouponsMessage;", "Lcom/buyhatke/coupons/presentation/browser/BrowserViewModel$BrowserEvent;", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "app_debug"})
        public static final class ShowNoCouponsMessage extends com.buyhatke.coupons.presentation.browser.BrowserViewModel.BrowserEvent {
            @org.jetbrains.annotations.NotNull()
            public static final com.buyhatke.coupons.presentation.browser.BrowserViewModel.BrowserEvent.ShowNoCouponsMessage INSTANCE = null;
            
            private ShowNoCouponsMessage() {
            }
            
            @java.lang.Override()
            public boolean equals(@org.jetbrains.annotations.Nullable()
            java.lang.Object other) {
                return false;
            }
            
            @java.lang.Override()
            public int hashCode() {
                return 0;
            }
            
            @java.lang.Override()
            @org.jetbrains.annotations.NotNull()
            public java.lang.String toString() {
                return null;
            }
        }
    }
    
    @kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0004\u0003\u0004\u0005\u0006B\u0007\b\u0004\u00a2\u0006\u0002\u0010\u0002\u0082\u0001\u0004\u0007\b\t\n\u00a8\u0006\u000b"}, d2 = {"Lcom/buyhatke/coupons/presentation/browser/BrowserViewModel$BrowserUiState;", "", "()V", "ApplyingCoupons", "Browsing", "CheckoutDetected", "FetchingCoupons", "Lcom/buyhatke/coupons/presentation/browser/BrowserViewModel$BrowserUiState$ApplyingCoupons;", "Lcom/buyhatke/coupons/presentation/browser/BrowserViewModel$BrowserUiState$Browsing;", "Lcom/buyhatke/coupons/presentation/browser/BrowserViewModel$BrowserUiState$CheckoutDetected;", "Lcom/buyhatke/coupons/presentation/browser/BrowserViewModel$BrowserUiState$FetchingCoupons;", "app_debug"})
    public static abstract class BrowserUiState {
        
        private BrowserUiState() {
            super();
        }
        
        @kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u00c6\n\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u0013\u0010\u0003\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006H\u00d6\u0003J\t\u0010\u0007\u001a\u00020\bH\u00d6\u0001J\t\u0010\t\u001a\u00020\nH\u00d6\u0001\u00a8\u0006\u000b"}, d2 = {"Lcom/buyhatke/coupons/presentation/browser/BrowserViewModel$BrowserUiState$ApplyingCoupons;", "Lcom/buyhatke/coupons/presentation/browser/BrowserViewModel$BrowserUiState;", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "app_debug"})
        public static final class ApplyingCoupons extends com.buyhatke.coupons.presentation.browser.BrowserViewModel.BrowserUiState {
            @org.jetbrains.annotations.NotNull()
            public static final com.buyhatke.coupons.presentation.browser.BrowserViewModel.BrowserUiState.ApplyingCoupons INSTANCE = null;
            
            private ApplyingCoupons() {
            }
            
            @java.lang.Override()
            public boolean equals(@org.jetbrains.annotations.Nullable()
            java.lang.Object other) {
                return false;
            }
            
            @java.lang.Override()
            public int hashCode() {
                return 0;
            }
            
            @java.lang.Override()
            @org.jetbrains.annotations.NotNull()
            public java.lang.String toString() {
                return null;
            }
        }
        
        @kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u00c6\n\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u0013\u0010\u0003\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006H\u00d6\u0003J\t\u0010\u0007\u001a\u00020\bH\u00d6\u0001J\t\u0010\t\u001a\u00020\nH\u00d6\u0001\u00a8\u0006\u000b"}, d2 = {"Lcom/buyhatke/coupons/presentation/browser/BrowserViewModel$BrowserUiState$Browsing;", "Lcom/buyhatke/coupons/presentation/browser/BrowserViewModel$BrowserUiState;", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "app_debug"})
        public static final class Browsing extends com.buyhatke.coupons.presentation.browser.BrowserViewModel.BrowserUiState {
            @org.jetbrains.annotations.NotNull()
            public static final com.buyhatke.coupons.presentation.browser.BrowserViewModel.BrowserUiState.Browsing INSTANCE = null;
            
            private Browsing() {
            }
            
            @java.lang.Override()
            public boolean equals(@org.jetbrains.annotations.Nullable()
            java.lang.Object other) {
                return false;
            }
            
            @java.lang.Override()
            public int hashCode() {
                return 0;
            }
            
            @java.lang.Override()
            @org.jetbrains.annotations.NotNull()
            public java.lang.String toString() {
                return null;
            }
        }
        
        @kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u00c6\n\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u0013\u0010\u0003\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006H\u00d6\u0003J\t\u0010\u0007\u001a\u00020\bH\u00d6\u0001J\t\u0010\t\u001a\u00020\nH\u00d6\u0001\u00a8\u0006\u000b"}, d2 = {"Lcom/buyhatke/coupons/presentation/browser/BrowserViewModel$BrowserUiState$CheckoutDetected;", "Lcom/buyhatke/coupons/presentation/browser/BrowserViewModel$BrowserUiState;", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "app_debug"})
        public static final class CheckoutDetected extends com.buyhatke.coupons.presentation.browser.BrowserViewModel.BrowserUiState {
            @org.jetbrains.annotations.NotNull()
            public static final com.buyhatke.coupons.presentation.browser.BrowserViewModel.BrowserUiState.CheckoutDetected INSTANCE = null;
            
            private CheckoutDetected() {
            }
            
            @java.lang.Override()
            public boolean equals(@org.jetbrains.annotations.Nullable()
            java.lang.Object other) {
                return false;
            }
            
            @java.lang.Override()
            public int hashCode() {
                return 0;
            }
            
            @java.lang.Override()
            @org.jetbrains.annotations.NotNull()
            public java.lang.String toString() {
                return null;
            }
        }
        
        @kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u00c6\n\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u0013\u0010\u0003\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006H\u00d6\u0003J\t\u0010\u0007\u001a\u00020\bH\u00d6\u0001J\t\u0010\t\u001a\u00020\nH\u00d6\u0001\u00a8\u0006\u000b"}, d2 = {"Lcom/buyhatke/coupons/presentation/browser/BrowserViewModel$BrowserUiState$FetchingCoupons;", "Lcom/buyhatke/coupons/presentation/browser/BrowserViewModel$BrowserUiState;", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "app_debug"})
        public static final class FetchingCoupons extends com.buyhatke.coupons.presentation.browser.BrowserViewModel.BrowserUiState {
            @org.jetbrains.annotations.NotNull()
            public static final com.buyhatke.coupons.presentation.browser.BrowserViewModel.BrowserUiState.FetchingCoupons INSTANCE = null;
            
            private FetchingCoupons() {
            }
            
            @java.lang.Override()
            public boolean equals(@org.jetbrains.annotations.Nullable()
            java.lang.Object other) {
                return false;
            }
            
            @java.lang.Override()
            public int hashCode() {
                return 0;
            }
            
            @java.lang.Override()
            @org.jetbrains.annotations.NotNull()
            public java.lang.String toString() {
                return null;
            }
        }
    }
}