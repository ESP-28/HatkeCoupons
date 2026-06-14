package com.buyhatke.coupons.util

object Constants {

    // API
    const val BASE_URL = "http://coupons.buyhatke.com/PickCoupon/FreshCoupon/"
    const val COUPON_ENDPOINT = "getCoupons.php"
    const val POS_JABONG = 1
    const val POS_MYNTRA = 2
    const val CONNECT_TIMEOUT_SEC = 15L
    const val READ_TIMEOUT_SEC = 20L

    // Caching
    const val CACHE_TTL_MS = 15 * 60 * 1000L // 15 minutes
    const val DATASTORE_PREFERENCES_NAME = "hatke_prefs"
    const val PREF_KEY_COUPON_CACHE_PREFIX = "coupon_cache_pos_"
    const val PREF_KEY_CACHE_TIMESTAMP_PREFIX = "cache_ts_pos_"

    // Site URLs
    const val URL_JABONG = "https://www.jabong.com"
    const val URL_MYNTRA = "https://www.myntra.com"

    // Checkout detection — URL path segments that indicate a checkout page
    val CHECKOUT_URL_PATTERNS = listOf(
        "/checkout", "/cart", "/bag", "/payment", "/pay",
        "/order", "/billing", "/shipping"
    )

    // Intent actions (LocalBroadcast)
    const val ACTION_SHOW_BUBBLE = "com.buyhatke.coupons.SHOW_BUBBLE"
    const val ACTION_HIDE_BUBBLE = "com.buyhatke.coupons.HIDE_BUBBLE"
    const val ACTION_BUBBLE_TAPPED = "com.buyhatke.coupons.BUBBLE_TAPPED"
    const val EXTRA_SITE_POS = "extra_site_pos"
    const val EXTRA_PAGE_URL = "extra_page_url"

    // Notification
    const val NOTIFICATION_ID_BUBBLE = 1001
    const val NOTIFICATION_CHANNEL_ID = "hatke_bubble_channel"

    // Retry
    const val MAX_RETRIES = 3
    const val RETRY_BASE_DELAY_MS = 500L

    // JS injection delays (ms) — give DOM time to settle
    const val JS_INJECT_DELAY_MS = 300L
    const val JS_COUPON_APPLY_TIMEOUT_MS = 5000L

    // Animation
    const val BUBBLE_PULSE_DURATION_MS = 1500L
    const val COUPON_ITEM_STAGGER_MS = 50L
    const val RESULT_COUNT_UP_DURATION_MS = 1200L
}
