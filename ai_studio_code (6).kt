package com.rahul.expensemanager.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

val DeepNavy = Color(0xFF0B1F3A)
val DeepNavyDarkSurface = Color(0xFF0F1D32)
val DeepNavyBg = Color(0xFF07111F)
val EmeraldPrimary = Color(0xFF059669)
val EmeraldBright = Color(0xFF10B981)
val LightBg = Color(0xFFF4F6F9)
val SlateBorder = Color(0xFFE2E8F0)

private val LightColors = lightColorScheme(
    primary = DeepNavy,
    onPrimary = Color.White,
    secondary = EmeraldPrimary,
    onSecondary = Color.White,
    background = LightBg,
    onBackground = Color(0xFF0F172A),
    surface = Color.White,
    onSurface = Color(0xFF0F172A),
    surfaceVariant = Color(0xFFEEF2F6),
    onSurfaceVariant = Color(0xFF475569),
    outline = SlateBorder
)

private val DarkColors = darkColorScheme(
    primary = EmeraldBright,
    onPrimary = Color(0xFF052E16),
    secondary = EmeraldPrimary,
    onSecondary = Color.White,
    background = DeepNavyBg,
    onBackground = Color(0xFFF1F5F9),
    surface = DeepNavyDarkSurface,
    onSurface = Color(0xFFF1F5F9),
    surfaceVariant = Color(0xFF162742),
    onSurfaceVariant = Color(0xFF94A3B8),
    outline = Color(0xFF1E2D45)
)

@Composable
fun RahulTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    MaterialTheme(
        colorScheme = if (darkTheme) DarkColors else LightColors,
        content = content
    )
}