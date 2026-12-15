// Theme.kt
// Tema Material Design 3 Kopi Bukit dengan palet hangat khas UMKM Lampung.
package com.example

import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Shapes
import androidx.compose.material3.Typography
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

/** Skema warna utama Kopi Bukit: cokelat kopi, latar krem hangat, kartu putih hangat, teks cokelat gelap. */
private val KopiBukitColors = lightColorScheme(
    primary = Color(0xFF6F4E37),              // Cokelat kopi utama
    onPrimary = Color.White,
    primaryContainer = Color(0xFFF1E3D3),     // Krem hangat untuk latar emoji dan aksen
    onPrimaryContainer = Color(0xFF3B2416),
    secondary = Color(0xFF8A5A2B),            // Aksen gula aren / kayu manis
    onSecondary = Color.White,
    secondaryContainer = Color(0xFFEBD9C5),
    onSecondaryContainer = Color(0xFF3B2416),
    tertiary = Color(0xFF4F633B),             // Hijau daun kopi Lampung
    onTertiary = Color.White,
    background = Color(0xFFFFF9F3),           // Latar belakang krem hangat
    onBackground = Color(0xFF241A14),         // Teks cokelat gelap berkontras tinggi
    surface = Color(0xFFFFFCF8),              // Putih hangat untuk kartu dan sheet
    onSurface = Color(0xFF241A14),
    surfaceVariant = Color(0xFFF4EADF),
    onSurfaceVariant = Color(0xFF5E4B3F),
    outline = Color(0xFFD6C4B4),
    error = Color(0xFFB3261E),
    onError = Color.White
)

/** Tipografi Material 3 yang jelas dan nyaman saat ukuran huruf sistem diperbesar. */
private val KopiBukitTypography = Typography(
    headlineSmall = TextStyle(
        fontFamily = FontFamily.SansSerif,
        fontWeight = FontWeight.Bold,
        fontSize = 22.sp,
        lineHeight = 28.sp
    ),
    titleLarge = TextStyle(
        fontFamily = FontFamily.SansSerif,
        fontWeight = FontWeight.Bold,
        fontSize = 20.sp,
        lineHeight = 26.sp
    ),
    titleMedium = TextStyle(
        fontFamily = FontFamily.SansSerif,
        fontWeight = FontWeight.SemiBold,
        fontSize = 16.sp,
        lineHeight = 22.sp
    ),
    titleSmall = TextStyle(
        fontFamily = FontFamily.SansSerif,
        fontWeight = FontWeight.SemiBold,
        fontSize = 14.sp,
        lineHeight = 20.sp
    ),
    bodyLarge = TextStyle(
        fontFamily = FontFamily.SansSerif,
        fontWeight = FontWeight.Normal,
        fontSize = 16.sp,
        lineHeight = 23.sp
    ),
    bodyMedium = TextStyle(
        fontFamily = FontFamily.SansSerif,
        fontWeight = FontWeight.Normal,
        fontSize = 14.sp,
        lineHeight = 20.sp
    ),
    bodySmall = TextStyle(
        fontFamily = FontFamily.SansSerif,
        fontWeight = FontWeight.Normal,
        fontSize = 12.sp,
        lineHeight = 17.sp
    ),
    labelLarge = TextStyle(
        fontFamily = FontFamily.SansSerif,
        fontWeight = FontWeight.SemiBold,
        fontSize = 14.sp,
        lineHeight = 18.sp
    ),
    labelSmall = TextStyle(
        fontFamily = FontFamily.SansSerif,
        fontWeight = FontWeight.Medium,
        fontSize = 11.sp,
        lineHeight = 15.sp
    )
)

/** Bentuk sudut membulat yang konsisten di seluruh komponen Kopi Bukit. */
private val KopiBukitShapes = Shapes(
    small = RoundedCornerShape(10.dp),
    medium = RoundedCornerShape(16.dp),
    large = RoundedCornerShape(24.dp)
)

/** Wrapper tema utama aplikasi Kopi Bukit. */
@Composable
fun KopiBukitTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = KopiBukitColors,
        typography = KopiBukitTypography,
        shapes = KopiBukitShapes,
        content = content
    )
}
