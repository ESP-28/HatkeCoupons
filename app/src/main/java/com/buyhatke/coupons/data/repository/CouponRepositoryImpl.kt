package com.buyhatke.coupons.data.repository

import android.util.Log
import com.buyhatke.coupons.data.api.CouponApiService
import com.buyhatke.coupons.data.local.CouponCacheDataStore
import com.buyhatke.coupons.data.model.CouponDto
import com.buyhatke.coupons.domain.model.Coupon
import com.buyhatke.coupons.domain.repository.CouponRepository
import com.buyhatke.coupons.util.Constants
import com.buyhatke.coupons.util.NetworkResult
import com.squareup.moshi.Moshi
import com.squareup.moshi.Types
import kotlinx.coroutines.delay
import retrofit2.HttpException
import java.io.IOException
import javax.inject.Inject

class CouponRepositoryImpl @Inject constructor(
    private val apiService: CouponApiService,
    private val cache: CouponCacheDataStore,
    private val moshi: Moshi
) : CouponRepository {

    private val listType = Types.newParameterizedType(List::class.java, CouponDto::class.java)
    private val listAdapter by lazy { moshi.adapter<List<CouponDto>>(listType) }

    override suspend fun getCoupons(pos: Int): NetworkResult<List<Coupon>> {
        // 1. Try cache first
        cache.getCachedCoupons(pos)?.let { json ->
            runCatching { listAdapter.fromJson(json) }
                .getOrNull()
                ?.let { dtos ->
                    Log.d(TAG, "Cache hit for pos=$pos (${dtos.size} coupons)")
                    return NetworkResult.Success(dtos.mapToDomain())
                }
        }

        // 2. Fetch from network with exponential backoff retry
        repeat(Constants.MAX_RETRIES) { attempt ->
            try {
                val response = apiService.getCoupons(pos)
                val dtos = response.getCouponList()
                val validDtos = dtos.filter { it.resolvedCode.isNotBlank() }
                Log.i(TAG, "API success for pos=$pos: ${validDtos.size} valid coupons")

                // Persist to cache
                runCatching { listAdapter.toJson(validDtos) }
                    .getOrNull()
                    ?.let { json -> cache.saveCoupons(pos, json) }

                return NetworkResult.Success(validDtos.mapToDomain())
            } catch (e: IOException) {
                Log.w(TAG, "Network error on attempt ${attempt + 1}", e)
                if (attempt < Constants.MAX_RETRIES - 1) {
                    delay(Constants.RETRY_BASE_DELAY_MS * (1L shl attempt))
                } else {
                    return NetworkResult.Error("No internet connection. Check your network.", null)
                }
            } catch (e: HttpException) {
                Log.e(TAG, "HTTP ${e.code()} on attempt ${attempt + 1}", e)
                if (attempt < Constants.MAX_RETRIES - 1) {
                    delay(Constants.RETRY_BASE_DELAY_MS * (1L shl attempt))
                } else {
                    return NetworkResult.Error("Server error (${e.code()}). Please try again.", e.code())
                }
            } catch (e: Exception) {
                Log.e(TAG, "Unexpected error on attempt ${attempt + 1}", e)
                return NetworkResult.Error("Unexpected error: ${e.message}", null)
            }
        }

        return NetworkResult.Error("Failed after ${Constants.MAX_RETRIES} attempts.", null)
    }

    private fun List<CouponDto>.mapToDomain(): List<Coupon> = mapNotNull { dto ->
        val code = dto.resolvedCode.takeIf { it.isNotBlank() } ?: return@mapNotNull null
        Coupon(
            code = code,
            description = dto.resolvedDescription,
            discountRaw = dto.resolvedDiscount,
            discountAmount = dto.resolvedDiscount.parseDiscountValue(),
            minCartValue = dto.resolvedMinCartValue.parseDiscountValue(),
            expiryDate = dto.resolvedExpiry,
            type = dto.type ?: "unknown",
            category = dto.category ?: "",
        )
    }

    private fun String.parseDiscountValue(): Double =
        replace("[^0-9.]".toRegex(), "").toDoubleOrNull() ?: 0.0

    companion object {
        private const val TAG = "CouponRepository"
    }
}
