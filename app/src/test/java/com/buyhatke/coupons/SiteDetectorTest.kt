package com.buyhatke.coupons

import com.buyhatke.coupons.util.SiteDetector
import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Assertions.assertFalse
import org.junit.jupiter.api.Assertions.assertTrue
import org.junit.jupiter.api.Test

class SiteDetectorTest {

    @Test
    fun `detectSite returns JABONG for jabong URL`() {
        val result = SiteDetector.detectSite("https://www.jabong.com/cart")
        assertEquals(SiteDetector.Site.JABONG, result)
    }

    @Test
    fun `detectSite returns MYNTRA for myntra URL`() {
        val result = SiteDetector.detectSite("https://www.myntra.com/checkout")
        assertEquals(SiteDetector.Site.MYNTRA, result)
    }

    @Test
    fun `detectSite returns UNKNOWN for unrecognised URL`() {
        val result = SiteDetector.detectSite("https://www.amazon.in/cart")
        assertEquals(SiteDetector.Site.UNKNOWN, result)
    }

    @Test
    fun `detectSite returns UNKNOWN for blank URL`() {
        val result = SiteDetector.detectSite("")
        assertEquals(SiteDetector.Site.UNKNOWN, result)
    }

    @Test
    fun `isCheckoutPage returns true for checkout URL`() {
        assertTrue(SiteDetector.isCheckoutPage("https://www.myntra.com/checkout/address"))
    }

    @Test
    fun `isCheckoutPage returns true for cart URL`() {
        assertTrue(SiteDetector.isCheckoutPage("https://www.jabong.com/cart"))
    }

    @Test
    fun `isCheckoutPage returns true for payment URL`() {
        assertTrue(SiteDetector.isCheckoutPage("https://www.myntra.com/payment"))
    }

    @Test
    fun `isCheckoutPage returns false for home URL`() {
        assertFalse(SiteDetector.isCheckoutPage("https://www.myntra.com/tops-tshirts"))
    }

    @Test
    fun `isCheckoutPage returns false for blank URL`() {
        assertFalse(SiteDetector.isCheckoutPage(""))
    }

    @Test
    fun `siteForPos returns correct site`() {
        assertEquals(SiteDetector.Site.JABONG, SiteDetector.siteForPos(1))
        assertEquals(SiteDetector.Site.MYNTRA, SiteDetector.siteForPos(2))
        assertEquals(SiteDetector.Site.UNKNOWN, SiteDetector.siteForPos(99))
    }

    @Test
    fun `JABONG pos is 1`() {
        assertEquals(1, SiteDetector.Site.JABONG.pos)
    }

    @Test
    fun `MYNTRA pos is 2`() {
        assertEquals(2, SiteDetector.Site.MYNTRA.pos)
    }
}
