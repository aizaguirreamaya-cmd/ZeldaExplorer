
package com.example.navegacion.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable

private val HyruleColors = darkColorScheme(

    primary = Gold,
    onPrimary = Night,

    primaryContainer = Forest,
    onPrimaryContainer = Sand,

    secondary = ForestLight,
    onSecondary = Night,

    secondaryContainer = CardGreen,
    onSecondaryContainer = Sand,

    tertiary = Gold,
    onTertiary = Night,

    background = Night,
    onBackground = Sand,

    surface = Night,
    onSurface = Sand,

    surfaceVariant = CardGreen,
    onSurfaceVariant = MutedText,

    outline = BorderGold,
    outlineVariant = Forest
)

@Composable
fun NavegacionTheme(
    darkTheme: Boolean = true,
    content: @Composable () -> Unit
) {

    MaterialTheme(
        colorScheme = HyruleColors,
        typography = Typography,
        content = content
    )
}
