package com.example.navegacion.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val LightColors = lightColorScheme(
    primary = Forest,
    onPrimary = Color.White,
    primaryContainer = ForestLight,
    onPrimaryContainer = Night,
    secondary = Forest,
    tertiary = Gold,
    background = Sand,
    surface = Sand
)
private val DarkColors = darkColorScheme(
    primary = ForestLight,
    primaryContainer = Forest,
    tertiary = Color(0xFFFFD67B)
)

@Composable
fun NavegacionTheme(darkTheme: Boolean = isSystemInDarkTheme(), content: @Composable () -> Unit) {
    MaterialTheme(colorScheme = if (darkTheme) DarkColors else LightColors,
        typography = Typography, content = content)
}
