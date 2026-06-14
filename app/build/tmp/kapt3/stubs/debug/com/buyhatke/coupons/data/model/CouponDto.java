package com.buyhatke.coupons.data.model;

import com.squareup.moshi.Json;
import com.squareup.moshi.JsonClass;

/**
 * DTO for a single coupon from the BuyHatke API.
 * Fields marked nullable to handle missing/partial responses gracefully.
 */
@com.squareup.moshi.JsonClass(generateAdapter = true)
@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b:\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u00b9\u0001\u0012\n\b\u0001\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0001\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0001\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0001\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0001\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0001\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0001\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0001\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0001\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0001\u0010\f\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0001\u0010\r\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0001\u0010\u000e\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0001\u0010\u000f\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0001\u0010\u0010\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0001\u0010\u0011\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\u0002\u0010\u0012J\u000b\u0010-\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010.\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010/\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u00100\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u00101\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u00102\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u00103\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u00104\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u00105\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u00106\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u00107\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u00108\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u00109\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010:\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010;\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u00bd\u0001\u0010<\u001a\u00020\u00002\n\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\n\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u000b\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\f\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\r\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u000e\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u000f\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0010\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0011\u001a\u0004\u0018\u00010\u0003H\u00c6\u0001J\u0013\u0010=\u001a\u00020>2\b\u0010?\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010@\u001a\u00020AH\u00d6\u0001J\t\u0010B\u001a\u00020\u0003H\u00d6\u0001R\u0013\u0010\u000f\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0014R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0014R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0014R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0014R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0014R\u0013\u0010\t\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0014R\u0013\u0010\f\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0014R\u0013\u0010\r\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0014R\u0013\u0010\u0011\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0014R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u0014R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u0014R\u0011\u0010 \u001a\u00020\u00038F\u00a2\u0006\u0006\u001a\u0004\b!\u0010\u0014R\u0011\u0010\"\u001a\u00020\u00038F\u00a2\u0006\u0006\u001a\u0004\b#\u0010\u0014R\u0011\u0010$\u001a\u00020\u00038F\u00a2\u0006\u0006\u001a\u0004\b%\u0010\u0014R\u0011\u0010&\u001a\u00020\u00038F\u00a2\u0006\u0006\u001a\u0004\b\'\u0010\u0014R\u0011\u0010(\u001a\u00020\u00038F\u00a2\u0006\u0006\u001a\u0004\b)\u0010\u0014R\u0013\u0010\u0010\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b*\u0010\u0014R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b+\u0010\u0014R\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b,\u0010\u0014\u00a8\u0006C"}, d2 = {"Lcom/buyhatke/coupons/data/model/CouponDto;", "", "couponCode", "", "code", "title", "description", "desc", "discount", "discountAmount", "minCartValue", "minAmount", "expiry", "expiryDate", "type", "category", "store", "id", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getCategory", "()Ljava/lang/String;", "getCode", "getCouponCode", "getDesc", "getDescription", "getDiscount", "getDiscountAmount", "getExpiry", "getExpiryDate", "getId", "getMinAmount", "getMinCartValue", "resolvedCode", "getResolvedCode", "resolvedDescription", "getResolvedDescription", "resolvedDiscount", "getResolvedDiscount", "resolvedExpiry", "getResolvedExpiry", "resolvedMinCartValue", "getResolvedMinCartValue", "getStore", "getTitle", "getType", "component1", "component10", "component11", "component12", "component13", "component14", "component15", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "", "other", "hashCode", "", "toString", "app_debug"})
public final class CouponDto {
    @org.jetbrains.annotations.Nullable()
    private final java.lang.String couponCode = null;
    @org.jetbrains.annotations.Nullable()
    private final java.lang.String code = null;
    @org.jetbrains.annotations.Nullable()
    private final java.lang.String title = null;
    @org.jetbrains.annotations.Nullable()
    private final java.lang.String description = null;
    @org.jetbrains.annotations.Nullable()
    private final java.lang.String desc = null;
    @org.jetbrains.annotations.Nullable()
    private final java.lang.String discount = null;
    @org.jetbrains.annotations.Nullable()
    private final java.lang.String discountAmount = null;
    @org.jetbrains.annotations.Nullable()
    private final java.lang.String minCartValue = null;
    @org.jetbrains.annotations.Nullable()
    private final java.lang.String minAmount = null;
    @org.jetbrains.annotations.Nullable()
    private final java.lang.String expiry = null;
    @org.jetbrains.annotations.Nullable()
    private final java.lang.String expiryDate = null;
    @org.jetbrains.annotations.Nullable()
    private final java.lang.String type = null;
    @org.jetbrains.annotations.Nullable()
    private final java.lang.String category = null;
    @org.jetbrains.annotations.Nullable()
    private final java.lang.String store = null;
    @org.jetbrains.annotations.Nullable()
    private final java.lang.String id = null;
    
    public CouponDto(@com.squareup.moshi.Json(name = "coupon_code")
    @org.jetbrains.annotations.Nullable()
    java.lang.String couponCode, @com.squareup.moshi.Json(name = "code")
    @org.jetbrains.annotations.Nullable()
    java.lang.String code, @com.squareup.moshi.Json(name = "title")
    @org.jetbrains.annotations.Nullable()
    java.lang.String title, @com.squareup.moshi.Json(name = "description")
    @org.jetbrains.annotations.Nullable()
    java.lang.String description, @com.squareup.moshi.Json(name = "desc")
    @org.jetbrains.annotations.Nullable()
    java.lang.String desc, @com.squareup.moshi.Json(name = "discount")
    @org.jetbrains.annotations.Nullable()
    java.lang.String discount, @com.squareup.moshi.Json(name = "discount_amount")
    @org.jetbrains.annotations.Nullable()
    java.lang.String discountAmount, @com.squareup.moshi.Json(name = "min_cart_value")
    @org.jetbrains.annotations.Nullable()
    java.lang.String minCartValue, @com.squareup.moshi.Json(name = "min_amount")
    @org.jetbrains.annotations.Nullable()
    java.lang.String minAmount, @com.squareup.moshi.Json(name = "expiry")
    @org.jetbrains.annotations.Nullable()
    java.lang.String expiry, @com.squareup.moshi.Json(name = "expiry_date")
    @org.jetbrains.annotations.Nullable()
    java.lang.String expiryDate, @com.squareup.moshi.Json(name = "type")
    @org.jetbrains.annotations.Nullable()
    java.lang.String type, @com.squareup.moshi.Json(name = "category")
    @org.jetbrains.annotations.Nullable()
    java.lang.String category, @com.squareup.moshi.Json(name = "store")
    @org.jetbrains.annotations.Nullable()
    java.lang.String store, @com.squareup.moshi.Json(name = "id")
    @org.jetbrains.annotations.Nullable()
    java.lang.String id) {
        super();
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.String getCouponCode() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.String getCode() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.String getTitle() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.String getDescription() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.String getDesc() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.String getDiscount() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.String getDiscountAmount() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.String getMinCartValue() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.String getMinAmount() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.String getExpiry() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.String getExpiryDate() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.String getType() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.String getCategory() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.String getStore() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.String getId() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String getResolvedCode() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String getResolvedDescription() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String getResolvedMinCartValue() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String getResolvedDiscount() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String getResolvedExpiry() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.String component1() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.String component10() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.String component11() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.String component12() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.String component13() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.String component14() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.String component15() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.String component2() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.String component3() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.String component4() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.String component5() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.String component6() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.String component7() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.String component8() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.String component9() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final com.buyhatke.coupons.data.model.CouponDto copy(@com.squareup.moshi.Json(name = "coupon_code")
    @org.jetbrains.annotations.Nullable()
    java.lang.String couponCode, @com.squareup.moshi.Json(name = "code")
    @org.jetbrains.annotations.Nullable()
    java.lang.String code, @com.squareup.moshi.Json(name = "title")
    @org.jetbrains.annotations.Nullable()
    java.lang.String title, @com.squareup.moshi.Json(name = "description")
    @org.jetbrains.annotations.Nullable()
    java.lang.String description, @com.squareup.moshi.Json(name = "desc")
    @org.jetbrains.annotations.Nullable()
    java.lang.String desc, @com.squareup.moshi.Json(name = "discount")
    @org.jetbrains.annotations.Nullable()
    java.lang.String discount, @com.squareup.moshi.Json(name = "discount_amount")
    @org.jetbrains.annotations.Nullable()
    java.lang.String discountAmount, @com.squareup.moshi.Json(name = "min_cart_value")
    @org.jetbrains.annotations.Nullable()
    java.lang.String minCartValue, @com.squareup.moshi.Json(name = "min_amount")
    @org.jetbrains.annotations.Nullable()
    java.lang.String minAmount, @com.squareup.moshi.Json(name = "expiry")
    @org.jetbrains.annotations.Nullable()
    java.lang.String expiry, @com.squareup.moshi.Json(name = "expiry_date")
    @org.jetbrains.annotations.Nullable()
    java.lang.String expiryDate, @com.squareup.moshi.Json(name = "type")
    @org.jetbrains.annotations.Nullable()
    java.lang.String type, @com.squareup.moshi.Json(name = "category")
    @org.jetbrains.annotations.Nullable()
    java.lang.String category, @com.squareup.moshi.Json(name = "store")
    @org.jetbrains.annotations.Nullable()
    java.lang.String store, @com.squareup.moshi.Json(name = "id")
    @org.jetbrains.annotations.Nullable()
    java.lang.String id) {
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