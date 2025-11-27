package com.example.projetairbnb.ui.theme

import android.os.Build
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.dynamicDarkColorScheme
import androidx.compose.material3.dynamicLightColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.ui.platform.LocalContext

private val DarkColorScheme = darkColorScheme(
    primary = AirbnbRed,
    secondary = AirbnbDarkRed,
    tertiary = AirbnbGreen,
    background = AirbnbDarkBackground,
    surface = AirbnbDarkSurface,
    onPrimary = AirbnbWhite,
    onSecondary = AirbnbWhite,
    onTertiary = AirbnbWhite,
    onBackground = AirbnbDarkTextPrimary,
    onSurface = AirbnbDarkTextPrimary
)

private val LightColorScheme = lightColorScheme(
    primary = AirbnbRed,
    secondary = AirbnbDarkRed,
    tertiary = AirbnbGreen,
    background = AirbnbWhite,
    surface = AirbnbWhite,
    onPrimary = AirbnbWhite,
    onSecondary = AirbnbWhite,
    onTertiary = AirbnbWhite,
    onBackground = AirbnbDarkGray,
    onSurface = AirbnbDarkGray
)

@Composable
fun ProjetAirBnbTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    // Dynamic color is available on Android 12+
    dynamicColor: Boolean = false, // Disabled to use our Airbnb colors
    content: @Composable () -> Unit
) {
    val colorScheme = when {
        dynamicColor && Build.VERSION.SDK_INT >= Build.VERSION_CODES.S -> {
            val context = LocalContext.current
            if (darkTheme) dynamicDarkColorScheme(context) else dynamicLightColorScheme(context)
        }

        darkTheme -> DarkColorScheme
        else -> LightColorScheme
    }

    // Provide the appropriate Airbnb colors based on theme
    val airbnbColors = if (darkTheme) DarkAirbnbColors else LightAirbnbColors

    CompositionLocalProvider(LocalAirbnbColors provides airbnbColors) {
        MaterialTheme(
            colorScheme = colorScheme,
            typography = Typography,
            content = content
        )
    }
}