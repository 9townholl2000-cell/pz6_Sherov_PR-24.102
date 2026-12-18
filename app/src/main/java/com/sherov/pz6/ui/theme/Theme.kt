package com.sherov.pz6.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable

private val LightColors = lightColorScheme(
    primary = GreenLight,
    secondary = PlumLight,
    tertiary = OrangeLight,
    background = BackgroundLight,
    surface = BackgroundLight,
    surfaceVariant = SurfaceLight
)

private val DarkColors = darkColorScheme(
    primary = GreenDark,
    secondary = PlumDark,
    tertiary = OrangeDark,
    background = BackgroundDark,
    surface = BackgroundDark,
    surfaceVariant = SurfaceDark
)

@Composable
fun Pz6Theme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    MaterialTheme(
        colorScheme = if (darkTheme) DarkColors else LightColors,
        typography = Typography,
        content = content
    )
}
