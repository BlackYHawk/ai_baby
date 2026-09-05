package com.aibaby.theme

import com.tencent.kuikly.compose.ui.text.TextStyle
import com.tencent.kuikly.compose.ui.text.font.FontFamily
import com.tencent.kuikly.compose.ui.text.font.FontWeight
import com.tencent.kuikly.compose.ui.unit.sp

object AIBabyType {
    // Backward-compatible aliases
    val Display = TextStyle(fontSize = 48.sp, fontWeight = FontWeight.SemiBold, fontFamily = FontFamily.Serif, letterSpacing = (-0.03).sp)
    val Title = TextStyle(fontSize = 17.sp, fontWeight = FontWeight.SemiBold)
    val Subtitle = TextStyle(fontSize = 14.sp, fontWeight = FontWeight.SemiBold)
    val Body = TextStyle(fontSize = 13.sp, fontWeight = FontWeight.Normal)
    val BodyStrong = TextStyle(fontSize = 13.sp, fontWeight = FontWeight.SemiBold)
    val Meta = TextStyle(fontSize = 11.sp, fontWeight = FontWeight.Normal)
    val MetaStrong = TextStyle(fontSize = 11.sp, fontWeight = FontWeight.SemiBold)
    val Mono = TextStyle(fontSize = 11.sp, fontFamily = FontFamily.Monospace)
    val MonoTiny = TextStyle(fontSize = 10.sp, fontFamily = FontFamily.Monospace)
    val MonoSmall = TextStyle(fontSize = 12.sp, fontFamily = FontFamily.Monospace)
}
