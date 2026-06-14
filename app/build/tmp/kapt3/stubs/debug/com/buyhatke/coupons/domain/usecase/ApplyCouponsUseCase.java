package com.buyhatke.coupons.domain.usecase;

import com.buyhatke.coupons.domain.model.Coupon;
import com.buyhatke.coupons.domain.model.CouponState;
import kotlinx.coroutines.flow.Flow;
import javax.inject.Inject;

/**
 * Orchestrates the coupon application sequence, emitting progress updates.
 * Actual DOM injection is handled by the WebView layer; this use case drives
 * the ordering and state transitions.
 */
@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001:\u0002\u0010\u0011B\u000f\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004JC\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\"\u0010\u000b\u001a\u001e\b\u0001\u0012\u0004\u0012\u00020\n\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\r\u0012\u0006\u0012\u0004\u0018\u00010\u00010\f\u00a2\u0006\u0002\u0010\u000fR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0012"}, d2 = {"Lcom/buyhatke/coupons/domain/usecase/ApplyCouponsUseCase;", "", "getBestCoupon", "Lcom/buyhatke/coupons/domain/usecase/GetBestCouponUseCase;", "(Lcom/buyhatke/coupons/domain/usecase/GetBestCouponUseCase;)V", "invoke", "Lkotlinx/coroutines/flow/Flow;", "Lcom/buyhatke/coupons/domain/usecase/ApplyCouponsUseCase$ApplyProgress;", "coupons", "", "Lcom/buyhatke/coupons/domain/model/Coupon;", "applyFn", "Lkotlin/Function2;", "Lkotlin/coroutines/Continuation;", "Lcom/buyhatke/coupons/domain/usecase/ApplyCouponsUseCase$ApplyResult;", "(Ljava/util/List;Lkotlin/jvm/functions/Function2;)Lkotlinx/coroutines/flow/Flow;", "ApplyProgress", "ApplyResult", "app_debug"})
public final class ApplyCouponsUseCase {
    @org.jetbrains.annotations.NotNull()
    private final com.buyhatke.coupons.domain.usecase.GetBestCouponUseCase getBestCoupon = null;
    
    @javax.inject.Inject()
    public ApplyCouponsUseCase(@org.jetbrains.annotations.NotNull()
    com.buyhatke.coupons.domain.usecase.GetBestCouponUseCase getBestCoupon) {
        super();
    }
    
    /**
     * Emits a sequence of [ApplyProgress] updates as each coupon is processed.
     * The [applyFn] suspending lambda performs the actual JS injection and returns the discount.
     */
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.Flow<com.buyhatke.coupons.domain.usecase.ApplyCouponsUseCase.ApplyProgress> invoke(@org.jetbrains.annotations.NotNull()
    java.util.List<com.buyhatke.coupons.domain.model.Coupon> coupons, @org.jetbrains.annotations.NotNull()
    kotlin.jvm.functions.Function2<? super com.buyhatke.coupons.domain.model.Coupon, ? super kotlin.coroutines.Continuation<? super com.buyhatke.coupons.domain.usecase.ApplyCouponsUseCase.ApplyResult>, ? extends java.lang.Object> applyFn) {
        return null;
    }
    
    @kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0013\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B7\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\b\b\u0002\u0010\t\u001a\u00020\n\u00a2\u0006\u0002\u0010\u000bJ\u000f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\u00c6\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0004H\u00c6\u0003J\t\u0010\u0016\u001a\u00020\u0007H\u00c6\u0003J\t\u0010\u0017\u001a\u00020\u0007H\u00c6\u0003J\t\u0010\u0018\u001a\u00020\nH\u00c6\u0003JC\u0010\u0019\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\nH\u00c6\u0001J\u0013\u0010\u001a\u001a\u00020\n2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u001c\u001a\u00020\u0007H\u00d6\u0001J\t\u0010\u001d\u001a\u00020\u001eH\u00d6\u0001R\u0011\u0010\u0006\u001a\u00020\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\t\u001a\u00020\n\u00a2\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u0012R\u0011\u0010\b\u001a\u00020\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\r\u00a8\u0006\u001f"}, d2 = {"Lcom/buyhatke/coupons/domain/usecase/ApplyCouponsUseCase$ApplyProgress;", "", "coupons", "", "Lcom/buyhatke/coupons/domain/model/Coupon;", "bestSoFar", "applied", "", "total", "isComplete", "", "(Ljava/util/List;Lcom/buyhatke/coupons/domain/model/Coupon;IIZ)V", "getApplied", "()I", "getBestSoFar", "()Lcom/buyhatke/coupons/domain/model/Coupon;", "getCoupons", "()Ljava/util/List;", "()Z", "getTotal", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "other", "hashCode", "toString", "", "app_debug"})
    public static final class ApplyProgress {
        @org.jetbrains.annotations.NotNull()
        private final java.util.List<com.buyhatke.coupons.domain.model.Coupon> coupons = null;
        @org.jetbrains.annotations.Nullable()
        private final com.buyhatke.coupons.domain.model.Coupon bestSoFar = null;
        private final int applied = 0;
        private final int total = 0;
        private final boolean isComplete = false;
        
        public ApplyProgress(@org.jetbrains.annotations.NotNull()
        java.util.List<com.buyhatke.coupons.domain.model.Coupon> coupons, @org.jetbrains.annotations.Nullable()
        com.buyhatke.coupons.domain.model.Coupon bestSoFar, int applied, int total, boolean isComplete) {
            super();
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
        
        public final boolean isComplete() {
            return false;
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
        
        public final boolean component5() {
            return false;
        }
        
        @org.jetbrains.annotations.NotNull()
        public final com.buyhatke.coupons.domain.usecase.ApplyCouponsUseCase.ApplyProgress copy(@org.jetbrains.annotations.NotNull()
        java.util.List<com.buyhatke.coupons.domain.model.Coupon> coupons, @org.jetbrains.annotations.Nullable()
        com.buyhatke.coupons.domain.model.Coupon bestSoFar, int applied, int total, boolean isComplete) {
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
    
    @kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0002\u0003\u0004B\u0007\b\u0004\u00a2\u0006\u0002\u0010\u0002\u0082\u0001\u0002\u0005\u0006\u00a8\u0006\u0007"}, d2 = {"Lcom/buyhatke/coupons/domain/usecase/ApplyCouponsUseCase$ApplyResult;", "", "()V", "Failure", "Success", "Lcom/buyhatke/coupons/domain/usecase/ApplyCouponsUseCase$ApplyResult$Failure;", "Lcom/buyhatke/coupons/domain/usecase/ApplyCouponsUseCase$ApplyResult$Success;", "app_debug"})
    public static abstract class ApplyResult {
        
        private ApplyResult() {
            super();
        }
        
        @kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\u0003H\u00c6\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003H\u00c6\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fH\u00d6\u0003J\t\u0010\r\u001a\u00020\u000eH\u00d6\u0001J\t\u0010\u000f\u001a\u00020\u0003H\u00d6\u0001R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006\u00a8\u0006\u0010"}, d2 = {"Lcom/buyhatke/coupons/domain/usecase/ApplyCouponsUseCase$ApplyResult$Failure;", "Lcom/buyhatke/coupons/domain/usecase/ApplyCouponsUseCase$ApplyResult;", "reason", "", "(Ljava/lang/String;)V", "getReason", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "app_debug"})
        public static final class Failure extends com.buyhatke.coupons.domain.usecase.ApplyCouponsUseCase.ApplyResult {
            @org.jetbrains.annotations.NotNull()
            private final java.lang.String reason = null;
            
            public Failure(@org.jetbrains.annotations.NotNull()
            java.lang.String reason) {
            }
            
            @org.jetbrains.annotations.NotNull()
            public final java.lang.String getReason() {
                return null;
            }
            
            @org.jetbrains.annotations.NotNull()
            public final java.lang.String component1() {
                return null;
            }
            
            @org.jetbrains.annotations.NotNull()
            public final com.buyhatke.coupons.domain.usecase.ApplyCouponsUseCase.ApplyResult.Failure copy(@org.jetbrains.annotations.NotNull()
            java.lang.String reason) {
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
        
        @kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\u0003H\u00c6\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003H\u00c6\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fH\u00d6\u0003J\t\u0010\r\u001a\u00020\u000eH\u00d6\u0001J\t\u0010\u000f\u001a\u00020\u0010H\u00d6\u0001R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006\u00a8\u0006\u0011"}, d2 = {"Lcom/buyhatke/coupons/domain/usecase/ApplyCouponsUseCase$ApplyResult$Success;", "Lcom/buyhatke/coupons/domain/usecase/ApplyCouponsUseCase$ApplyResult;", "discountAmount", "", "(D)V", "getDiscountAmount", "()D", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "app_debug"})
        public static final class Success extends com.buyhatke.coupons.domain.usecase.ApplyCouponsUseCase.ApplyResult {
            private final double discountAmount = 0.0;
            
            public Success(double discountAmount) {
            }
            
            public final double getDiscountAmount() {
                return 0.0;
            }
            
            public final double component1() {
                return 0.0;
            }
            
            @org.jetbrains.annotations.NotNull()
            public final com.buyhatke.coupons.domain.usecase.ApplyCouponsUseCase.ApplyResult.Success copy(double discountAmount) {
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