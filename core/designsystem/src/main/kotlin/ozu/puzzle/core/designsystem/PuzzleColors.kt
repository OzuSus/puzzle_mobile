package ozu.puzzle.core.designsystem

import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.ui.graphics.Color

// Bảng màu và cách dùng: docs/THEME.md. Khai báo đủ mọi vai trò để không lẫn màu tím mặc định của Material 3.

internal val LightColors =
    lightColorScheme(
        primary = Color(0xFF1F5FA8),
        onPrimary = Color(0xFFFFFFFF),
        primaryContainer = Color(0xFFD5E3FF),
        onPrimaryContainer = Color(0xFF001C3A),
        inversePrimary = Color(0xFFA6C8FF),
        secondary = Color(0xFF54606F),
        onSecondary = Color(0xFFFFFFFF),
        secondaryContainer = Color(0xFFD8E3F8),
        onSecondaryContainer = Color(0xFF101C2B),
        tertiary = Color(0xFF8A5100),
        onTertiary = Color(0xFFFFFFFF),
        tertiaryContainer = Color(0xFFFFDCBE),
        onTertiaryContainer = Color(0xFF2C1600),
        background = Color(0xFFF7F4EC),
        onBackground = Color(0xFF1D1B16),
        surface = Color(0xFFFFFBF3),
        onSurface = Color(0xFF1D1B16),
        surfaceVariant = Color(0xFFE8E3D8),
        onSurfaceVariant = Color(0xFF4A473F),
        surfaceTint = Color(0xFF1F5FA8),
        inverseSurface = Color(0xFF32302A),
        inverseOnSurface = Color(0xFFF5F0E7),
        error = Color(0xFFBA1A1A),
        onError = Color(0xFFFFFFFF),
        errorContainer = Color(0xFFFFDAD6),
        onErrorContainer = Color(0xFF410002),
        outline = Color(0xFF7B776E),
        outlineVariant = Color(0xFFCCC6BA),
        scrim = Color(0xFF000000),
        surfaceBright = Color(0xFFFFFBF3),
        surfaceDim = Color(0xFFDEDACF),
        surfaceContainerLowest = Color(0xFFFFFFFF),
        surfaceContainerLow = Color(0xFFFAF6ED),
        surfaceContainer = Color(0xFFF4F0E6),
        surfaceContainerHigh = Color(0xFFEEEAE0),
        surfaceContainerHighest = Color(0xFFE8E3D8)
    )

internal val DarkColors =
    darkColorScheme(
        primary = Color(0xFFA6C8FF),
        onPrimary = Color(0xFF00315F),
        primaryContainer = Color(0xFF00477F),
        onPrimaryContainer = Color(0xFFD5E3FF),
        inversePrimary = Color(0xFF1F5FA8),
        secondary = Color(0xFFBCC7DB),
        onSecondary = Color(0xFF263141),
        secondaryContainer = Color(0xFF3C4858),
        onSecondaryContainer = Color(0xFFD8E3F8),
        tertiary = Color(0xFFFFB870),
        onTertiary = Color(0xFF4A2800),
        tertiaryContainer = Color(0xFF693C00),
        onTertiaryContainer = Color(0xFFFFDCBE),
        background = Color(0xFF15171A),
        onBackground = Color(0xFFE6E2D9),
        surface = Color(0xFF1D2024),
        onSurface = Color(0xFFE6E2D9),
        surfaceVariant = Color(0xFF45464A),
        onSurfaceVariant = Color(0xFFCCC6BA),
        surfaceTint = Color(0xFFA6C8FF),
        inverseSurface = Color(0xFFE6E2D9),
        inverseOnSurface = Color(0xFF32302A),
        error = Color(0xFFFFB4AB),
        onError = Color(0xFF690005),
        errorContainer = Color(0xFF93000A),
        onErrorContainer = Color(0xFFFFDAD6),
        outline = Color(0xFF8F918F),
        outlineVariant = Color(0xFF45464A),
        scrim = Color(0xFF000000),
        surfaceBright = Color(0xFF3B3E43),
        surfaceDim = Color(0xFF15171A),
        surfaceContainerLowest = Color(0xFF101215),
        surfaceContainerLow = Color(0xFF1D2024),
        surfaceContainer = Color(0xFF212429),
        surfaceContainerHigh = Color(0xFF2B2F34),
        surfaceContainerHighest = Color(0xFF363A3F)
    )
