package com.example.houseims.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val LightColors = lightColorScheme(
    primary = Pine, onPrimary = Color.White,
    primaryContainer = DeepPine, onPrimaryContainer = Paper,
    background = Paper, onBackground = Ink,
    surface = Paper, onSurface = Ink,
    surfaceContainerHigh = Color(0xFFF0EEE5),
    surfaceVariant = Color(0xFFE6EDE1), onSurfaceVariant = Color(0xFF495950),
    outlineVariant = Color(0xFFD3D9CF)
)

private val DarkColors = darkColorScheme(
    primary = Sage, onPrimary = DeepPine,
    primaryContainer = DeepPine, onPrimaryContainer = Paper,
    background = Color(0xFF131C18), onBackground = Paper,
    surface = Color(0xFF131C18), onSurface = Paper,
    surfaceContainerHigh = Color(0xFF29352E),
    surfaceVariant = Color(0xFF2D4036), onSurfaceVariant = Color(0xFFC4CEC3),
    outlineVariant = Color(0xFF435249)
)

@Composable
fun HouseIMSTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    MaterialTheme(
        colorScheme = if (darkTheme) DarkColors else LightColors,
        typography = Typography,
        content = content
    )
}
