package ozu.puzzle.core.designsystem

import androidx.compose.material3.ColorScheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.luminance
import org.junit.Assert.assertNotEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class PuzzleColorsTest {
    @Test
    fun `text is readable in both themes`() {
        listOf("light" to LightColors, "dark" to DarkColors).forEach { (theme, colors) ->
            textPairs(colors).forEach { (name, pair) ->
                assertContrast("$theme $name", pair.first, pair.second, minimum = 4.5)
            }
        }
    }

    @Test
    fun `outline is visible on the background`() {
        assertContrast("light outline", LightColors.outline, LightColors.background, minimum = 3.0)
        assertContrast("dark outline", DarkColors.outline, DarkColors.background, minimum = 3.0)
    }

    @Test
    fun `no surface or accent falls back to the Material default`() {
        val themes = listOf(LightColors to lightColorScheme(), DarkColors to darkColorScheme())
        themes.forEach { (colors, defaults) ->
            brandRoles(colors).zip(brandRoles(defaults)).forEach { (actual, default) ->
                assertNotEquals(default.first, default.second, actual.second)
            }
        }
    }

    private fun textPairs(colors: ColorScheme) = with(colors) {
        val onSurfaces =
            listOf(
                "surface" to surface,
                "surfaceContainerLowest" to surfaceContainerLowest,
                "surfaceContainerLow" to surfaceContainerLow,
                "surfaceContainer" to surfaceContainer,
                "surfaceContainerHigh" to surfaceContainerHigh,
                "surfaceContainerHighest" to surfaceContainerHighest,
                "surfaceVariant" to surfaceVariant
            ).flatMap { (name, color) ->
                listOf(
                    "onSurface on $name" to (onSurface to color),
                    "onSurfaceVariant on $name" to (onSurfaceVariant to color)
                )
            }
        onSurfaces +
            listOf(
                "onPrimary" to (onPrimary to primary),
                "onPrimaryContainer" to (onPrimaryContainer to primaryContainer),
                "onSecondary" to (onSecondary to secondary),
                "onSecondaryContainer" to (onSecondaryContainer to secondaryContainer),
                "onTertiary" to (onTertiary to tertiary),
                "onTertiaryContainer" to (onTertiaryContainer to tertiaryContainer),
                "onError" to (onError to error),
                "onErrorContainer" to (onErrorContainer to errorContainer),
                "inverseOnSurface" to (inverseOnSurface to inverseSurface),
                "onBackground" to (onBackground to background),
                "onSurfaceVariant on background" to (onSurfaceVariant to background),
                "primary on background" to (primary to background),
                "tertiary on background" to (tertiary to background)
            )
    }

    private fun brandRoles(colors: ColorScheme) = with(colors) {
        listOf(
            "primary" to primary,
            "primaryContainer" to primaryContainer,
            "inversePrimary" to inversePrimary,
            "secondary" to secondary,
            "secondaryContainer" to secondaryContainer,
            "tertiary" to tertiary,
            "tertiaryContainer" to tertiaryContainer,
            "background" to background,
            "surface" to surface,
            "surfaceVariant" to surfaceVariant,
            "surfaceTint" to surfaceTint,
            "surfaceBright" to surfaceBright,
            "surfaceDim" to surfaceDim,
            "surfaceContainerLow" to surfaceContainerLow,
            "surfaceContainer" to surfaceContainer,
            "surfaceContainerHigh" to surfaceContainerHigh,
            "surfaceContainerHighest" to surfaceContainerHighest,
            "outline" to outline,
            "outlineVariant" to outlineVariant
        )
    }

    private fun assertContrast(name: String, first: Color, second: Color, minimum: Double) {
        val lighter = maxOf(first.luminance(), second.luminance())
        val darker = minOf(first.luminance(), second.luminance())
        val contrast = (lighter + 0.05) / (darker + 0.05)
        assertTrue("$name contrast is %.2f, needs $minimum".format(contrast), contrast >= minimum)
    }
}
