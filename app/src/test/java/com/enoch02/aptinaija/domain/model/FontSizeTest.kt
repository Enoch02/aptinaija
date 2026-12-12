package com.enoch02.aptinaija.domain.model

import kotlin.math.abs
import org.junit.Assert.assertEquals
import org.junit.Test

class FontSizeTest {

    @Test
    fun defaultIsTheMiddleStop() {
        assertEquals(FontSize.DEFAULT, FontSize.SCALES[FontSize.SCALES.size / 2])
        assertEquals(1.00f, FontSize.DEFAULT, 0.001f)
    }

    @Test
    fun normalizeSnapsToNearestStop() {
        assertEquals(0.85f, FontSize.normalize(0.80f), 0.001f)
        assertEquals(0.95f, FontSize.normalize(0.91f), 0.001f)
        assertEquals(1.15f, FontSize.normalize(1.10f), 0.001f)
        assertEquals(1.30f, FontSize.normalize(2.00f), 0.001f)
    }

    @Test
    fun everyAfterStopIsCloserThanThePreviousOne() {
        FontSize.SCALES.zipWithNext { lower, upper ->
            val midpoint = (lower + upper) / 2f
            assertEquals(lower, FontSize.normalize(midpoint - 0.001f), 0.001f)
            assertEquals(upper, FontSize.normalize(midpoint + 0.001f), 0.001f)
            assert(abs(upper - lower) > 0f)
        }
    }
}
