package com.enoch02.aptinaija.navigation

import androidx.compose.ui.semantics.SemanticsActions
import androidx.compose.ui.test.junit4.v2.createComposeRule
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performSemanticsAction
import androidx.compose.ui.text.TextLayoutResult
import androidx.test.ext.junit.runners.AndroidJUnit4
import com.enoch02.aptinaija.core.designsystem.AptiNaijaTheme
import org.junit.Assert.assertEquals
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
class AppNavigationBarTest {
    @get:Rule
    val composeRule = createComposeRule()

    @Test
    fun labelsStayOnOneLineAtLargeFontScale() {
        assertLabelsStayOnOneLine(fontScale = 1.3f)
    }

    @Test
    fun labelsStayOnOneLineAtDoubleFontScale() {
        assertLabelsStayOnOneLine(fontScale = 2.0f)
    }

    private fun assertLabelsStayOnOneLine(fontScale: Float) {
        composeRule.setContent {
            AptiNaijaTheme(fontScale = fontScale) {
                AppNavigationBar(currentDestination = null, onNavigate = {})
            }
        }

        listOf("Home", "Companies", "History", "Wrong", "Settings").forEach { label ->
            val layouts = mutableListOf<TextLayoutResult>()
            composeRule
                .onNodeWithText(label, useUnmergedTree = true)
                .performSemanticsAction(SemanticsActions.GetTextLayoutResult) { it(layouts) }

            assertEquals("$label must stay on one line", 1, layouts.single().lineCount)
        }
    }
}
