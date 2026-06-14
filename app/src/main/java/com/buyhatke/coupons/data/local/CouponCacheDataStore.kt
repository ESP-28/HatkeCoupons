package com.buyhatke.coupons.data.local

import android.util.Log
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.longPreferencesKey
import androidx.datastore.preferences.core.stringPreferencesKey
import com.buyhatke.coupons.util.Constants
import kotlinx.coroutines.flow.firstOrNull
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class CouponCacheDataStore @Inject constructor(
    private val dataStore: DataStore<Preferences>
) {

    suspend fun getCachedCoupons(pos: Int): String? {
        return try {
            val prefs = dataStore.data.firstOrNull() ?: return null
            val timestamp = prefs[timestampKey(pos)] ?: return null
            val isExpired = System.currentTimeMillis() - timestamp > Constants.CACHE_TTL_MS
            if (isExpired) {
                clearCache(pos)
                return null
            }
            prefs[cacheKey(pos)]
        } catch (e: Exception) {
            Log.w(TAG, "Cache read failed for pos=$pos", e)
            null
        }
    }

    suspend fun saveCoupons(pos: Int, json: String) {
        try {
            dataStore.edit { prefs ->
                prefs[cacheKey(pos)] = json
                prefs[timestampKey(pos)] = System.currentTimeMillis()
            }
        } catch (e: Exception) {
            Log.w(TAG, "Cache write failed for pos=$pos", e)
        }
    }

    suspend fun clearCache(pos: Int) {
        dataStore.edit { prefs ->
            prefs.remove(cacheKey(pos))
            prefs.remove(timestampKey(pos))
        }
    }

    private fun cacheKey(pos: Int) =
        stringPreferencesKey("${Constants.PREF_KEY_COUPON_CACHE_PREFIX}$pos")

    private fun timestampKey(pos: Int) =
        longPreferencesKey("${Constants.PREF_KEY_CACHE_TIMESTAMP_PREFIX}$pos")

    companion object {
        private const val TAG = "CouponCacheDataStore"
    }
}
