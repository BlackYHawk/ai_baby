package com.aibaby.theme

import com.tencent.kuikly.compose.ui.graphics.Color

/**
 * Design tokens from the 孕妈伴侣 design spec.
 * Dark theme: --bg #111111, --surface #1c1c1e, --accent #30d158
 */
object AIBabyColors {
    // Base
    val Background = Color(0xFF111111)
    val Surface = Color(0xFF1C1C1E)
    val TextPrimary = Color(0xFFFFFFFF)
    val TextSecondary = Color(0xFF8E8E93)
    val Border = Color(0xFF38383A)

    // Brand accent (green)
    val Primary = Color(0xFF30D158)
    val AccentSoft = Color(0x2630D158)       // accent 15% opacity

    // Semantic
    val FgSoft = Color(0x0FFFFFFF)           // fg 6% opacity
    val Error = Color(0xFFFF453A)
    val Warning = Color(0xFFFF9F0A)
    val Info = Color(0xFF64D2FF)
    val Success = Color(0xFF30D158)

    // On-colors
    val OnPrimary = Color(0xFFFFFFFF)
    val OnBackground = Color(0xFFFFFFFF)
    val OnSurface = Color(0xFFFFFFFF)

    // Derived — used throughout screens
    val WechatGreen = Color(0xFF07C160)

    // Custom accent variants used across modules
    val Blue = Color(0xFF64D2FF)
    val BlueSoft = Color(0x267BAAD4)         // ~15%
    val BlueText = Color(0xFF4A85B0)

    val Gold = Color(0xFFB08010)
    val GoldSoft = Color(0x1ED4A030)         // ~12%

    val Pink = Color(0xFFC07080)
    val PinkSoft = Color(0x22F0C8D8)

    val Purple = Color(0xFF7050A0)
    val PurpleSoft = Color(0x229A7FD4)

    val SageSolid = Color(0xFF4A8050)
    val SageLight = Color(0x227DA870)        // ~13%
}
