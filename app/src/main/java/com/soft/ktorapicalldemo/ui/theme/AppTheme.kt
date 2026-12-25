package com.soft.ktorapicalldemo.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.Immutable
import androidx.compose.runtime.ReadOnlyComposable
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.lerp
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp

@Immutable
data class AppColors(
    val background: Color,
    val surface: Color,
    val primary: Color,
    val onPrimary: Color,
    val textPrimary: Color,
    val textSecondary: Color
)

@Immutable
data class AppTypography(
    val screenTitle: TextStyle = TextStyle(fontSize = 22.sp, lineHeight = 28.sp, fontWeight = FontWeight.Bold),
    val itemTitle: TextStyle = TextStyle(fontSize = 16.sp, lineHeight = 24.sp, fontWeight = FontWeight.SemiBold),
    val body: TextStyle = TextStyle(fontSize = 14.sp, lineHeight = 20.sp),
    val label: TextStyle = TextStyle(fontSize = 14.sp, lineHeight = 20.sp, fontWeight = FontWeight.Medium),
    val price: TextStyle = TextStyle(fontSize = 20.sp, lineHeight = 26.sp, fontWeight = FontWeight.Bold),
    val tag: TextStyle = TextStyle(fontSize = 12.sp, lineHeight = 16.sp, fontWeight = FontWeight.Medium)
)

// The only color in the app. Change this one line to recolor everything.
private val BaseColor = Color(0xFF1565C0)

// Shades of BaseColor: 0f = BaseColor itself, 1f = fully white or fully black
private fun lighter(amount: Float) = lerp(BaseColor, Color.White, amount)
private fun darker(amount: Float) = lerp(BaseColor, Color.Black, amount)

private val LightColors = AppColors(
    background = lighter(0.94f),
    surface = lighter(0.82f),
    primary = BaseColor,
    onPrimary = lighter(0.94f),
    textPrimary = darker(0.6f),
    textSecondary = darker(0.35f)
)

private val DarkColors = AppColors(
    background = darker(0.75f),
    surface = darker(0.55f),
    primary = lighter(0.6f),
    onPrimary = darker(0.6f),
    textPrimary = lighter(0.9f),
    textSecondary = lighter(0.7f)
)

private val LocalAppColors = staticCompositionLocalOf { LightColors }
private val LocalAppTypography = staticCompositionLocalOf { AppTypography() }

// Wrap the UI in this: AppTheme { ImageScreen() }
@Composable
fun AppTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    CompositionLocalProvider(
        LocalAppColors provides if (darkTheme) DarkColors else LightColors,
        content = content
    )
}

// Read values with AppTheme.colors.primary or AppTheme.typography.body
object AppTheme {
    val colors: AppColors
        @Composable
        @ReadOnlyComposable
        get() = LocalAppColors.current

    val typography: AppTypography
        @Composable
        @ReadOnlyComposable
        get() = LocalAppTypography.current
}
