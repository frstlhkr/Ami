package com.ami.assistant.ui.theme

import android.os.Build
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Typography
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.dynamicDarkColorScheme
import androidx.compose.material3.dynamicLightColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.SideEffect
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp
import com.google.accompanist.systemuicontroller.rememberSystemUiController

val Teal = Color(0xFF00897B)
val TealDark = Color(0xFF00695C)
val Coral = Color(0xFFFF7A59)
val Ink = Color(0xFF10201D)
val Paper = Color(0xFFF7FAF9)

private val LightScheme = lightColorScheme(
    primary = Teal,
    onPrimary = Color.White,
    primaryContainer = Color(0xFFD7F0EA),
    onPrimaryContainer = Color(0xFF063F39),
    secondary = Coral,
    onSecondary = Color.White,
    secondaryContainer = Color(0xFFFFE3D9),
    onSecondaryContainer = Color(0xFF5C2412),
    background = Paper,
    onBackground = Ink,
    surface = Color.White,
    onSurface = Ink,
    surfaceVariant = Color(0xFFE8F1EE),
    onSurfaceVariant = Color(0xFF43534F),
    outline = Color(0xFFB9C9C4),
    error = Color(0xFFB3261E),
    tertiary = Color(0xFF7C4DFF)
)

private val DarkScheme = darkColorScheme(
    primary = Color(0xFF4FD8C4),
    onPrimary = Color(0xFF003730),
    primaryContainer = Color(0xFF00594E),
    onPrimaryContainer = Color(0xFFB9F2E6),
    secondary = Color(0xFFFFAB91),
    onSecondary = Color(0xFF5C1E08),
    secondaryContainer = Color(0xFF7A2E14),
    onSecondaryContainer = Color(0xFFFFD9CC),
    background = Color(0xFF0D1614),
    onBackground = Color(0xFFE2EDE9),
    surface = Color(0xFF17211E),
    onSurface = Color(0xFFE2EDE9),
    surfaceVariant = Color(0xFF22312C),
    onSurfaceVariant = Color(0xFFB7C7C1),
    outline = Color(0xFF3E5049),
    error = Color(0xFFF2B8B5)
)

private val AmiTypography = Typography(
    headlineMedium = TextStyle(fontSize = 28.sp, fontWeight = FontWeight.Bold, lineHeight = 34.sp),
    headlineSmall = TextStyle(fontSize = 24.sp, fontWeight = FontWeight.Bold, lineHeight = 30.sp),
    titleLarge = TextStyle(fontSize = 20.sp, fontWeight = FontWeight.Bold, lineHeight = 26.sp),
    titleMedium = TextStyle(fontSize = 16.sp, fontWeight = FontWeight.SemiBold, lineHeight = 22.sp),
    bodyLarge = TextStyle(fontSize = 16.sp, lineHeight = 24.sp),
    bodyMedium = TextStyle(fontSize = 14.sp, lineHeight = 20.sp),
    labelLarge = TextStyle(fontSize = 14.sp, fontWeight = FontWeight.SemiBold),
    labelMedium = TextStyle(fontSize = 12.sp, fontWeight = FontWeight.SemiBold),
    labelSmall = TextStyle(fontSize = 11.sp, fontWeight = FontWeight.SemiBold)
)

@Composable
fun AmiTheme(
    themeMode: Int = 0, // 0 system, 1 light, 2 dark
    dynamicColor: Boolean = true,
    content: @Composable () -> Unit
) {
    val dark = when (themeMode) {
        1 -> false
        2 -> true
        else -> isSystemInDarkTheme()
    }
    val context = LocalContext.current
    val scheme = if (dynamicColor && Build.VERSION.SDK_INT >= 31) {
        if (dark) dynamicDarkColorScheme(context) else dynamicLightColorScheme(context)
    } else {
        if (dark) DarkScheme else LightScheme
    }
    val weak = rememberSystemUiController()
    SideEffect {
        weak.setStatusBarColor(color = scheme.background, darkIcons = !dark)
        weak.setNavigationBarColor(color = scheme.background, darkIcons = !dark)
    }
    MaterialTheme(colorScheme = scheme, typography = AmiTypography, content = content)
}
