package com.buyhatke.coupons.data.repository;

import android.util.Log;
import com.buyhatke.coupons.data.api.CouponApiService;
import com.buyhatke.coupons.data.local.CouponCacheDataStore;
import com.buyhatke.coupons.data.model.CouponDto;
import com.buyhatke.coupons.domain.model.Coupon;
import com.buyhatke.coupons.domain.repository.CouponRepository;
import com.buyhatke.coupons.util.Constants;
import com.buyhatke.coupons.util.NetworkResult;
import com.squareup.moshi.Moshi;
import com.squareup.moshi.Types;
import retrofit2.HttpException;
import java.io.IOException;
import javax.inject.Inject;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0002\u0010\u000e\n\u0002\b\u0002\u0018\u0000 \u001e2\u00020\u0001:\u0001\u001eB\u001f\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u00a2\u0006\u0002\u0010\bJ\"\u0010\u0014\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00160\u000b0\u00152\u0006\u0010\u0017\u001a\u00020\u0018H\u0096@\u00a2\u0006\u0002\u0010\u0019J\u0018\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00160\u000b*\b\u0012\u0004\u0012\u00020\f0\u000bH\u0002J\f\u0010\u001b\u001a\u00020\u001c*\u00020\u001dH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000RW\u0010\t\u001a>\u0012\u0018\u0012\u0016\u0012\u0004\u0012\u00020\f \r*\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000b0\u000b \r*\u001e\u0012\u0018\u0012\u0016\u0012\u0004\u0012\u00020\f \r*\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000b0\u000b\u0018\u00010\n0\n8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u000e\u0010\u000fR\u0016\u0010\u0012\u001a\n \r*\u0004\u0018\u00010\u00130\u0013X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u001f"}, d2 = {"Lcom/buyhatke/coupons/data/repository/CouponRepositoryImpl;", "Lcom/buyhatke/coupons/domain/repository/CouponRepository;", "apiService", "Lcom/buyhatke/coupons/data/api/CouponApiService;", "cache", "Lcom/buyhatke/coupons/data/local/CouponCacheDataStore;", "moshi", "Lcom/squareup/moshi/Moshi;", "(Lcom/buyhatke/coupons/data/api/CouponApiService;Lcom/buyhatke/coupons/data/local/CouponCacheDataStore;Lcom/squareup/moshi/Moshi;)V", "listAdapter", "Lcom/squareup/moshi/JsonAdapter;", "", "Lcom/buyhatke/coupons/data/model/CouponDto;", "kotlin.jvm.PlatformType", "getListAdapter", "()Lcom/squareup/moshi/JsonAdapter;", "listAdapter$delegate", "Lkotlin/Lazy;", "listType", "Ljava/lang/reflect/ParameterizedType;", "getCoupons", "Lcom/buyhatke/coupons/util/NetworkResult;", "Lcom/buyhatke/coupons/domain/model/Coupon;", "pos", "", "(ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "mapToDomain", "parseDiscountValue", "", "", "Companion", "app_debug"})
public final class CouponRepositoryImpl implements com.buyhatke.coupons.domain.repository.CouponRepository {
    @org.jetbrains.annotations.NotNull()
    private final com.buyhatke.coupons.data.api.CouponApiService apiService = null;
    @org.jetbrains.annotations.NotNull()
    private final com.buyhatke.coupons.data.local.CouponCacheDataStore cache = null;
    @org.jetbrains.annotations.NotNull()
    private final com.squareup.moshi.Moshi moshi = null;
    private final java.lang.reflect.ParameterizedType listType = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlin.Lazy listAdapter$delegate = null;
    @org.jetbrains.annotations.NotNull()
    private static final java.lang.String TAG = "CouponRepository";
    @org.jetbrains.annotations.NotNull()
    public static final com.buyhatke.coupons.data.repository.CouponRepositoryImpl.Companion Companion = null;
    
    @javax.inject.Inject()
    public CouponRepositoryImpl(@org.jetbrains.annotations.NotNull()
    com.buyhatke.coupons.data.api.CouponApiService apiService, @org.jetbrains.annotations.NotNull()
    com.buyhatke.coupons.data.local.CouponCacheDataStore cache, @org.jetbrains.annotations.NotNull()
    com.squareup.moshi.Moshi moshi) {
        super();
    }
    
    private final com.squareup.moshi.JsonAdapter<java.util.List<com.buyhatke.coupons.data.model.CouponDto>> getListAdapter() {
        return null;
    }
    
    @java.lang.Override()
    @org.jetbrains.annotations.Nullable()
    public java.lang.Object getCoupons(int pos, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super com.buyhatke.coupons.util.NetworkResult<? extends java.util.List<com.buyhatke.coupons.domain.model.Coupon>>> $completion) {
        return null;
    }
    
    private final java.util.List<com.buyhatke.coupons.domain.model.Coupon> mapToDomain(java.util.List<com.buyhatke.coupons.data.model.CouponDto> $this$mapToDomain) {
        return null;
    }
    
    private final double parseDiscountValue(java.lang.String $this$parseDiscountValue) {
        return 0.0;
    }
    
    @kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0005"}, d2 = {"Lcom/buyhatke/coupons/data/repository/CouponRepositoryImpl$Companion;", "", "()V", "TAG", "", "app_debug"})
    public static final class Companion {
        
        private Companion() {
            super();
        }
    }
}