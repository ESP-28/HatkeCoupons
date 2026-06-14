package com.buyhatke.coupons.domain.usecase;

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
public final class ApplyCouponsUseCase_Factory implements Factory<ApplyCouponsUseCase> {
  private final Provider<GetBestCouponUseCase> getBestCouponProvider;

  public ApplyCouponsUseCase_Factory(Provider<GetBestCouponUseCase> getBestCouponProvider) {
    this.getBestCouponProvider = getBestCouponProvider;
  }

  @Override
  public ApplyCouponsUseCase get() {
    return newInstance(getBestCouponProvider.get());
  }

  public static ApplyCouponsUseCase_Factory create(
      Provider<GetBestCouponUseCase> getBestCouponProvider) {
    return new ApplyCouponsUseCase_Factory(getBestCouponProvider);
  }

  public static ApplyCouponsUseCase newInstance(GetBestCouponUseCase getBestCoupon) {
    return new ApplyCouponsUseCase(getBestCoupon);
  }
}
