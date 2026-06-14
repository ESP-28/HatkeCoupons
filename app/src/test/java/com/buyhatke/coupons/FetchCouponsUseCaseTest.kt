package com.buyhatke.coupons

import com.buyhatke.coupons.domain.model.Coupon
import com.buyhatke.coupons.domain.repository.CouponRepository
import com.buyhatke.coupons.domain.usecase.FetchCouponsUseCase
import com.buyhatke.coupons.util.NetworkResult
import io.mockk.coEvery
import io.mockk.coVerify
import io.mockk.mockk
import kotlinx.coroutines.test.runTest
import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Assertions.assertTrue
import org.junit.jupiter.api.BeforeEach
import org.junit.jupiter.api.Test

class FetchCouponsUseCaseTest {

    private lateinit var repository: CouponRepository
    private lateinit var useCase: FetchCouponsUseCase

    @BeforeEach
    fun setUp() {
        repository = mockk()
        useCase = FetchCouponsUseCase(repository)
    }

    @Test
    fun `delegates to repository with correct pos`() = runTest {
        coEvery { repository.getCoupons(1) } returns NetworkResult.Success(emptyList())
        useCase(1)
        coVerify { repository.getCoupons(1) }
    }

    @Test
    fun `returns Success with coupon list on success`() = runTest {
        val coupons = listOf(fakeCoupon("SAVE20"), fakeCoupon("FLAT10"))
        coEvery { repository.getCoupons(2) } returns NetworkResult.Success(coupons)

        val result = useCase(2)

        assertTrue(result is NetworkResult.Success)
        assertEquals(2, (result as NetworkResult.Success).data.size)
    }

    @Test
    fun `returns Error when repository returns Error`() = runTest {
        coEvery { repository.getCoupons(1) } returns NetworkResult.Error("No internet", null)

        val result = useCase(1)

        assertTrue(result is NetworkResult.Error)
        assertEquals("No internet", (result as NetworkResult.Error).message)
    }

    @Test
    fun `returns empty list Success when API has no coupons`() = runTest {
        coEvery { repository.getCoupons(2) } returns NetworkResult.Success(emptyList())

        val result = useCase(2)

        assertTrue(result is NetworkResult.Success)
        assertEquals(0, (result as NetworkResult.Success).data.size)
    }

    private fun fakeCoupon(code: String) = Coupon(
        code = code, description = "", discountRaw = "10", discountAmount = 10.0,
        minCartValue = 0.0, expiryDate = "", type = "flat", category = ""
    )
}
