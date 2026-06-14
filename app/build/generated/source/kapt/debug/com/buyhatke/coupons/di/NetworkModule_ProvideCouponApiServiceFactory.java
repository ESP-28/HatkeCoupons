package com.buyhatke.coupons.di;

import com.buyhatke.coupons.data.api.CouponApiService;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.annotation.processing.Generated;
import javax.inject.Provider;
import retrofit2.Retrofit;

@ScopeMetadata("javax.inject.Singleton")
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
public final class NetworkModule_ProvideCouponApiServiceFactory implements Factory<CouponApiService> {
  private final Provider<Retrofit> retrofitProvider;

  public NetworkModule_ProvideCouponApiServiceFactory(Provider<Retrofit> retrofitProvider) {
    this.retrofitProvider = retrofitProvider;
  }

  @Override
  public CouponApiService get() {
    return provideCouponApiService(retrofitProvider.get());
  }

  public static NetworkModule_ProvideCouponApiServiceFactory create(
      Provider<Retrofit> retrofitProvider) {
    return new NetworkModule_ProvideCouponApiServiceFactory(retrofitProvider);
  }

  public static CouponApiService provideCouponApiService(Retrofit retrofit) {
    return Preconditions.checkNotNullFromProvides(NetworkModule.INSTANCE.provideCouponApiService(retrofit));
  }
}
