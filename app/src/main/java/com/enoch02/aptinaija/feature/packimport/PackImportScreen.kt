package com.enoch02.aptinaija.feature.packimport

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawingPadding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.enoch02.aptinaija.R
import com.enoch02.aptinaija.core.designsystem.AptiNaijaTheme
import com.enoch02.aptinaija.domain.model.PackImportState
import kotlin.math.roundToInt

@Composable
fun PackImportScreen(
    state: PackImportState,
    onRetry: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Surface(
        modifier = modifier.fillMaxSize(),
        color = MaterialTheme.colorScheme.background,
    ) {
        PackImportContent(state = state, onRetry = onRetry)
    }
}

@Composable
internal fun PackImportContent(
    state: PackImportState,
    onRetry: () -> Unit,
) {
    when (state) {
        is PackImportState.Failed -> ImportError(onRetry = onRetry)
        is PackImportState.Ready -> ImportProgress(progress = 1f)
        is PackImportState.Importing -> ImportProgress(progress = state.progress)
        PackImportState.Idle -> ImportProgress(progress = 0f)
    }
}

@Composable
private fun ImportProgress(progress: Float) {
    val clamped = progress.coerceIn(0f, 1f)
    val percent = (clamped * 100).roundToInt()
    Column(
        modifier =
            Modifier
                .fillMaxSize()
                .safeDrawingPadding()
                .padding(horizontal = 16.dp, vertical = 24.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp, Alignment.CenterVertically),
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        Text(
            text = stringResource(R.string.pack_import_title),
            style = MaterialTheme.typography.headlineSmall,
            color = MaterialTheme.colorScheme.onSurface,
        )
        CircularProgressIndicator(
            progress = { clamped },
            modifier =
                Modifier
                    .size(56.dp)
                    .testTag("test_pack_import_progress"),
        )
        Text(
            text = stringResource(R.string.pack_import_progress, percent),
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            modifier = Modifier.testTag("test_pack_import_progress_label"),
        )
    }
}

@Composable
private fun ImportError(onRetry: () -> Unit) {
    Column(
        modifier =
            Modifier
                .fillMaxSize()
                .safeDrawingPadding()
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 16.dp, vertical = 24.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp, Alignment.CenterVertically),
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        Text(
            text = stringResource(R.string.pack_import_error_title),
            style = MaterialTheme.typography.headlineSmall,
            color = MaterialTheme.colorScheme.onSurface,
        )
        Surface(
            modifier =
                Modifier
                    .fillMaxWidth()
                    .testTag("test_pack_import_error"),
            shape = MaterialTheme.shapes.medium,
            color = MaterialTheme.colorScheme.errorContainer,
        ) {
            Text(
                text = stringResource(R.string.pack_import_error_body),
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onErrorContainer,
                modifier = Modifier.padding(16.dp),
            )
        }
        Button(
            onClick = onRetry,
            modifier =
                Modifier
                    .heightIn(min = 48.dp)
                    .testTag("test_pack_import_retry"),
        ) {
            Text(stringResource(R.string.retry))
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun PackImportLoadingPreview() {
    AptiNaijaTheme(darkTheme = false) {
        PackImportScreen(state = PackImportState.Importing(0.5f), onRetry = {})
    }
}

@Preview(showBackground = true)
@Composable
private fun PackImportErrorPreview() {
    AptiNaijaTheme(darkTheme = false) {
        PackImportScreen(state = PackImportState.Failed("Preview failure"), onRetry = {})
    }
}
