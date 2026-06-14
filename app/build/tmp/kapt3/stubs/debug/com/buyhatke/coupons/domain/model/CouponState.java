package com.buyhatke.coupons.domain.model;

import android.os.Parcelable;
import kotlinx.parcelize.Parcelize;

/**
 * The current state of a coupon during the application flow.
 */
@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006\u00a8\u0006\u0007"}, d2 = {"Lcom/buyhatke/coupons/domain/model/CouponState;", "", "(Ljava/lang/String;I)V", "PENDING", "TRYING", "SUCCESS", "FAILED", "app_debug"})
public enum CouponState {
    /*public static final*/ PENDING /* = new PENDING() */,
    /*public static final*/ TRYING /* = new TRYING() */,
    /*public static final*/ SUCCESS /* = new SUCCESS() */,
    /*public static final*/ FAILED /* = new FAILED() */;
    
    CouponState() {
    }
    
    @org.jetbrains.annotations.NotNull()
    public static kotlin.enums.EnumEntries<com.buyhatke.coupons.domain.model.CouponState> getEntries() {
        return null;
    }
}