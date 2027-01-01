package ozu.puzzle.core.designsystem

import androidx.compose.material3.Typography
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight

private val Default = Typography()

// Cỡ chữ của Material 3 đã khớp docs/THEME.md, chỉ cần đổi độ đậm.
internal val PuzzleTypography =
    Typography(
        headlineSmall = Default.headlineSmall.copy(fontWeight = FontWeight.SemiBold),
        titleMedium = Default.titleMedium.copy(fontWeight = FontWeight.SemiBold),
        labelLarge = Default.labelLarge.copy(fontWeight = FontWeight.SemiBold)
    )

/** Chữ số đều nhau, để đồng hồ không bị nhảy khi số thay đổi. */
fun TextStyle.withTabularNumbers(): TextStyle = copy(fontFeatureSettings = "tnum")
