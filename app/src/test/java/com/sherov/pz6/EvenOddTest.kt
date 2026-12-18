package com.sherov.pz6

import com.sherov.pz6.logic.EvenOdd
import org.junit.Assert.assertEquals
import org.junit.Test

class EvenOddTest {
    @Test
    fun lowercase() {
        assertEquals("чётное", EvenOdd(false).check(4))
        assertEquals("нечётное", EvenOdd(false).check(7))
    }

    @Test
    fun uppercase() {
        assertEquals("ЧЁТНОЕ", EvenOdd(true).check(0))
    }
}
