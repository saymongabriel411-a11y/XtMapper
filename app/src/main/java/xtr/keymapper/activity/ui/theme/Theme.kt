package xtr.keymapper.activity.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color


private val KyviColors = darkColorScheme(
    primary = Color(0xFFA78BFA),
    onPrimary = Color(0xFF0F0A24),
    primaryContainer = Color(0xFF4C1D95),
    onPrimaryContainer = Color.White,
    secondary = Color(0xFFF472B6),
    secondaryContainer = Color(0xFF3B2470),
    onSecondaryContainer = Color.White,
    tertiary = Color(0xFFFACC15),
    background = Color(0xFF0F0A24),
    onBackground = Color.White,
    surface = Color(0xFF140E30),
    onSurface = Color.White,
    surfaceVariant = Color(0xFF261B52),
    onSurfaceVariant = Color(0xFFD6CCF5),
    surfaceContainer = Color(0xFF1C1440),
    surfaceContainerHigh = Color(0xFF261B52),
    surfaceContainerHighest = Color(0xFF30225F),
    outline = Color(0x66FFFFFF)
)

@Composable
fun XtMapperTheme(
    darkTheme: Boolean = true,
    dynamicColor: Boolean = false,
    content: @Composable () -> Unit
) {
    MaterialTheme(
        colorScheme = KyviColors,
        typography = Typography,
        content = content
    )
}
