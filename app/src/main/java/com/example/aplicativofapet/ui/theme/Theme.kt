package com.example.aplicativofapet.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable

private val DarkColorScheme = darkColorScheme(
    primary = PetPrimarySecondary,
    secondary = PetSecondaryDark,
    tertiary = PetTertiaryDark,
    background = PetPrimaryDark,
    surface = PetPrimaryDark
)

private val LightColorScheme = lightColorScheme(
    primary = PetPrimary,
    secondary = PetSecondary,
    tertiary = PetTertiary,
    background = PetBackground,
    surface = PetSurface
)

@Composable
fun AplicativoFaPetTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    val colorScheme = if (darkTheme) DarkColorScheme else LightColorScheme

    MaterialTheme(
        colorScheme = colorScheme,
        typography = Typography,
        content = content
    )
}
