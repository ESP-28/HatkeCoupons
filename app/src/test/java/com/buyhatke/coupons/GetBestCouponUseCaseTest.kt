package com.buyhatke.coupons

import com.buyhatke.coupons.domain.model.Coupon
import com.buyhatke.coupons.domain.model.CouponState
import com.buyhatke.coupons.domain.usecase.GetBestCouponUseCase
import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Assertions.assertNull
import org.junit.jupiter.api.BeforeEach
import org.junit.jupiter.api.Test

class GetBestCouponUseCaseTest {

    private lateinit var useCase: GetBestCouponUseCase

    @BeforeEach
    fun setUp() {
        useCase = GetBestCouponUseCase()
    }

    @Test
    fun `returns null for empty list`() {
        assertNull(useCase(emptyList()))
    }

    @Test
    fun `returns null when no coupons succeeded`() {
        val coupons = listOf(
            fakeCoupon("A", CouponState.FAILED, 0.0),
            fakeCoupon("B", CouponState.PENDING, 0.0),
        )
        assertNull(useCase(coupons))
    }

    @Test
    fun `returns single successful coupon`() {
        val coupons = listOf(fakeCoupon("A", CouponState.SUCCESS, 150.0))
        assertEquals("A", useCase(coupons)?.code)
    }

    @Test
    fun `returns coupon with highest appliedDiscount`() {
        val coupons = listOf(
            fakeCoupon("LOW", CouponState.SUCCESS, 100.0),
            fakeCoupon("HIGH", CouponState.SUCCESS, 500.0),
            fakeCoupon("MID", CouponState.SUCCESS, 250.0),
        )
        assertEquals("HIGH", useCase(coupons)?.code)
    }

    @Test
    fun `ignores failed coupons when finding best`() {
        val coupons = listOf(
            fakeCoupon("FAIL", CouponState.FAILED, 999.0),
            fakeCoupon("WIN", CouponState.SUCCESS, 200.0),
        )
        assertEquals("WIN", useCase(coupons)?.code)
    }

    @Test
    fun `returns successful coupon even if appliedDiscount is 0 when no other has discount`() {
        val coupons = listOf(
            fakeCoupon("A", CouponState.SUCCESS, 0.0),
            fakeCoupon("B", CouponState.FAILED, 100.0),
        )
        assertEquals("A", useCase(coupons)?.code)
    }

    private fun fakeCoupon(code: String, state: CouponState, discount: Double) = Coupon(
        code = code,
        description = "desc",
        discountRaw = "$discount",
        discountAmount = discount,
        minCartValue = 0.0,
        expiryDate = "",
        type = "flat",
        category = "",
        state = state,
        appliedDiscount = discount,
    )
}
