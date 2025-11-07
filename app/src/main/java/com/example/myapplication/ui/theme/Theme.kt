package com.example.myapplication.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

// iOS风格的浅色主题
private val iOSLightColorScheme = lightColorScheme(
    primary = iOSBlue,
    onPrimary = Color.White,
    primaryContainer = iOSBlueLight,
    onPrimaryContainer = iOSBlueDark,
    
    secondary = iOSTextSecondary,
    onSecondary = Color.White,
    secondaryContainer = iOSGroupedBackgroundSecondary,
    onSecondaryContainer = iOSTextPrimary,
    
    tertiary = iOSOrange,
    onTertiary = Color.White,
    
    background = iOSBackground,
    onBackground = iOSTextPrimary,
    
    surface = iOSBackgroundSecondary,
    onSurface = iOSTextPrimary,
    surfaceVariant = iOSGroupedBackground,
    onSurfaceVariant = iOSTextSecondary,
    
    error = iOSRed,
    onError = Color.White,
    
    outline = iOSSeparator,
    outlineVariant = iOSSeparatorLight
)

@Composable
fun MyApplicationTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    // 目前只使用浅色主题，保持iOS风格
    val colorScheme = iOSLightColorScheme

    MaterialTheme(
        colorScheme = colorScheme,
        typography = Typography,
        content = content
    )
}
