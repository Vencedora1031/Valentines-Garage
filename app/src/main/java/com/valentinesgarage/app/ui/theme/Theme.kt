package com.valentinesgarage.app.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val BurntOrange = Color(0xFFCC5500)
private val DarkBurnt = Color(0xFF8A3A00)
private val White = Color(0xFFFFFFFF)
private val Black = Color(0xFF121212)

private val LightPalette = lightColorScheme(
    primary = BurntOrange,
    onPrimary = White,
    secondary = DarkBurnt,
    onSecondary = White,
    background = White,
    onBackground = Black,
    surface = White,
    onSurface = Black
)

private val DarkPalette = darkColorScheme(
    primary = BurntOrange,
    onPrimary = White,
    secondary = DarkBurnt,
    onSecondary = White,
    background = Black,
    onBackground = White,
    surface = Color(0xFF1D1D1D),
    onSurface = White
)

@Composable
fun ValentinesGarageTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = if (isSystemInDarkTheme()) DarkPalette else LightPalette,
        typography = Typography,
        content = content
    )
}
