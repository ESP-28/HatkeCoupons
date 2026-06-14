package com.buyhatke.coupons.domain.repository;

import com.buyhatke.coupons.domain.model.Coupon;
import com.buyhatke.coupons.util.NetworkResult;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\"\u0010\u0002\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u00032\u0006\u0010\u0006\u001a\u00020\u0007H\u00a6@\u00a2\u0006\u0002\u0010\b\u00a8\u0006\t"}, d2 = {"Lcom/buyhatke/coupons/domain/repository/CouponRepository;", "", "getCoupons", "Lcom/buyhatke/coupons/util/NetworkResult;", "", "Lcom/buyhatke/coupons/domain/model/Coupon;", "pos", "", "(ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_debug"})
public abstract interface CouponRepository {
    
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object getCoupons(int pos, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super com.buyhatke.coupons.util.NetworkResult<? extends java.util.List<com.buyhatke.coupons.domain.model.Coupon>>> $completion);
}