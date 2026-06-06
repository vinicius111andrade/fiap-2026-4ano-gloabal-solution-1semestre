package br.com.fiap.spaceconnect.core.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.ColorScheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val SpaceColorScheme: ColorScheme = darkColorScheme(
    primary = Color(0xFF35D6FF),
    onPrimary = Color(0xFF001D29),
    secondary = Color(0xFFFFB84D),
    tertiary = Color(0xFF2DE3A6),
    background = Color(0xFF07111F),
    onBackground = Color(0xFFE9F6FF),
    surface = Color(0xFF101D2E),
    onSurface = Color(0xFFE9F6FF),
    surfaceVariant = Color(0xFF17283D),
    onSurfaceVariant = Color(0xFFB8C7D9),
    outline = Color(0xFF38516D)
)

@Composable
fun SpaceConnectTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = SpaceColorScheme,
        typography = MaterialTheme.typography,
        content = content
    )
}
