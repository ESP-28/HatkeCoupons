package com.buyhatke.coupons.presentation.coupon;

import androidx.lifecycle.ViewModel;
import com.buyhatke.coupons.domain.model.Coupon;
import com.buyhatke.coupons.domain.usecase.ApplyCouponsUseCase;
import dagger.hilt.android.lifecycle.HiltViewModel;
import kotlinx.coroutines.flow.StateFlow;
import javax.inject.Inject;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001:\u0002!\"B\u000f\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004JQ\u0010\u0017\u001a\u00020\u000e2\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u001a0\u00192\u0012\u0010\u001b\u001a\u000e\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\u000e0\f2\"\u0010\u001c\u001a\u001e\b\u0001\u0012\u0004\u0012\u00020\u001a\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0\u001e\u0012\u0006\u0012\u0004\u0018\u00010\u001f0\u001d\u00a2\u0006\u0002\u0010 R\u0014\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0014\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\tX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001c\u0010\u000b\u001a\u0010\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e\u0018\u00010\fX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0017\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00070\u0010\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\n0\u0014\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016\u00a8\u0006#"}, d2 = {"Lcom/buyhatke/coupons/presentation/coupon/CouponViewModel;", "Landroidx/lifecycle/ViewModel;", "applyCoupons", "Lcom/buyhatke/coupons/domain/usecase/ApplyCouponsUseCase;", "(Lcom/buyhatke/coupons/domain/usecase/ApplyCouponsUseCase;)V", "_events", "Lkotlinx/coroutines/channels/Channel;", "Lcom/buyhatke/coupons/presentation/coupon/CouponViewModel$CouponEvent;", "_progressState", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lcom/buyhatke/coupons/presentation/coupon/CouponViewModel$ProgressUiState;", "applyCallback", "Lkotlin/Function1;", "Lcom/buyhatke/coupons/domain/usecase/ApplyCouponsUseCase$ApplyResult;", "", "events", "Lkotlinx/coroutines/flow/Flow;", "getEvents", "()Lkotlinx/coroutines/flow/Flow;", "progressState", "Lkotlinx/coroutines/flow/StateFlow;", "getProgressState", "()Lkotlinx/coroutines/flow/StateFlow;", "startApplying", "coupons", "", "Lcom/buyhatke/coupons/domain/model/Coupon;", "injectFn", "awaitResult", "Lkotlin/Function2;", "Lkotlin/coroutines/Continuation;", "", "(Ljava/util/List;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;)V", "CouponEvent", "ProgressUiState", "app_debug"})
@dagger.hilt.android.lifecycle.HiltViewModel()
public final class CouponViewModel extends androidx.lifecycle.ViewModel {
    @org.jetbrains.annotations.NotNull()
    private final com.buyhatke.coupons.domain.usecase.ApplyCouponsUseCase applyCoupons = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.MutableStateFlow<com.buyhatke.coupons.presentation.coupon.CouponViewModel.ProgressUiState> _progressState = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.StateFlow<com.buyhatke.coupons.presentation.coupon.CouponViewModel.ProgressUiState> progressState = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.channels.Channel<com.buyhatke.coupons.presentation.coupon.CouponViewModel.CouponEvent> _events = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.Flow<com.buyhatke.coupons.presentation.coupon.CouponViewModel.CouponEvent> events = null;
    @org.jetbrains.annotations.Nullable()
    private kotlin.jvm.functions.Function1<? super com.buyhatke.coupons.domain.usecase.ApplyCouponsUseCase.ApplyResult, kotlin.Unit> applyCallback;
    
    @javax.inject.Inject()
    public CouponViewModel(@org.jetbrains.annotations.NotNull()
    com.buyhatke.coupons.domain.usecase.ApplyCouponsUseCase applyCoupons) {
        super();
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.StateFlow<com.buyhatke.coupons.presentation.coupon.CouponViewModel.ProgressUiState> getProgressState() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.Flow<com.buyhatke.coupons.presentation.coupon.CouponViewModel.CouponEvent> getEvents() {
        return null;
    }
    
    public final void startApplying(@org.jetbrains.annotations.NotNull()
    java.util.List<com.buyhatke.coupons.domain.model.Coupon> coupons, @org.jetbrains.annotations.NotNull()
    kotlin.jvm.functions.Function1<? super com.buyhatke.coupons.domain.model.Coupon, kotlin.Unit> injectFn, @org.jetbrains.annotations.NotNull()
    kotlin.jvm.functions.Function2<? super com.buyhatke.coupons.domain.model.Coupon, ? super kotlin.coroutines.Continuation<? super com.buyhatke.coupons.domain.usecase.ApplyCouponsUseCase.ApplyResult>, ? extends java.lang.Object> awaitResult) {
    }
    
    @kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0001\u0003B\u0007\b\u0004\u00a2\u0006\u0002\u0010\u0002\u0082\u0001\u0001\u0004\u00a8\u0006\u0005"}, d2 = {"Lcom/buyhatke/coupons/presentation/coupon/CouponViewModel$CouponEvent;", "", "()V", "ShowResult", "Lcom/buyhatke/coupons/presentation/coupon/CouponViewModel$CouponEvent$ShowResult;", "app_debug"})
    public static abstract class CouponEvent {
        
        private CouponEvent() {
            super();
        }
        
        @kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001d\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u00a2\u0006\u0002\u0010\u0006J\u000f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\u00c6\u0003J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0004H\u00c6\u0003J%\u0010\r\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u00c6\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011H\u00d6\u0003J\t\u0010\u0012\u001a\u00020\u0013H\u00d6\u0001J\t\u0010\u0014\u001a\u00020\u0015H\u00d6\u0001R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n\u00a8\u0006\u0016"}, d2 = {"Lcom/buyhatke/coupons/presentation/coupon/CouponViewModel$CouponEvent$ShowResult;", "Lcom/buyhatke/coupons/presentation/coupon/CouponViewModel$CouponEvent;", "coupons", "", "Lcom/buyhatke/coupons/domain/model/Coupon;", "bestCoupon", "(Ljava/util/List;Lcom/buyhatke/coupons/domain/model/Coupon;)V", "getBestCoupon", "()Lcom/buyhatke/coupons/domain/model/Coupon;", "getCoupons", "()Ljava/util/List;", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "app_debug"})
        public static final class ShowResult extends com.buyhatke.coupons.presentation.coupon.CouponViewModel.CouponEvent {
            @org.jetbrains.annotations.NotNull()
            private final java.util.List<com.buyhatke.coupons.domain.model.Coupon> coupons = null;
            @org.jetbrains.annotations.Nullable()
            private final com.buyhatke.coupons.domain.model.Coupon bestCoupon = null;
            
            public ShowResult(@org.jetbrains.annotations.NotNull()
            java.util.List<com.buyhatke.coupons.domain.model.Coupon> coupons, @org.jetbrains.annotations.Nullable()
            com.buyhatke.coupons.domain.model.Coupon bestCoupon) {
            }
            
            @org.jetbrains.annotations.NotNull()
            public final java.util.List<com.buyhatke.coupons.domain.model.Coupon> getCoupons() {
                return null;
            }
            
            @org.jetbrains.annotations.Nullable()
            public final com.buyhatke.coupons.domain.model.Coupon getBestCoupon() {
                return null;
            }
            
            @org.jetbrains.annotations.NotNull()
            public final java.util.List<com.buyhatke.coupons.domain.model.Coupon> component1() {
                return null;
            }
            
            @org.jetbrains.annotations.Nullable()
            public final com.buyhatke.coupons.domain.model.Coupon component2() {
                return null;
            }
            
            @org.jetbrains.annotations.NotNull()
            public final com.buyhatke.coupons.presentation.coupon.CouponViewModel.CouponEvent.ShowResult copy(@org.jetbrains.annotations.NotNull()
            java.util.List<com.buyhatke.coupons.domain.model.Coupon> coupons, @org.jetbrains.annotations.Nullable()
            com.buyhatke.coupons.domain.model.Coupon bestCoupon) {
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
    }
    
    @kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0002\u0003\u0004B\u0007\b\u0004\u00a2\u0006\u0002\u0010\u0002\u0082\u0001\u0002\u0005\u0006\u00a8\u0006\u0007"}, d2 = {"Lcom/buyhatke/coupons/presentation/coupon/CouponViewModel$ProgressUiState;", "", "()V", "Idle", "InProgress", "Lcom/buyhatke/coupons/presentation/coupon/CouponViewModel$ProgressUiState$Idle;", "Lcom/buyhatke/coupons/presentation/coupon/CouponViewModel$ProgressUiState$InProgress;", "app_debug"})
    public static abstract class ProgressUiState {
        
        private ProgressUiState() {
            super();
        }
        
        @kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u00c6\n\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u0013\u0010\u0003\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006H\u00d6\u0003J\t\u0010\u0007\u001a\u00020\bH\u00d6\u0001J\t\u0010\t\u001a\u00020\nH\u00d6\u0001\u00a8\u0006\u000b"}, d2 = {"Lcom/buyhatke/coupons/presentation/coupon/CouponViewModel$ProgressUiState$Idle;", "Lcom/buyhatke/coupons/presentation/coupon/CouponViewModel$ProgressUiState;", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "app_debug"})
        public static final class Idle extends com.buyhatke.coupons.presentation.coupon.CouponViewModel.ProgressUiState {
            @org.jetbrains.annotations.NotNull()
            public static final com.buyhatke.coupons.presentation.coupon.CouponViewModel.ProgressUiState.Idle INSTANCE = null;
            
            private Idle() {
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
        
        @kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B-\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0007\u00a2\u0006\u0002\u0010\tJ\u000f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\u00c6\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0004H\u00c6\u0003J\t\u0010\u0013\u001a\u00020\u0007H\u00c6\u0003J\t\u0010\u0014\u001a\u00020\u0007H\u00c6\u0003J9\u0010\u0015\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u0007H\u00c6\u0001J\u0013\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019H\u00d6\u0003J\t\u0010\u001a\u001a\u00020\u0007H\u00d6\u0001J\t\u0010\u001b\u001a\u00020\u001cH\u00d6\u0001R\u0011\u0010\u0006\u001a\u00020\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\b\u001a\u00020\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000b\u00a8\u0006\u001d"}, d2 = {"Lcom/buyhatke/coupons/presentation/coupon/CouponViewModel$ProgressUiState$InProgress;", "Lcom/buyhatke/coupons/presentation/coupon/CouponViewModel$ProgressUiState;", "coupons", "", "Lcom/buyhatke/coupons/domain/model/Coupon;", "bestSoFar", "applied", "", "total", "(Ljava/util/List;Lcom/buyhatke/coupons/domain/model/Coupon;II)V", "getApplied", "()I", "getBestSoFar", "()Lcom/buyhatke/coupons/domain/model/Coupon;", "getCoupons", "()Ljava/util/List;", "getTotal", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "", "hashCode", "toString", "", "app_debug"})
        public static final class InProgress extends com.buyhatke.coupons.presentation.coupon.CouponViewModel.ProgressUiState {
            @org.jetbrains.annotations.NotNull()
            private final java.util.List<com.buyhatke.coupons.domain.model.Coupon> coupons = null;
            @org.jetbrains.annotations.Nullable()
            private final com.buyhatke.coupons.domain.model.Coupon bestSoFar = null;
            private final int applied = 0;
            private final int total = 0;
            
            public InProgress(@org.jetbrains.annotations.NotNull()
            java.util.List<com.buyhatke.coupons.domain.model.Coupon> coupons, @org.jetbrains.annotations.Nullable()
            com.buyhatke.coupons.domain.model.Coupon bestSoFar, int applied, int total) {
            }
            
            @org.jetbrains.annotations.NotNull()
            public final java.util.List<com.buyhatke.coupons.domain.model.Coupon> getCoupons() {
                return null;
            }
            
            @org.jetbrains.annotations.Nullable()
            public final com.buyhatke.coupons.domain.model.Coupon getBestSoFar() {
                return null;
            }
            
            public final int getApplied() {
                return 0;
            }
            
            public final int getTotal() {
                return 0;
            }
            
            @org.jetbrains.annotations.NotNull()
            public final java.util.List<com.buyhatke.coupons.domain.model.Coupon> component1() {
                return null;
            }
            
            @org.jetbrains.annotations.Nullable()
            public final com.buyhatke.coupons.domain.model.Coupon component2() {
                return null;
            }
            
            public final int component3() {
                return 0;
            }
            
            public final int component4() {
                return 0;
            }
            
            @org.jetbrains.annotations.NotNull()
            public final com.buyhatke.coupons.presentation.coupon.CouponViewModel.ProgressUiState.InProgress copy(@org.jetbrains.annotations.NotNull()
            java.util.List<com.buyhatke.coupons.domain.model.Coupon> coupons, @org.jetbrains.annotations.Nullable()
            com.buyhatke.coupons.domain.model.Coupon bestSoFar, int applied, int total) {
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
    }
}