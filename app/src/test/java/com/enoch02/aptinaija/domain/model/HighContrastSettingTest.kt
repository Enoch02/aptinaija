package com.enoch02.aptinaija.domain.model

import org.junit.Assert.assertFalse
import org.junit.Test

class HighContrastSettingTest {

    @Test
    fun highContrastDefaultsOff() {
        assertFalse(AppSettings().highContrast)
    }
}
