package ozu.puzzle.core.designsystem

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val LightColors =
    lightColorScheme(
        primary = Color(0xFF1F5FA8),
        onPrimary = Color.White,
        background = Color(0xFFF7F4EC),
        onBackground = Color(0xFF1D1B16)
    )

private val DarkColors =
    darkColorScheme(
        primary = Color(0xFFA6C8FF),
        onPrimary = Color(0xFF00315F),
        background = Color(0xFF15171A),
        onBackground = Color(0xFFE6E2D9)
    )

@Composable
fun PuzzleTheme(darkTheme: Boolean = isSystemInDarkTheme(), content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = if (darkTheme) DarkColors else LightColors,
        content = content
    )
}
