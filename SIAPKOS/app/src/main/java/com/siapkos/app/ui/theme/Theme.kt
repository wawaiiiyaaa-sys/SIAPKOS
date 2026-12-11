package com.siapkos.app.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val SiapkosColorScheme = lightColorScheme(
    primary = DustyRose,
    onPrimary = Color.White,
    primaryContainer = Color(0xFFF3DDE2),
    onPrimaryContainer = DarkCharcoal,
    secondary = Mauve,
    onSecondary = Color.White,
    secondaryContainer = Color(0xFFEEDFE5),
    onSecondaryContainer = DarkCharcoal,
    tertiary = DeepSlate,
    background = Ivory,
    surface = CardWhite,
    surfaceVariant = Color(0xFFF1E8E8),
    onBackground = TextPrimary,
    onSurface = TextPrimary,
    onSurfaceVariant = TextSecondary,
    outline = DividerGray
)

@Composable
fun SiapkosTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = SiapkosColorScheme,
        content = content
    )
}
