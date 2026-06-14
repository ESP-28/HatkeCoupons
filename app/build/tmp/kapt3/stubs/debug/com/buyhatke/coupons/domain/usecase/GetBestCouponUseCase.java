package com.buyhatke.coupons.domain.usecase;

import com.buyhatke.coupons.domain.model.Coupon;
import com.buyhatke.coupons.domain.model.CouponState;
import javax.inject.Inject;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\u0018\u00002\u00020\u0001B\u0007\b\u0007\u00a2\u0006\u0002\u0010\u0002J\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00042\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0006H\u0086\u0002\u00a8\u0006\u0007"}, d2 = {"Lcom/buyhatke/coupons/domain/usecase/GetBestCouponUseCase;", "", "()V", "invoke", "Lcom/buyhatke/coupons/domain/model/Coupon;", "coupons", "", "app_debug"})
public final class GetBestCouponUseCase {
    
    @javax.inject.Inject()
    public GetBestCouponUseCase() {
        super();
    }
    
    /**
     * Returns the coupon with the highest applied discount from the list of tried coupons.
     * Only considers coupons that have state SUCCESS and appliedDiscount > 0.
     */
    @org.jetbrains.annotations.Nullable()
    public final com.buyhatke.coupons.domain.model.Coupon invoke(@org.jetbrains.annotations.NotNull()
    java.util.List<com.buyhatke.coupons.domain.model.Coupon> coupons) {
        return null;
    }
}