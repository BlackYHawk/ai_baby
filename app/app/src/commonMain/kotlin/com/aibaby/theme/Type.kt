package com.aibaby.theme

import com.tencent.kuikly.compose.ui.text.TextStyle
import com.tencent.kuikly.compose.ui.text.font.FontFamily
import com.tencent.kuikly.compose.ui.text.font.FontWeight
import com.tencent.kuikly.compose.ui.unit.sp

object AIBabyType {
    val Display = TextStyle(fontSize = 26.sp, fontWeight = FontWeight.SemiBold, fontFamily = FontFamily.Serif)
    val Title = TextStyle(fontSize = 20.sp, fontWeight = FontWeight.SemiBold, fontFamily = FontFamily.Serif)
    val Subtitle = TextStyle(fontSize = 16.sp, fontWeight = FontWeight.SemiBold)
    val Body = TextStyle(fontSize = 15.sp, fontWeight = FontWeight.Normal)
    val BodyStrong = TextStyle(fontSize = 15.sp, fontWeight = FontWeight.SemiBold)
    val Meta = TextStyle(fontSize = 12.sp, fontWeight = FontWeight.Normal)
    val MetaStrong = TextStyle(fontSize = 12.sp, fontWeight = FontWeight.SemiBold)
}
