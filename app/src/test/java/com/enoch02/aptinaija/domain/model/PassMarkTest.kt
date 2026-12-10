package com.enoch02.aptinaija.domain.model

import org.junit.Assert.assertEquals
import org.junit.Test

class PassMarkTest {

    @Test
    fun valuesRunFromFiftyToNinetyInFivePercentSteps() {
        assertEquals((50..90 step 5).toList(), PassMark.VALUES)
        assertEquals(PassMark.MIN, PassMark.VALUES.first())
        assertEquals(PassMark.MAX, PassMark.VALUES.last())
        assertEquals(50, PassMark.DEFAULT)
    }

    @Test
    fun normalize_snapsToNearestStop() {
        assertEquals(50, PassMark.normalize(51))
        assertEquals(50, PassMark.normalize(52))
        assertEquals(55, PassMark.normalize(53))
        assertEquals(70, PassMark.normalize(68))
        assertEquals(85, PassMark.normalize(87))
        assertEquals(90, PassMark.normalize(89))
    }

    @Test
    fun normalize_clampsBelowFiftyPercent() {
        assertEquals(PassMark.MIN, PassMark.normalize(0))
        assertEquals(PassMark.MIN, PassMark.normalize(10))
        assertEquals(PassMark.MIN, PassMark.normalize(49))
        assertEquals(PassMark.MAX, PassMark.normalize(100))
    }
}
