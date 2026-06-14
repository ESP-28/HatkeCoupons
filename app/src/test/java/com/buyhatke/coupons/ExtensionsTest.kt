package com.buyhatke.coupons

import com.buyhatke.coupons.util.toRupeeString
import com.buyhatke.coupons.util.parseDiscount
import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Test

class ExtensionsTest {

    @Test
    fun `toRupeeString formats zero correctly`() {
        assertEquals("₹0", 0L.toRupeeString())
    }

    @Test
    fun `toRupeeString formats positive integer`() {
        assertEquals("₹1,200", 1200L.toRupeeString())
    }

    @Test
    fun `toRupeeString formats small amount`() {
        assertEquals("₹50", 50L.toRupeeString())
    }

    @Test
    fun `parseDiscount extracts numeric value from rupee string`() {
        assertEquals(200.0, "₹200".parseDiscount(), 0.001)
    }

    @Test
    fun `parseDiscount extracts numeric value from percentage string`() {
        assertEquals(20.0, "20%".parseDiscount(), 0.001)
    }

    @Test
    fun `parseDiscount returns 0 for non-numeric string`() {
        assertEquals(0.0, "N/A".parseDiscount(), 0.001)
    }

    @Test
    fun `parseDiscount handles decimal values`() {
        assertEquals(199.99, "₹199.99".parseDiscount(), 0.001)
    }

    @Test
    fun `parseDiscount handles blank string`() {
        assertEquals(0.0, "".parseDiscount(), 0.001)
    }
}
