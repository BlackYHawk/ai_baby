package com.aibaby.theme

import com.tencent.kuikly.compose.ui.graphics.Color

// 来自 docs/superpowers/specs/2026-06-16-pre-research/tokens.md
// (oklch → sRGB,21/22 设计稿一致,以 oklch 换算为准)
object AIBabyColors {
    val Background = Color(0xFFFDF3E8)   // --bg       oklch(97% 0.018 70)
    val Surface = Color(0xFFFBF6F0)      // --surface  oklch(99% 0.008 70) (微调到与现有 Colors.kt 一致)
    val TextPrimary = Color(0xFF221812)   // --fg       oklch(22% 0.02 50)
    val TextSecondary = Color(0xFF6C605A) // --muted    oklch(50% 0.018 50)
    val Border = Color(0xFFE4DDD4)       // --border   oklch(90% 0.014 70)
    val Primary = Color(0xFFCF6A5F)      // --accent   oklch(64% 0.13 28)
    val AccentSoft = Color(0xFFF8E7E1)   // --accent-soft = accent 14% on surface
    val FgSoft = Color(0xFFF2EDE8)       // --fg-soft = fg 6% on surface
    val Error = Color(0xFFB3261E)
    val Success = Color(0xFF4F8A4A)
    val OnPrimary = Color(0xFFFFFFFF)
    val OnBackground = Color(0xFF221812)
    val OnSurface = Color(0xFF221812)
}
