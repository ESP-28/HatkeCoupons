package com.buyhatke.coupons.util;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u000b\n\u0002\u0010\b\n\u0002\b\f\b\u00c6\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\tX\u0086T\u00a2\u0006\u0002\n\u0000R\u0017\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00040\f\u00a2\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u000e\u0010\u000f\u001a\u00020\tX\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\tX\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\tX\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\tX\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0018X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u0018X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u0018X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u0018X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u001e\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u001f\u001a\u00020\tX\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010 \u001a\u00020\tX\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010!\u001a\u00020\tX\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\"\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010#\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000\u00a8\u0006$"}, d2 = {"Lcom/buyhatke/coupons/util/Constants;", "", "()V", "ACTION_BUBBLE_TAPPED", "", "ACTION_HIDE_BUBBLE", "ACTION_SHOW_BUBBLE", "BASE_URL", "BUBBLE_PULSE_DURATION_MS", "", "CACHE_TTL_MS", "CHECKOUT_URL_PATTERNS", "", "getCHECKOUT_URL_PATTERNS", "()Ljava/util/List;", "CONNECT_TIMEOUT_SEC", "COUPON_ENDPOINT", "COUPON_ITEM_STAGGER_MS", "DATASTORE_PREFERENCES_NAME", "EXTRA_PAGE_URL", "EXTRA_SITE_POS", "JS_COUPON_APPLY_TIMEOUT_MS", "JS_INJECT_DELAY_MS", "MAX_RETRIES", "", "NOTIFICATION_CHANNEL_ID", "NOTIFICATION_ID_BUBBLE", "POS_JABONG", "POS_MYNTRA", "PREF_KEY_CACHE_TIMESTAMP_PREFIX", "PREF_KEY_COUPON_CACHE_PREFIX", "READ_TIMEOUT_SEC", "RESULT_COUNT_UP_DURATION_MS", "RETRY_BASE_DELAY_MS", "URL_JABONG", "URL_MYNTRA", "app_debug"})
public final class Constants {
    @org.jetbrains.annotations.NotNull()
    public static final java.lang.String BASE_URL = "http://coupons.buyhatke.com/PickCoupon/FreshCoupon/";
    @org.jetbrains.annotations.NotNull()
    public static final java.lang.String COUPON_ENDPOINT = "getCoupons.php";
    public static final int POS_JABONG = 1;
    public static final int POS_MYNTRA = 2;
    public static final long CONNECT_TIMEOUT_SEC = 15L;
    public static final long READ_TIMEOUT_SEC = 20L;
    public static final long CACHE_TTL_MS = 900000L;
    @org.jetbrains.annotations.NotNull()
    public static final java.lang.String DATASTORE_PREFERENCES_NAME = "hatke_prefs";
    @org.jetbrains.annotations.NotNull()
    public static final java.lang.String PREF_KEY_COUPON_CACHE_PREFIX = "coupon_cache_pos_";
    @org.jetbrains.annotations.NotNull()
    public static final java.lang.String PREF_KEY_CACHE_TIMESTAMP_PREFIX = "cache_ts_pos_";
    @org.jetbrains.annotations.NotNull()
    public static final java.lang.String URL_JABONG = "https://www.jabong.com";
    @org.jetbrains.annotations.NotNull()
    public static final java.lang.String URL_MYNTRA = "https://www.myntra.com";
    @org.jetbrains.annotations.NotNull()
    private static final java.util.List<java.lang.String> CHECKOUT_URL_PATTERNS = null;
    @org.jetbrains.annotations.NotNull()
    public static final java.lang.String ACTION_SHOW_BUBBLE = "com.buyhatke.coupons.SHOW_BUBBLE";
    @org.jetbrains.annotations.NotNull()
    public static final java.lang.String ACTION_HIDE_BUBBLE = "com.buyhatke.coupons.HIDE_BUBBLE";
    @org.jetbrains.annotations.NotNull()
    public static final java.lang.String ACTION_BUBBLE_TAPPED = "com.buyhatke.coupons.BUBBLE_TAPPED";
    @org.jetbrains.annotations.NotNull()
    public static final java.lang.String EXTRA_SITE_POS = "extra_site_pos";
    @org.jetbrains.annotations.NotNull()
    public static final java.lang.String EXTRA_PAGE_URL = "extra_page_url";
    public static final int NOTIFICATION_ID_BUBBLE = 1001;
    @org.jetbrains.annotations.NotNull()
    public static final java.lang.String NOTIFICATION_CHANNEL_ID = "hatke_bubble_channel";
    public static final int MAX_RETRIES = 3;
    public static final long RETRY_BASE_DELAY_MS = 500L;
    public static final long JS_INJECT_DELAY_MS = 300L;
    public static final long JS_COUPON_APPLY_TIMEOUT_MS = 5000L;
    public static final long BUBBLE_PULSE_DURATION_MS = 1500L;
    public static final long COUPON_ITEM_STAGGER_MS = 50L;
    public static final long RESULT_COUNT_UP_DURATION_MS = 1200L;
    @org.jetbrains.annotations.NotNull()
    public static final com.buyhatke.coupons.util.Constants INSTANCE = null;
    
    private Constants() {
        super();
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.util.List<java.lang.String> getCHECKOUT_URL_PATTERNS() {
        return null;
    }
}