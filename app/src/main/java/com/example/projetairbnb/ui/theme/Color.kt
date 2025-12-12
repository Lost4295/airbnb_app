package com.example.projetairbnb.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.graphics.Color

val Purple80 = Color(0xFFD0BCFF)
val PurpleGrey80 = Color(0xFFCCC2DC)
val Pink80 = Color(0xFFEFB8C8)

val Purple40 = Color(0xFF6650a4)
val PurpleGrey40 = Color(0xFF625b71)
val Pink40 = Color(0xFF7D5260)

// Airbnb-inspired color palette - Light Mode
val AirbnbRed = Color(0xFFFF5A5F)
val AirbnbDarkRed = Color(0xFFE04850)
val AirbnbGreen = Color(0xFF00A699)
val AirbnbGold = Color(0xFFFFB400)
val AirbnbDarkGray = Color(0xFF484848)
val AirbnbMediumGray = Color(0xFF767676)
val AirbnbLightGray = Color(0xFFF7F7F7)
val AirbnbWhite = Color(0xFFFFFFFF)
val AirbnbBlack = Color(0xFF222222)

// Airbnb-inspired color palette - Dark Mode
val AirbnbDarkBackground = Color(0xFF121212)
val AirbnbDarkSurface = Color(0xFF1E1E1E)
val AirbnbDarkCard = Color(0xFF2C2C2C)
val AirbnbDarkTextPrimary = Color(0xFFE0E0E0)
val AirbnbDarkTextSecondary = Color(0xFFB0B0B0)
val AirbnbDarkDivider = Color(0xFF3D3D3D)

/**
 * Data class holding all Airbnb theme colors
 */
data class AirbnbColors(
    val primary: Color,
    val primaryDark: Color,
    val accent: Color,
    val gold: Color,
    val background: Color,
    val surface: Color,
    val card: Color,
    val textPrimary: Color,
    val textSecondary: Color,
    val divider: Color,
    val iconDefault: Color,
    val success: Color,
    val error: Color
)

// Light theme colors
val LightAirbnbColors = AirbnbColors(
    primary = AirbnbRed,
    primaryDark = AirbnbDarkRed,
    accent = AirbnbGreen,
    gold = AirbnbGold,
    background = AirbnbWhite,
    surface = AirbnbWhite,
    card = AirbnbWhite,
    textPrimary = AirbnbDarkGray,
    textSecondary = AirbnbMediumGray,
    divider = AirbnbLightGray,
    iconDefault = AirbnbDarkGray,
    success = AirbnbGreen,
    error = AirbnbRed
)

// Dark theme colors
val DarkAirbnbColors = AirbnbColors(
    primary = AirbnbRed,
    primaryDark = AirbnbDarkRed,
    accent = AirbnbGreen,
    gold = AirbnbGold,
    background = AirbnbDarkBackground,
    surface = AirbnbDarkSurface,
    card = AirbnbDarkCard,
    textPrimary = AirbnbDarkTextPrimary,
    textSecondary = AirbnbDarkTextSecondary,
    divider = AirbnbDarkDivider,
    iconDefault = AirbnbDarkTextPrimary,
    success = AirbnbGreen,
    error = AirbnbRed
)

// CompositionLocal for accessing Airbnb colors throughout the app
val LocalAirbnbColors = staticCompositionLocalOf { LightAirbnbColors }

/**
 * Helper object to access current Airbnb theme colors
 */
object AirbnbTheme {
    val colors: AirbnbColors
        @Composable
        get() = LocalAirbnbColors.current
}