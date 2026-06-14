package com.buyhatke.coupons

import app.cash.turbine.test
import com.buyhatke.coupons.domain.model.Coupon
import com.buyhatke.coupons.domain.model.CouponState
import com.buyhatke.coupons.domain.usecase.ApplyCouponsUseCase
import com.buyhatke.coupons.domain.usecase.GetBestCouponUseCase
import kotlinx.coroutines.test.runTest
import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Assertions.assertNotNull
import org.junit.jupiter.api.Assertions.assertNull
import org.junit.jupiter.api.Assertions.assertTrue
import org.junit.jupiter.api.BeforeEach
import org.junit.jupiter.api.Test

class ApplyCouponsUseCaseTest {

    private lateinit var useCase: ApplyCouponsUseCase

    @BeforeEach
    fun setUp() {
        useCase = ApplyCouponsUseCase(GetBestCouponUseCase())
    }

    @Test
    fun `emits initial PENDING state for all coupons`() = runTest {
        val coupons = listOf(fakeCoupon("A"), fakeCoupon("B"))

        useCase.invoke(coupons) { ApplyCouponsUseCase.ApplyResult.Failure("test") }.test {
            val first = awaitItem()
            assertTrue(first.coupons.all { it.state == CouponState.PENDING })
            cancelAndIgnoreRemainingEvents()
        }
    }

    @Test
    fun `emits complete=true on final emission`() = runTest {
        val coupons = listOf(fakeCoupon("A"))

        useCase.invoke(coupons) { ApplyCouponsUseCase.ApplyResult.Success(100.0) }.test {
            var lastProgress: ApplyCouponsUseCase.ApplyProgress? = null
            var item = awaitItem()
            while (!item.isComplete) {
                lastProgress = item
                item = awaitItem()
            }
            assertTrue(item.isComplete)
            awaitComplete()
        }
    }

    @Test
    fun `best coupon is null when all coupons fail`() = runTest {
        val coupons = listOf(fakeCoupon("A"), fakeCoupon("B"))

        useCase.invoke(coupons) { ApplyCouponsUseCase.ApplyResult.Failure("no match") }.test {
            var lastProgress: ApplyCouponsUseCase.ApplyProgress? = null
            for (i in 0 until 100) {
                val item = awaitItem()
                lastProgress = item
                if (item.isComplete) break
            }
            assertNull(lastProgress?.bestSoFar)
            awaitComplete()
        }
    }

    @Test
    fun `best coupon is set when a coupon succeeds`() = runTest {
        val coupons = listOf(fakeCoupon("A"), fakeCoupon("B"))
        val results = mutableListOf(
            ApplyCouponsUseCase.ApplyResult.Success(200.0),
            ApplyCouponsUseCase.ApplyResult.Failure("no")
        )

        useCase.invoke(coupons) { results.removeFirst() }.test {
            var lastProgress: ApplyCouponsUseCase.ApplyProgress? = null
            for (i in 0 until 100) {
                val item = awaitItem()
                lastProgress = item
                if (item.isComplete) break
            }
            assertNotNull(lastProgress?.bestSoFar)
            assertEquals("A", lastProgress?.bestSoFar?.code)
            awaitComplete()
        }
    }

    @Test
    fun `total count matches input coupons size`() = runTest {
        val coupons = List(5) { fakeCoupon("C$it") }

        useCase.invoke(coupons) { ApplyCouponsUseCase.ApplyResult.Failure("x") }.test {
            val first = awaitItem()
            assertEquals(5, first.total)
            cancelAndIgnoreRemainingEvents()
        }
    }

    private fun fakeCoupon(code: String) = Coupon(
        code = code, description = "", discountRaw = "0", discountAmount = 0.0,
        minCartValue = 0.0, expiryDate = "", type = "flat", category = ""
    )
}
