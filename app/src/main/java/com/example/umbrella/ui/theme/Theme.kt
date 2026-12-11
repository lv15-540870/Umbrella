package com.example.umbrella.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val HospitalColorScheme = lightColorScheme(
    primary = UmbrellaRed,
    secondary = DashboardBlack,
    tertiary = BioGreen,
    background = HospitalWhite,
    surface = CardWhite,
    onPrimary = Color.White,
    onSecondary = Color.White,
    onBackground = TextDark,
    onSurface = TextDark
)

@Composable
fun UmbrellaTheme(
    darkTheme: Boolean = false,
    dynamicColor: Boolean = false,
    content: @Composable () -> Unit
) {
    MaterialTheme(
        colorScheme = HospitalColorScheme,
        typography = Typography,
        content = content
    )
}