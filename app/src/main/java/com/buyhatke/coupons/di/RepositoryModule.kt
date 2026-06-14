package com.buyhatke.coupons.di

import com.buyhatke.coupons.data.repository.CouponRepositoryImpl
import com.buyhatke.coupons.domain.repository.CouponRepository
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
abstract class RepositoryModule {

    @Binds
    @Singleton
    abstract fun bindCouponRepository(impl: CouponRepositoryImpl): CouponRepository
}
