package com.enoch02.aptinaija.feature.packimport

import androidx.compose.ui.semantics.ProgressBarRangeInfo
import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.assertRangeInfoEquals
import androidx.compose.ui.test.junit4.v2.createComposeRule
import androidx.compose.ui.test.onNodeWithTag
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import androidx.test.ext.junit.runners.AndroidJUnit4
import com.enoch02.aptinaija.core.designsystem.AptiNaijaTheme
import com.enoch02.aptinaija.domain.model.PackImportState
import org.junit.Assert.assertTrue
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
class PackImportContentTest {
    @get:Rule
    val composeRule = createComposeRule()

    @Test
    fun importing_showsDeterminateProgressAndLabel() {
        setContent(PackImportState.Importing(0.4f))

        composeRule.onNodeWithText("Loading question bank").assertIsDisplayed()
        composeRule
            .onNodeWithTag("test_pack_import_progress")
            .assertRangeInfoEquals(ProgressBarRangeInfo(0.4f, 0f..1f))
        composeRule.onNodeWithText("Loading questions… 40%").assertIsDisplayed()
        composeRule.onNodeWithTag("test_pack_import_retry").assertDoesNotExist()
    }

    @Test
    fun idle_showsZeroProgress() {
        setContent(PackImportState.Idle)

        composeRule
            .onNodeWithTag("test_pack_import_progress")
            .assertRangeInfoEquals(ProgressBarRangeInfo(0f, 0f..1f))
        composeRule.onNodeWithText("Loading questions… 0%").assertIsDisplayed()
    }

    @Test
    fun failed_showsErrorAndRetryInvokesCallback() {
        var retried = false
        setContent(PackImportState.Failed("Unexpected token"), onRetry = { retried = true })

        composeRule.onNodeWithText("Couldn’t load the question bank").assertIsDisplayed()
        composeRule.onNodeWithTag("test_pack_import_error").assertIsDisplayed()
        composeRule
            .onNodeWithText(
                "The bundled question pack couldn’t be read. Try again. If this keeps happening, reinstall the app.",
            ).assertIsDisplayed()
        composeRule.onNodeWithTag("test_pack_import_retry").performClick()

        composeRule.runOnIdle {
            assertTrue(retried)
        }
    }

    private fun setContent(
        state: PackImportState,
        onRetry: () -> Unit = {},
    ) {
        composeRule.setContent {
            AptiNaijaTheme(darkTheme = false) {
                PackImportContent(state = state, onRetry = onRetry)
            }
        }
    }
}
