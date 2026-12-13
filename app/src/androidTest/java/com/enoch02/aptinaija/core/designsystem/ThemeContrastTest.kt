package com.enoch02.aptinaija.core.designsystem

import androidx.compose.material3.MaterialTheme
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.test.junit4.v2.createComposeRule
import androidx.test.ext.junit.runners.AndroidJUnit4
import org.junit.Assert.assertEquals
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
class ThemeContrastTest {
    @get:Rule
    val composeRule = createComposeRule()

    @Test
    fun highContrastDark_usesHighContrastPalette() {
        assertEquals(onSurfaceDarkHighContrast, onSurface(darkTheme = true, highContrast = true))
    }

    @Test
    fun highContrastLight_usesHighContrastPalette() {
        assertEquals(onSurfaceLightHighContrast, onSurface(darkTheme = false, highContrast = true))
    }

    @Test
    fun highContrastOff_keepsStandardDarkPalette() {
        assertEquals(onSurfaceDark, onSurface(darkTheme = true, highContrast = false))
    }

    @Test
    fun highContrastOff_keepsStandardLightPalette() {
        assertEquals(onSurfaceLight, onSurface(darkTheme = false, highContrast = false))
    }

    private fun onSurface(
        darkTheme: Boolean,
        highContrast: Boolean,
    ): Color {
        var captured: Color? = null
        composeRule.setContent {
            AptiNaijaTheme(darkTheme = darkTheme, highContrast = highContrast) {
                captured = MaterialTheme.colorScheme.onSurface
            }
        }
        composeRule.waitForIdle()
        return checkNotNull(captured)
    }
}
