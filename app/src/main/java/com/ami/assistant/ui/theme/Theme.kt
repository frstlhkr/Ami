package com.ami.assistant.ui.theme

import android.app.Activity
import android.os.Build
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Shapes
import androidx.compose.material3.Typography
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.dynamicDarkColorScheme
import androidx.compose.material3.dynamicLightColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.SideEffect
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalView
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.core.view.WindowCompat
import com.ami.assistant.R

// ---------------------------------------------------------------------------
// Ami brand tokens — a warm, friendly, premium palette:
// royal violet (trust) + coral (warmth) + mint (success) on lavender paper.
// ---------------------------------------------------------------------------

val Violet = Color(0xFF6C5CE7)
val VioletDeep = Color(0xFF4A3AD4)
val VioletNight = Color(0xFF2E2390)
val VioletSoft = Color(0xFFECE8FF)
val Coral = Color(0xFFFF7A59)
val CoralDeep = Color(0xFFF25B7E)
val Amber = Color(0xFFFFA94D)
val Mint = Color(0xFF1FB58F)
val MintSoft = Color(0xFFD9F5EE)
val Ink = Color(0xFF1B1638)
val InkSoft = Color(0xFF6A6685)
val Paper = Color(0xFFF7F5FC)
val LineSoft = Color(0xFFE9E5F5)
val RoseDanger = Color(0xFFE5484D)

/** Signature gradient used on hero surfaces and the brand mark. */
val BrandGradient: List<Color> = listOf(Color(0xFF7C6BFF), Color(0xFF5A47E8), Color(0xFF3B2BB8))

private val PlusJakarta = FontFamily(
    Font(R.font.pjs_regular, FontWeight.Normal),
    Font(R.font.pjs_medium, FontWeight.Medium),
    Font(R.font.pjs_semibold, FontWeight.SemiBold),
    Font(R.font.pjs_bold, FontWeight.Bold),
    Font(R.font.pjs_extrabold, FontWeight.ExtraBold)
)

private val LightColors = lightColorScheme(
    primary = Violet,
    onPrimary = Color.White,
    primaryContainer = VioletSoft,
    onPrimaryContainer = Color(0xFF231A7E),
    secondary = Coral,
    onSecondary = Color.White,
    secondaryContainer = Color(0xFFFFE8E0),
    onSecondaryContainer = Color(0xFF6B2410),
    tertiary = Mint,
    onTertiary = Color.White,
    tertiaryContainer = MintSoft,
    onTertiaryContainer = Color(0xFF064E3D),
    background = Paper,
    onBackground = Ink,
    surface = Color.White,
    onSurface = Ink,
    surfaceVariant = Color(0xFFF1EEFA),
    onSurfaceVariant = InkSoft,
    surfaceContainerLowest = Color.White,
    surfaceContainerLow = Color(0xFFFBFAFF),
    surfaceContainer = Color(0xFFF4F2FB),
    surfaceContainerHigh = Color(0xFFEFECF9),
    surfaceContainerHighest = Color(0xFFEAE6F6),
    outline = Color(0xFFC8C3DE),
    outlineVariant = LineSoft,
    error = RoseDanger,
    onError = Color.White,
    errorContainer = Color(0xFFFFE4E4),
    onErrorContainer = Color(0xFF7A1014),
    scrim = Color(0xFF100B2E)
)

private val DarkColors = darkColorScheme(
    primary = Color(0xFFB7ACFF),
    onPrimary = Color(0xFF22177F),
    primaryContainer = Color(0xFF3B2EA6),
    onPrimaryContainer = Color(0xFFE6E1FF),
    secondary = Color(0xFFFFA189),
    onSecondary = Color(0xFF5C1F0C),
    secondaryContainer = Color(0xFF6E2E1B),
    onSecondaryContainer = Color(0xFFFFDBD1),
    tertiary = Color(0xFF5ED9B8),
    onTertiary = Color(0xFF00382A),
    tertiaryContainer = Color(0xFF0B5442),
    onTertiaryContainer = Color(0xFFC9F5E6),
    background = Color(0xFF0D0B1A),
    onBackground = Color(0xFFEDEBF9),
    surface = Color(0xFF161329),
    onSurface = Color(0xFFEDEBF9),
    surfaceVariant = Color(0xFF221E3B),
    onSurfaceVariant = Color(0xFFB4AFCE),
    surfaceContainerLowest = Color(0xFF0A0816),
    surfaceContainerLow = Color(0xFF131024),
    surfaceContainer = Color(0xFF191630),
    surfaceContainerHigh = Color(0xFF201C39),
    surfaceContainerHighest = Color(0xFF282343),
    outline = Color(0xFF4C476B),
    outlineVariant = Color(0xFF2E2A4B),
    error = Color(0xFFFF8A8E),
    onError = Color(0xFF5B0A0F),
    errorContainer = Color(0xFF7A151B),
    onErrorContainer = Color(0xFFFFDADB),
    scrim = Color.Black
)

private val AmiTypography = Typography(
    displayLarge = TextStyle(fontFamily = PlusJakarta, fontSize = 44.sp, fontWeight = FontWeight.Bold, lineHeight = 50.sp, letterSpacing = (-0.5).sp),
    displayMedium = TextStyle(fontFamily = PlusJakarta, fontSize = 38.sp, fontWeight = FontWeight.Bold, lineHeight = 44.sp, letterSpacing = (-0.4).sp),
    displaySmall = TextStyle(fontFamily = PlusJakarta, fontSize = 33.sp, fontWeight = FontWeight.Bold, lineHeight = 38.sp, letterSpacing = (-0.3).sp),
    headlineLarge = TextStyle(fontFamily = PlusJakarta, fontSize = 30.sp, fontWeight = FontWeight.Bold, lineHeight = 36.sp, letterSpacing = (-0.3).sp),
    headlineMedium = TextStyle(fontFamily = PlusJakarta, fontSize = 26.sp, fontWeight = FontWeight.Bold, lineHeight = 32.sp, letterSpacing = (-0.2).sp),
    headlineSmall = TextStyle(fontFamily = PlusJakarta, fontSize = 22.sp, fontWeight = FontWeight.Bold, lineHeight = 28.sp),
    titleLarge = TextStyle(fontFamily = PlusJakarta, fontSize = 20.sp, fontWeight = FontWeight.Bold, lineHeight = 26.sp),
    titleMedium = TextStyle(fontFamily = PlusJakarta, fontSize = 16.sp, fontWeight = FontWeight.SemiBold, lineHeight = 22.sp),
    titleSmall = TextStyle(fontFamily = PlusJakarta, fontSize = 14.sp, fontWeight = FontWeight.SemiBold, lineHeight = 20.sp),
    bodyLarge = TextStyle(fontFamily = PlusJakarta, fontSize = 16.sp, fontWeight = FontWeight.Normal, lineHeight = 24.sp),
    bodyMedium = TextStyle(fontFamily = PlusJakarta, fontSize = 14.sp, fontWeight = FontWeight.Normal, lineHeight = 20.sp),
    bodySmall = TextStyle(fontFamily = PlusJakarta, fontSize = 12.sp, fontWeight = FontWeight.Medium, lineHeight = 17.sp),
    labelLarge = TextStyle(fontFamily = PlusJakarta, fontSize = 15.sp, fontWeight = FontWeight.SemiBold, lineHeight = 20.sp),
    labelMedium = TextStyle(fontFamily = PlusJakarta, fontSize = 13.sp, fontWeight = FontWeight.SemiBold, lineHeight = 18.sp),
    labelSmall = TextStyle(fontFamily = PlusJakarta, fontSize = 11.sp, fontWeight = FontWeight.SemiBold, lineHeight = 15.sp, letterSpacing = 0.2.sp)
)

private val AmiShapes = Shapes(
    extraSmall = RoundedCornerShape(10.dp),
    small = RoundedCornerShape(14.dp),
    medium = RoundedCornerShape(20.dp),
    large = RoundedCornerShape(26.dp),
    extraLarge = RoundedCornerShape(32.dp)
)

/**
 * Theme wrapper. Brand colors are the default (premium consistency);
 * Android 12+ dynamic colors stay available as an explicit opt-in.
 *
 * [forceLightSystemBars] lets full-screen surfaces (alert / call) keep white
 * status-bar icons regardless of the selected theme.
 */
@Composable
fun AmiTheme(
    themeMode: Int = 0, // 0 system, 1 light, 2 dark
    dynamicColor: Boolean = false,
    forceLightSystemBars: Boolean? = null,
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
        if (dark) DarkColors else LightColors
    }
    val view = LocalView.current
    if (!view.isInEditMode) {
        SideEffect {
            val window = (view.context as? Activity)?.window ?: return@SideEffect
            WindowCompat.getInsetsController(window, view).apply {
                isAppearanceLightStatusBars = forceLightSystemBars ?: !dark
                isAppearanceLightNavigationBars = forceLightSystemBars ?: !dark
            }
        }
    }
    MaterialTheme(colorScheme = scheme, typography = AmiTypography, shapes = AmiShapes, content = content)
}
