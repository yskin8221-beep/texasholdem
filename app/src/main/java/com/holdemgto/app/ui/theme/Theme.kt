package com.holdemgto.app.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Typography
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp

val BgDeep = Color(0xFF0A1018)
val BgSurface = Color(0xFF121C29)
val BgCard = Color(0xFF172434)
val BgElevated = Color(0xFF1E2F44)
val BorderSubtle = Color(0xFF283C54)

val TextPrimary = Color(0xFFF1F5F9)
val TextSecondary = Color(0xFF94A3B8)
val TextMuted = Color(0xFF64748B)

val AccentEmerald = Color(0xFF22C55E)
val AccentGold = Color(0xFFF59E0B)
val ActionRaise = Color(0xFFE11D48)   // Crimson red for Raise / 3Bet / 4Bet
val ActionCall = Color(0xFF16A34A)    // Felt green for Call
val ActionFold = Color(0xFF1E293B)    // Slate for Fold
val ActionCheck = Color(0xFF0EA5E9)   // Sky blue for Check
val ActionBetSmall = Color(0xFFF97316) // Orange for Bet 33%
val ActionBetBig = Color(0xFFE11D48)   // Crimson for Bet 75%

val SuitSpade = Color(0xFFE2E8F0)
val SuitHeart = Color(0xFFEF4444)
val SuitDiamond = Color(0xFF38BDF8)
val SuitClub = Color(0xFF4ADE80)

private val HoldemDarkColorScheme = darkColorScheme(
    primary = AccentEmerald,
    onPrimary = Color(0xFF052E16),
    secondary = AccentGold,
    onSecondary = Color(0xFF451A03),
    tertiary = ActionCheck,
    background = BgDeep,
    onBackground = TextPrimary,
    surface = BgSurface,
    onSurface = TextPrimary,
    surfaceVariant = BgCard,
    onSurfaceVariant = TextSecondary,
    outline = BorderSubtle,
    error = ActionRaise,
    onError = Color.White
)

private val HoldemTypography = Typography(
    headlineSmall = TextStyle(
        fontSize = 20.sp,
        fontWeight = FontWeight.Bold,
        letterSpacing = (-0.3).sp
    ),
    titleMedium = TextStyle(
        fontSize = 16.sp,
        fontWeight = FontWeight.SemiBold
    ),
    bodyMedium = TextStyle(
        fontSize = 14.sp,
        fontWeight = FontWeight.Normal,
        lineHeight = 20.sp
    ),
    labelMedium = TextStyle(
        fontSize = 12.sp,
        fontWeight = FontWeight.Medium
    ),
    labelSmall = TextStyle(
        fontSize = 10.sp,
        fontWeight = FontWeight.Medium
    )
)

@Composable
fun HoldemGtoTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = HoldemDarkColorScheme,
        typography = HoldemTypography,
        content = content
    )
}
