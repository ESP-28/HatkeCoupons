package com.buyhatke.coupons.data.model;

import com.squareup.moshi.Json;
import com.squareup.moshi.JsonClass;

/**
 * Top-level API response wrapper. Tries several common envelope shapes so the app
 * works even if the API changes its structure slightly.
 */
@com.squareup.moshi.JsonClass(generateAdapter = true)
@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001Be\u0012\n\b\u0001\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0001\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u0010\b\u0001\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006\u0012\u0010\b\u0001\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006\u0012\u0010\b\u0001\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006\u0012\u0010\b\u0001\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006\u00a2\u0006\u0002\u0010\u000bJ\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u0011\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006H\u00c6\u0003J\u0011\u0010\u0017\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006H\u00c6\u0003J\u0011\u0010\u0018\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006H\u00c6\u0003J\u0011\u0010\u0019\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006H\u00c6\u0003Ji\u0010\u001a\u001a\u00020\u00002\n\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u00032\u0010\b\u0003\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00062\u0010\b\u0003\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00062\u0010\b\u0003\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00062\u0010\b\u0003\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006H\u00c6\u0001J\u0013\u0010\u001b\u001a\u00020\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006J\t\u0010\u001f\u001a\u00020 H\u00d6\u0001J\t\u0010!\u001a\u00020\u0003H\u00d6\u0001R\u0019\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0019\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0019\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\rR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0019\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\rR\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0011\u00a8\u0006\""}, d2 = {"Lcom/buyhatke/coupons/data/model/CouponResponseDto;", "", "status", "", "message", "coupons", "", "Lcom/buyhatke/coupons/data/model/CouponDto;", "data", "result", "couponListRaw", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;)V", "getCouponListRaw", "()Ljava/util/List;", "getCoupons", "getData", "getMessage", "()Ljava/lang/String;", "getResult", "getStatus", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "getCouponList", "hashCode", "", "toString", "app_debug"})
public final class CouponResponseDto {
    @org.jetbrains.annotations.Nullable()
    private final java.lang.String status = null;
    @org.jetbrains.annotations.Nullable()
    private final java.lang.String message = null;
    @org.jetbrains.annotations.Nullable()
    private final java.util.List<com.buyhatke.coupons.data.model.CouponDto> coupons = null;
    @org.jetbrains.annotations.Nullable()
    private final java.util.List<com.buyhatke.coupons.data.model.CouponDto> data = null;
    @org.jetbrains.annotations.Nullable()
    private final java.util.List<com.buyhatke.coupons.data.model.CouponDto> result = null;
    @org.jetbrains.annotations.Nullable()
    private final java.util.List<com.buyhatke.coupons.data.model.CouponDto> couponListRaw = null;
    
    public CouponResponseDto(@com.squareup.moshi.Json(name = "status")
    @org.jetbrains.annotations.Nullable()
    java.lang.String status, @com.squareup.moshi.Json(name = "message")
    @org.jetbrains.annotations.Nullable()
    java.lang.String message, @com.squareup.moshi.Json(name = "coupons")
    @org.jetbrains.annotations.Nullable()
    java.util.List<com.buyhatke.coupons.data.model.CouponDto> coupons, @com.squareup.moshi.Json(name = "data")
    @org.jetbrains.annotations.Nullable()
    java.util.List<com.buyhatke.coupons.data.model.CouponDto> data, @com.squareup.moshi.Json(name = "result")
    @org.jetbrains.annotations.Nullable()
    java.util.List<com.buyhatke.coupons.data.model.CouponDto> result, @com.squareup.moshi.Json(name = "coupon_list")
    @org.jetbrains.annotations.Nullable()
    java.util.List<com.buyhatke.coupons.data.model.CouponDto> couponListRaw) {
        super();
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.String getStatus() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.String getMessage() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.util.List<com.buyhatke.coupons.data.model.CouponDto> getCoupons() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.util.List<com.buyhatke.coupons.data.model.CouponDto> getData() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.util.List<com.buyhatke.coupons.data.model.CouponDto> getResult() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.util.List<com.buyhatke.coupons.data.model.CouponDto> getCouponListRaw() {
        return null;
    }
    
    /**
     * Returns the coupon list regardless of which envelope key the server used.
     * Falls back to an empty list rather than null.
     */
    @org.jetbrains.annotations.NotNull()
    public final java.util.List<com.buyhatke.coupons.data.model.CouponDto> getCouponList() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.String component1() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.String component2() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.util.List<com.buyhatke.coupons.data.model.CouponDto> component3() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.util.List<com.buyhatke.coupons.data.model.CouponDto> component4() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.util.List<com.buyhatke.coupons.data.model.CouponDto> component5() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.util.List<com.buyhatke.coupons.data.model.CouponDto> component6() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final com.buyhatke.coupons.data.model.CouponResponseDto copy(@com.squareup.moshi.Json(name = "status")
    @org.jetbrains.annotations.Nullable()
    java.lang.String status, @com.squareup.moshi.Json(name = "message")
    @org.jetbrains.annotations.Nullable()
    java.lang.String message, @com.squareup.moshi.Json(name = "coupons")
    @org.jetbrains.annotations.Nullable()
    java.util.List<com.buyhatke.coupons.data.model.CouponDto> coupons, @com.squareup.moshi.Json(name = "data")
    @org.jetbrains.annotations.Nullable()
    java.util.List<com.buyhatke.coupons.data.model.CouponDto> data, @com.squareup.moshi.Json(name = "result")
    @org.jetbrains.annotations.Nullable()
    java.util.List<com.buyhatke.coupons.data.model.CouponDto> result, @com.squareup.moshi.Json(name = "coupon_list")
    @org.jetbrains.annotations.Nullable()
    java.util.List<com.buyhatke.coupons.data.model.CouponDto> couponListRaw) {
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