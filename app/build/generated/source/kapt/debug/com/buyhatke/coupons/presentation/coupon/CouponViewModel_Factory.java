package com.buyhatke.coupons.presentation.coupon;

import com.buyhatke.coupons.domain.usecase.ApplyCouponsUseCase;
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
public final class CouponViewModel_Factory implements Factory<CouponViewModel> {
  private final Provider<ApplyCouponsUseCase> applyCouponsProvider;

  public CouponViewModel_Factory(Provider<ApplyCouponsUseCase> applyCouponsProvider) {
    this.applyCouponsProvider = applyCouponsProvider;
  }

  @Override
  public CouponViewModel get() {
    return newInstance(applyCouponsProvider.get());
  }

  public static CouponViewModel_Factory create(Provider<ApplyCouponsUseCase> applyCouponsProvider) {
    return new CouponViewModel_Factory(applyCouponsProvider);
  }

  public static CouponViewModel newInstance(ApplyCouponsUseCase applyCoupons) {
    return new CouponViewModel(applyCoupons);
  }
}
