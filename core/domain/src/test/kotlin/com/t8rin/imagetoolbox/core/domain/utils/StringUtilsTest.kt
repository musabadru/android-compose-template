
package com.t8rin.imagetoolbox.core.domain.utils

import org.junit.Assert.assertEquals
import org.junit.Test

class StringUtilsTest {

    @Test
    fun testSlice() {
        val s = "0123456789"
        assertEquals("0123456789", s.slice(null, null))
        assertEquals("01234", s.slice(0, 5))
        assertEquals("1234", s.slice(1, 5))
        assertEquals("56789", s.slice(5, null))
        assertEquals("01234", s.slice(null, 5))
        assertEquals("789", s.slice(-3, null))
        assertEquals("78", s.slice(-3, -1))
        assertEquals("012", s.slice(null, -7))
        assertEquals("", s.slice(5, 2))
        assertEquals("", s.slice(10, 15))
        assertEquals("9", s.slice(-1, null))
        assertEquals("", s.slice(-1, -1))
    }
}
