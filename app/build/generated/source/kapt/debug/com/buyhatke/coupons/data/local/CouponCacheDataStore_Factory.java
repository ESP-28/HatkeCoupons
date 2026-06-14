package com.buyhatke.coupons.data.local;

import androidx.datastore.core.DataStore;
import androidx.datastore.preferences.core.Preferences;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.annotation.processing.Generated;
import javax.inject.Provider;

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
public final class CouponCacheDataStore_Factory implements Factory<CouponCacheDataStore> {
  private final Provider<DataStore<Preferences>> dataStoreProvider;

  public CouponCacheDataStore_Factory(Provider<DataStore<Preferences>> dataStoreProvider) {
    this.dataStoreProvider = dataStoreProvider;
  }

  @Override
  public CouponCacheDataStore get() {
    return newInstance(dataStoreProvider.get());
  }

  public static CouponCacheDataStore_Factory create(
      Provider<DataStore<Preferences>> dataStoreProvider) {
    return new CouponCacheDataStore_Factory(dataStoreProvider);
  }

  public static CouponCacheDataStore newInstance(DataStore<Preferences> dataStore) {
    return new CouponCacheDataStore(dataStore);
  }
}
