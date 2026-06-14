package com.buyhatke.coupons.domain.usecase;

import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.annotation.processing.Generated;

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
public final class GetBestCouponUseCase_Factory implements Factory<GetBestCouponUseCase> {
  @Override
  public GetBestCouponUseCase get() {
    return newInstance();
  }

  public static GetBestCouponUseCase_Factory create() {
    return InstanceHolder.INSTANCE;
  }

  public static GetBestCouponUseCase newInstance() {
    return new GetBestCouponUseCase();
  }

  private static final class InstanceHolder {
    private static final GetBestCouponUseCase_Factory INSTANCE = new GetBestCouponUseCase_Factory();
  }
}
