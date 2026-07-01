package com.example.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val DarkColorScheme = darkColorScheme(
    primary = SophisticatedAccent,
    secondary = SophisticatedMidtone,
    tertiary = PurpleTertiary,
    background = SophisticatedDarkBg,
    surface = SophisticatedCardBg,
    onPrimary = SophisticatedDarkBg,
    onSecondary = SophisticatedDarkBg,
    onTertiary = Color.Black,
    onBackground = SophisticatedText,
    onSurface = SophisticatedText,
    surfaceContainer = SophisticatedCardBg
)

private val LightColorScheme = lightColorScheme(
    primary = SophisticatedAccent,
    secondary = SophisticatedMidtone,
    tertiary = PurpleTertiary,
    background = Color(0xFFFAF6FE), // Soft luxury lavender/pearl light background
    surface = Color(0xFFF3E9FC),    // Slightly deeper lavender surface container
    onPrimary = SophisticatedDarkBg,
    onSecondary = SophisticatedDarkBg,
    onTertiary = Color.Black,
    onBackground = SophisticatedDarkBg,
    onSurface = SophisticatedDarkBg,
    surfaceContainer = Color(0xFFE9DCF8)
)

@Composable
fun MyApplicationTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit,
) {
    // Elegant brand styling based on user or system preference
    val colorScheme = if (darkTheme) DarkColorScheme else LightColorScheme

    MaterialTheme(
        colorScheme = colorScheme,
        typography = Typography,
        content = content
    )
}
