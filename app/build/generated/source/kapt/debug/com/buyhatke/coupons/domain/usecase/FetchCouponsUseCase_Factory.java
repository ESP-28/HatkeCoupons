package com.buyhatke.coupons.domain.usecase;

import com.buyhatke.coupons.domain.repository.CouponRepository;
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
public final class FetchCouponsUseCase_Factory implements Factory<FetchCouponsUseCase> {
  private final Provider<CouponRepository> repositoryProvider;

  public FetchCouponsUseCase_Factory(Provider<CouponRepository> repositoryProvider) {
    this.repositoryProvider = repositoryProvider;
  }

  @Override
  public FetchCouponsUseCase get() {
    return newInstance(repositoryProvider.get());
  }

  public static FetchCouponsUseCase_Factory create(Provider<CouponRepository> repositoryProvider) {
    return new FetchCouponsUseCase_Factory(repositoryProvider);
  }

  public static FetchCouponsUseCase newInstance(CouponRepository repository) {
    return new FetchCouponsUseCase(repository);
  }
}
