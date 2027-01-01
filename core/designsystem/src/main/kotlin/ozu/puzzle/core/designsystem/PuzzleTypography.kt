package ozu.puzzle.core.designsystem

import androidx.compose.material3.Typography
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight

private val Default = Typography()

// Material 3 text sizes already match docs/THEME.md, so only the weights change.
internal val PuzzleTypography =
    Typography(
        headlineSmall = Default.headlineSmall.copy(fontWeight = FontWeight.SemiBold),
        titleMedium = Default.titleMedium.copy(fontWeight = FontWeight.SemiBold),
        labelLarge = Default.labelLarge.copy(fontWeight = FontWeight.SemiBold)
    )

/** Digits of equal width, so the timer does not jump when the numbers change. */
fun TextStyle.withTabularNumbers(): TextStyle = copy(fontFeatureSettings = "tnum")
