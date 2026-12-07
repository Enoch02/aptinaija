package com.enoch02.aptinaija.core.designsystem

import androidx.compose.material3.Typography
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.googlefonts.Font
import androidx.compose.ui.text.googlefonts.GoogleFont
import androidx.compose.ui.unit.sp
import androidx.compose.ui.unit.isSpecified
import com.enoch02.aptinaija.R

val provider: GoogleFont.Provider = GoogleFont.Provider(
    providerAuthority = "com.google.android.gms.fonts",
    providerPackage = "com.google.android.gms",
    certificates = R.array.com_google_android_gms_fonts_certs
)

// IBM Plex Sans — single family for all type roles (design decision).
// All four weights must be registered explicitly: M3 baseline styles request
// Medium (500) for labels/titles, and Bold (700) for emphasized styles.
// With only 400 registered, Compose would silently render every style as Regular.
val plexSans = FontFamily(
    Font(
        googleFont = GoogleFont("IBM Plex Sans"),
        fontProvider = provider,
        weight = FontWeight.Normal,
    ),
    Font(
        googleFont = GoogleFont("IBM Plex Sans"),
        fontProvider = provider,
        weight = FontWeight.Medium,
    ),
    Font(
        googleFont = GoogleFont("IBM Plex Sans"),
        fontProvider = provider,
        weight = FontWeight.SemiBold,
    ),
    Font(
        googleFont = GoogleFont("IBM Plex Sans"),
        fontProvider = provider,
        weight = FontWeight.Bold,
    ),
)

// Default Material 3 typography values
val baseline = Typography()

val AppTypography = Typography(
    displayLarge = baseline.displayLarge.copy(fontFamily = plexSans),
    displayMedium = baseline.displayMedium.copy(fontFamily = plexSans),
    displaySmall = baseline.displaySmall.copy(fontFamily = plexSans),
    headlineLarge = baseline.headlineLarge.copy(fontFamily = plexSans),
    headlineMedium = baseline.headlineMedium.copy(fontFamily = plexSans),
    headlineSmall = baseline.headlineSmall.copy(fontFamily = plexSans),
    titleLarge = baseline.titleLarge.copy(fontFamily = plexSans),
    titleMedium = baseline.titleMedium.copy(fontFamily = plexSans),
    titleSmall = baseline.titleSmall.copy(fontFamily = plexSans),
    bodyLarge = baseline.bodyLarge.copy(fontFamily = plexSans),
    bodyMedium = baseline.bodyMedium.copy(fontFamily = plexSans),
    bodySmall = baseline.bodySmall.copy(fontFamily = plexSans),
    labelLarge = baseline.labelLarge.copy(fontFamily = plexSans),
    labelMedium = baseline.labelMedium.copy(fontFamily = plexSans),
    // NFR-08 deviation: M3 labelSmall is 11sp; our spec requires min 12sp.
    labelSmall = baseline.labelSmall.copy(fontFamily = plexSans, fontSize = 12.sp),
)

/**
 * Raises any text style below [minimumSp] after the [fontScale] multiplier is applied.
 * The multiplier comes from LocalDensity, so style sizes are pre-scaled by dividing.
 * Line height is scaled with the font size to keep the proportion intact.
 */
fun Typography.withMinimumRenderedSize(minimumSp: Float, fontScale: Float): Typography {
    if (fontScale <= 0f) return this
    val rawMin = (minimumSp / fontScale).sp

    fun clamp(style: TextStyle): TextStyle {
        val size = style.fontSize
        if (!size.isSpecified || !size.isSp || size.value >= rawMin.value) return style
        val factor = rawMin.value / size.value
        return style.copy(
            fontSize = rawMin,
            lineHeight = if (style.lineHeight.isSpecified) {
                style.lineHeight * factor
            } else {
                style.lineHeight
            }
        )
    }

    return Typography(
        displayLarge = clamp(displayLarge),
        displayMedium = clamp(displayMedium),
        displaySmall = clamp(displaySmall),
        headlineLarge = clamp(headlineLarge),
        headlineMedium = clamp(headlineMedium),
        headlineSmall = clamp(headlineSmall),
        titleLarge = clamp(titleLarge),
        titleMedium = clamp(titleMedium),
        titleSmall = clamp(titleSmall),
        bodyLarge = clamp(bodyLarge),
        bodyMedium = clamp(bodyMedium),
        bodySmall = clamp(bodySmall),
        labelLarge = clamp(labelLarge),
        labelMedium = clamp(labelMedium),
        labelSmall = clamp(labelSmall),
    )
}
