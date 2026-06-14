package com.buyhatke.coupons.util;

import android.net.Uri;

/**
 * Maps URLs to site identifiers and detects checkout pages.
 */
@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\u00020\u0001:\u0001\fB\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u000e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006J\u000e\u0010\u0007\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u0006J\u000e\u0010\t\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u000b\u00a8\u0006\r"}, d2 = {"Lcom/buyhatke/coupons/util/SiteDetector;", "", "()V", "detectSite", "Lcom/buyhatke/coupons/util/SiteDetector$Site;", "url", "", "isCheckoutPage", "", "siteForPos", "pos", "", "Site", "app_debug"})
public final class SiteDetector {
    @org.jetbrains.annotations.NotNull()
    public static final com.buyhatke.coupons.util.SiteDetector INSTANCE = null;
    
    private SiteDetector() {
        super();
    }
    
    @org.jetbrains.annotations.NotNull()
    public final com.buyhatke.coupons.util.SiteDetector.Site detectSite(@org.jetbrains.annotations.NotNull()
    java.lang.String url) {
        return null;
    }
    
    public final boolean isCheckoutPage(@org.jetbrains.annotations.NotNull()
    java.lang.String url) {
        return false;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final com.buyhatke.coupons.util.SiteDetector.Site siteForPos(int pos) {
        return null;
    }
    
    @kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u001f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u00a2\u0006\u0002\u0010\u0007R\u0011\u0010\u0006\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000f\u00a8\u0006\u0010"}, d2 = {"Lcom/buyhatke/coupons/util/SiteDetector$Site;", "", "pos", "", "displayName", "", "baseHost", "(Ljava/lang/String;IILjava/lang/String;Ljava/lang/String;)V", "getBaseHost", "()Ljava/lang/String;", "getDisplayName", "getPos", "()I", "JABONG", "MYNTRA", "UNKNOWN", "app_debug"})
    public static enum Site {
        /*public static final*/ JABONG /* = new JABONG(0, null, null) */,
        /*public static final*/ MYNTRA /* = new MYNTRA(0, null, null) */,
        /*public static final*/ UNKNOWN /* = new UNKNOWN(0, null, null) */;
        private final int pos = 0;
        @org.jetbrains.annotations.NotNull()
        private final java.lang.String displayName = null;
        @org.jetbrains.annotations.NotNull()
        private final java.lang.String baseHost = null;
        
        Site(int pos, java.lang.String displayName, java.lang.String baseHost) {
        }
        
        public final int getPos() {
            return 0;
        }
        
        @org.jetbrains.annotations.NotNull()
        public final java.lang.String getDisplayName() {
            return null;
        }
        
        @org.jetbrains.annotations.NotNull()
        public final java.lang.String getBaseHost() {
            return null;
        }
        
        @org.jetbrains.annotations.NotNull()
        public static kotlin.enums.EnumEntries<com.buyhatke.coupons.util.SiteDetector.Site> getEntries() {
            return null;
        }
    }
}