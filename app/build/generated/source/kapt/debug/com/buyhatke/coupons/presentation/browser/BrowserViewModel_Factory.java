package com.buyhatke.coupons.presentation.browser;

import com.buyhatke.coupons.domain.usecase.ApplyCouponsUseCase;
import com.buyhatke.coupons.domain.usecase.FetchCouponsUseCase;
import com.buyhatke.coupons.domain.usecase.GetBestCouponUseCase;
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
public final class BrowserViewModel_Factory implements Factory<BrowserViewModel> {
  private final Provider<FetchCouponsUseCase> fetchCouponsProvider;

  private final Provider<ApplyCouponsUseCase> applyCouponsProvider;

  private final Provider<GetBestCouponUseCase> getBestCouponProvider;

  public BrowserViewModel_Factory(Provider<FetchCouponsUseCase> fetchCouponsProvider,
      Provider<ApplyCouponsUseCase> applyCouponsProvider,
      Provider<GetBestCouponUseCase> getBestCouponProvider) {
    this.fetchCouponsProvider = fetchCouponsProvider;
    this.applyCouponsProvider = applyCouponsProvider;
    this.getBestCouponProvider = getBestCouponProvider;
  }

  @Override
  public BrowserViewModel get() {
    return newInstance(fetchCouponsProvider.get(), applyCouponsProvider.get(), getBestCouponProvider.get());
  }

  public static BrowserViewModel_Factory create(Provider<FetchCouponsUseCase> fetchCouponsProvider,
      Provider<ApplyCouponsUseCase> applyCouponsProvider,
      Provider<GetBestCouponUseCase> getBestCouponProvider) {
    return new BrowserViewModel_Factory(fetchCouponsProvider, applyCouponsProvider, getBestCouponProvider);
  }

  public static BrowserViewModel newInstance(FetchCouponsUseCase fetchCoupons,
      ApplyCouponsUseCase applyCoupons, GetBestCouponUseCase getBestCoupon) {
    return new BrowserViewModel(fetchCoupons, applyCoupons, getBestCoupon);
  }
}
