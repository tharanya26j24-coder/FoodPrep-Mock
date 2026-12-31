package com.foodprep.app.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

val ForestGreen = Color(0xFF1B4332)
val FreshGreen = Color(0xFF2D6A4F)
val MintFresh = Color(0xFF52B788)
val SoftSage = Color(0xFFE8F5E9)
val WarmCream = Color(0xFFFAF7F0)
val WarmCreamCard = Color(0xFFF3EDE2)
val PureWhite = Color(0xFFFFFFFF)
val AmberWarm = Color(0xFFD97706)
val AmberSoft = Color(0xFFFEF3C7)
val CharcoalText = Color(0xFF1C241E)
val MutedText = Color(0xFF5C6B61)

private val LightColors = lightColorScheme(
    primary = ForestGreen,
    onPrimary = PureWhite,
    primaryContainer = SoftSage,
    onPrimaryContainer = ForestGreen,
    secondary = FreshGreen,
    onSecondary = PureWhite,
    secondaryContainer = WarmCreamCard,
    onSecondaryContainer = CharcoalText,
    tertiary = MintFresh,
    background = WarmCream,
    onBackground = CharcoalText,
    surface = PureWhite,
    onSurface = CharcoalText,
    surfaceVariant = WarmCreamCard,
    onSurfaceVariant = MutedText,
    error = Color(0xFFBA1A1A)
)

private val DarkColors = darkColorScheme(
    primary = MintFresh,
    onPrimary = ForestGreen,
    primaryContainer = FreshGreen,
    onPrimaryContainer = SoftSage,
    secondary = Color(0xFF95D5B2),
    onSecondary = ForestGreen,
    background = Color(0xFF101712),
    onBackground = WarmCream,
    surface = Color(0xFF18221B),
    onSurface = WarmCream,
    surfaceVariant = Color(0xFF223026),
    onSurfaceVariant = Color(0xFFB7C9BD),
    error = Color(0xFFFFB4AB)
)

@Composable
fun FoodPrepTheme(
    darkTheme: Boolean = false,
    content: @Composable () -> Unit
) {
    val colorScheme = if (darkTheme) DarkColors else LightColors
    MaterialTheme(
        colorScheme = colorScheme,
        typography = FoodPrepTypography,
        content = content
    )
}
