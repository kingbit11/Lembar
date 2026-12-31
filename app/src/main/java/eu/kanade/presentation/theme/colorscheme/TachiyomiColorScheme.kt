package eu.kanade.presentation.theme.colorscheme

import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.ui.graphics.Color

/**
 * Colors for Default theme: indigo surfaces with an amber accent
 */
internal object TachiyomiColorScheme : BaseColorScheme() {

    override val darkScheme = darkColorScheme(
        primary = Color(0xFFFFB629),
        onPrimary = Color(0xFF14122A),
        primaryContainer = Color(0xFF3D3480),
        onPrimaryContainer = Color(0xFFF1EFFF),
        inversePrimary = Color(0xFF7A5200),
        secondary = Color(0xFFFFB629),
        onSecondary = Color(0xFF14122A),
        secondaryContainer = Color(0xFF3D3480),
        onSecondaryContainer = Color(0xFFF1EFFF),
        tertiary = Color(0xFF7ADC77),
        onTertiary = Color(0xFF003909),
        tertiaryContainer = Color(0xFF005312),
        onTertiaryContainer = Color(0xFF95F990),
        background = Color(0xFF14122A),
        onBackground = Color(0xFFF1EFFF),
        surface = Color(0xFF14122A),
        onSurface = Color(0xFFF1EFFF),
        surfaceVariant = Color(0xFF2E2A58),
        onSurfaceVariant = Color(0xFFA5A1CB),
        surfaceTint = Color(0xFFFFB629),
        inverseSurface = Color(0xFFF1EFFF),
        inverseOnSurface = Color(0xFF1C1940),
        error = Color(0xFFFFB4AB),
        onError = Color(0xFF690005),
        errorContainer = Color(0xFF93000A),
        onErrorContainer = Color(0xFFFFDAD6),
        outline = Color(0xFF8884B0),
        outlineVariant = Color(0xFF39356A),
        surfaceContainerLowest = Color(0xFF100E22),
        surfaceContainerLow = Color(0xFF1A1833),
        surfaceContainer = Color(0xFF1C1A36),
        surfaceContainerHigh = Color(0xFF25224A),
        surfaceContainerHighest = Color(0xFF2E2A58),
    )

    override val lightScheme = lightColorScheme(
        primary = Color(0xFF8A5A00),
        onPrimary = Color(0xFFFFFFFF),
        primaryContainer = Color(0xFFFFE2A8),
        onPrimaryContainer = Color(0xFF2B1C00),
        inversePrimary = Color(0xFFFFB629),
        secondary = Color(0xFF8A5A00),
        onSecondary = Color(0xFFFFFFFF),
        secondaryContainer = Color(0xFFFFE2A8),
        onSecondaryContainer = Color(0xFF2B1C00),
        tertiary = Color(0xFF006E1B),
        onTertiary = Color(0xFFFFFFFF),
        tertiaryContainer = Color(0xFF95F990),
        onTertiaryContainer = Color(0xFF002203),
        background = Color(0xFFF3F2FB),
        onBackground = Color(0xFF1C1940),
        surface = Color(0xFFF3F2FB),
        onSurface = Color(0xFF1C1940),
        surfaceVariant = Color(0xFFE3E0F5),
        onSurfaceVariant = Color(0xFF5A5780),
        surfaceTint = Color(0xFF4B3FB5),
        inverseSurface = Color(0xFF312E55),
        inverseOnSurface = Color(0xFFF3F2FB),
        error = Color(0xFFBA1A1A),
        onError = Color(0xFFFFFFFF),
        errorContainer = Color(0xFFFFDAD6),
        onErrorContainer = Color(0xFF410002),
        outline = Color(0xFF7D7AA0),
        outlineVariant = Color(0xFFDAD8EC),
        surfaceContainerLowest = Color(0xFFFFFFFF),
        surfaceContainerLow = Color(0xFFFAF9FF),
        surfaceContainer = Color(0xFFE9E7F6),
        surfaceContainerHigh = Color(0xFFFFFFFF),
        surfaceContainerHighest = Color(0xFFE3E0F5),
    )
}
