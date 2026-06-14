package com.example.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable

private val DawColorScheme = darkColorScheme(
    primary = AccentOrange,
    onPrimary = TextPrimary,
    secondary = AccentCyan,
    onSecondary = TextPrimary,
    tertiary = AccentGreen,
    background = BackgroundDeep,
    onBackground = TextPrimary,
    surface = SurfacePrimary,
    onSurface = TextPrimary,
    surfaceVariant = SurfaceElevated,
    onSurfaceVariant = TextSecondary,
    outline = BorderSubtle,
    error = AccentRed,
    onError = TextPrimary
)

@Composable
fun MyApplicationTheme(
    // DAW is forced dark mode as per requirements
    darkTheme: Boolean = true,
    dynamicColor: Boolean = false,
    content: @Composable () -> Unit
) {
    MaterialTheme(
        colorScheme = DawColorScheme,
        typography = Typography,
        content = content
    )
}

