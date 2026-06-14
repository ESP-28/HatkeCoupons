package com.buyhatke.coupons.util

import android.net.Uri
import com.buyhatke.coupons.util.Constants.CHECKOUT_URL_PATTERNS
import com.buyhatke.coupons.util.Constants.POS_JABONG
import com.buyhatke.coupons.util.Constants.POS_MYNTRA

/** Maps URLs to site identifiers and detects checkout pages. */
object SiteDetector {

    enum class Site(val pos: Int, val displayName: String, val baseHost: String) {
        JABONG(POS_JABONG, "Jabong", "jabong.com"),
        MYNTRA(POS_MYNTRA, "Myntra", "myntra.com"),
        UNKNOWN(-1, "Unknown", "")
    }

    fun detectSite(url: String): Site {
        if (url.isBlank()) return Site.UNKNOWN
        val host = Uri.parse(url).host?.lowercase() ?: return Site.UNKNOWN
        return when {
            "jabong.com" in host -> Site.JABONG
            "myntra.com" in host -> Site.MYNTRA
            else -> Site.UNKNOWN
        }
    }

    fun isCheckoutPage(url: String): Boolean {
        if (url.isBlank()) return false
        val path = Uri.parse(url).path?.lowercase() ?: return false
        return CHECKOUT_URL_PATTERNS.any { pattern -> path.contains(pattern) }
    }

    fun siteForPos(pos: Int): Site = Site.entries.find { it.pos == pos } ?: Site.UNKNOWN
}
