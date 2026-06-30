package com.aibaby.components

import androidx.compose.runtime.Composable
import com.tencent.kuikly.compose.foundation.background
import com.tencent.kuikly.compose.foundation.layout.*
import com.tencent.kuikly.compose.material3.Text
import com.tencent.kuikly.compose.ui.Modifier
import com.tencent.kuikly.compose.ui.graphics.Color
import com.tencent.kuikly.compose.ui.text.font.FontFamily
import com.tencent.kuikly.compose.ui.unit.dp
import com.tencent.kuikly.compose.ui.unit.sp
import com.aibaby.theme.AIBabyColors
import com.aibaby.theme.AIBabyShape

enum class PillStyle(val bg: Color, val fg: Color) {
    Accent(AIBabyColors.AccentSoft, AIBabyColors.Primary),
    OnAccent(Color.White.copy(alpha = 0.2f), Color.White),
    Error(Color(0x1EB3261E), AIBabyColors.Error),
    Success(Color(0x1E4F8A4A), AIBabyColors.Success),
    Warning(Color(0x1ED4A030), Color(0xFFB08010)),
    Info(Color(0x1E3898EC), Color(0xFF3898EC))
}

@Composable
fun Pill(text: String, style: PillStyle = PillStyle.Accent) {
    Text(
        text = text,
        fontSize = 10.sp,
        fontFamily = FontFamily.Monospace,
        letterSpacing = 0.06.sp,
        color = style.fg,
        modifier = Modifier.background(style.bg, AIBabyShape.Pill).padding(horizontal = 10.dp, vertical = 4.dp)
    )
}
