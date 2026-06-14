package com.buyhatke.coupons.data.repository;

import com.buyhatke.coupons.data.api.CouponApiService;
import com.buyhatke.coupons.data.local.CouponCacheDataStore;
import com.squareup.moshi.Moshi;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.annotation.processing.Generated;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
@Generated(
    value = "dagger.internal.codegen.ComponentProcessor",
    comments = "https://dagger.dev"
)
@SuppressWarnings({
    "unchecked",
    "rawtypes",
    "KotlinInternal",
    "KotlinInternalInJava",
    "cast"
})
public final class CouponRepositoryImpl_Factory implements Factory<CouponRepositoryImpl> {
  private final Provider<CouponApiService> apiServiceProvider;

  private final Provider<CouponCacheDataStore> cacheProvider;

  private final Provider<Moshi> moshiProvider;

  public CouponRepositoryImpl_Factory(Provider<CouponApiService> apiServiceProvider,
      Provider<CouponCacheDataStore> cacheProvider, Provider<Moshi> moshiProvider) {
    this.apiServiceProvider = apiServiceProvider;
    this.cacheProvider = cacheProvider;
    this.moshiProvider = moshiProvider;
  }

  @Override
  public CouponRepositoryImpl get() {
    return newInstance(apiServiceProvider.get(), cacheProvider.get(), moshiProvider.get());
  }

  public static CouponRepositoryImpl_Factory create(Provider<CouponApiService> apiServiceProvider,
      Provider<CouponCacheDataStore> cacheProvider, Provider<Moshi> moshiProvider) {
    return new CouponRepositoryImpl_Factory(apiServiceProvider, cacheProvider, moshiProvider);
  }

  public static CouponRepositoryImpl newInstance(CouponApiService apiService,
      CouponCacheDataStore cache, Moshi moshi) {
    return new CouponRepositoryImpl(apiService, cache, moshi);
  }
}
