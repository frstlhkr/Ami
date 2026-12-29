package com.ami.assistant.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.readonly
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp
import androidx.compose.material3.TextStyle
import androidx.compose.material3.Typography

val AmiLightColorScheme = lightColorScheme(
    primary = Color(0xFF00897B),
    onPrimary = Color(0xFFFFFFFF),
    primaryContainer = Color(0xFFE0F2F1),
    onPrimaryContainer = Color(0xFF006064),
    secondary = Color(0xFF00897B),
    onSecondary = Color(0xFFFFFFFF),
    secondaryContainer = Color(0xFFE0F2F1),
    onSecondaryContainer = Color(0xFF006064),
    surface = Color(0xFFF7FAF9),
    onSurface = Color(0xFF212121),
    surfaceVariant = Color(0xFFE0F2F1),
    onSurfaceVariant = Color(0xFF212121),
    error = Color(0xFFB00020),
    errorContainer = Color(0xFFB00020),
    onErrorContainer = Color(0xFFFFFFFF),
    outline = Color(0xFF78909C)
)

val AmiDarkColorScheme = darkColorScheme(
    primary = Color(0xFF009688),
    onPrimary = Color(0xFFFFFFFF),
    primaryContainer = Color(0xFF004D41),
    onPrimaryContainer = Color(0xFFFFFFFF),
    secondary = Color(0xFF009688),
    onSecondary = Color(0xFFFFFFFF),
    secondaryContainer = Color(0xFF004D41),
    onSecondaryContainer = Color(0xFFFFFFFF),
    surface = Color(0xFF121212),
    onSurface = Color(0xFFE0E0E0),
    surfaceVariant = Color(0xFF212121),
    onSurfaceVariant = Color(0xFFB0B0B0),
    error = Color(0xFFCF6679),
    errorContainer = Color(0xFFCF6679),
    onErrorContainer = Color(0xFFFFFFFF),
    outline = Color(0xFF845EC2)
)

@Composable
fun AmiTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    val colorScheme = if (darkTheme) AmiDarkColorScheme else AmiLightColorScheme
    MaterialTheme(
        colorScheme = colorScheme,
        typography = AmiTypography,
        content = content
    )
}

@readonly
val AmiTypography = Typography(
    h1 = TextStyle(fontWeight = FontWeight.Normal, fontSize = 32.sp),
    h2 = TextStyle(fontWeight = FontWeight.Normal, fontSize = 24.sp),
    h3 = TextStyle(fontWeight = FontWeight.Normal, fontSize = 20.sp),
    h4 = TextStyle(fontWeight = FontWeight.Normal, fontSize = 18.sp),
    h5 = TextStyle(fontWeight = FontWeight.Normal, fontSize = 16.sp),
    h6 = TextStyle(fontWeight = FontWeight.Normal, fontSize = 14.sp),
    body1 = TextStyle(fontWeight = FontWeight.Normal, fontSize = 16.sp),
    body2 = TextStyle(fontWeight = FontWeight.Normal, fontSize = 14.sp),
    subtitle1 = TextStyle(fontWeight = FontWeight.Normal, fontSize = 15.sp),
    subtitle2 = TextStyle(fontWeight = FontWeight.Normal, fontSize = 13.sp),
    caption = TextStyle(fontWeight = FontWeight.Normal, fontSize = 12.sp),
    overline = TextStyle(fontWeight = FontWeight.Normal, fontSize = 10.sp),
    button = TextStyle(fontWeight = FontWeight.Normal, fontSize = 14.sp),
    subtitleCaption = TextStyle(fontWeight = FontWeight.Normal, fontSize = 11.sp)
)
