package com.aibaby.screens.pregnancy

import androidx.compose.runtime.*
import com.tencent.kuikly.compose.foundation.*
import com.tencent.kuikly.compose.foundation.layout.*
import com.tencent.kuikly.compose.foundation.lazy.LazyColumn
import com.tencent.kuikly.compose.foundation.shape.RoundedCornerShape
import com.tencent.kuikly.compose.material3.*
import com.tencent.kuikly.compose.ui.*
import com.tencent.kuikly.compose.ui.graphics.Color
import com.tencent.kuikly.compose.ui.text.font.FontFamily
import com.tencent.kuikly.compose.ui.text.font.FontWeight
import com.tencent.kuikly.compose.ui.unit.*
import com.aibaby.components.*
import com.aibaby.theme.*

@Composable
fun KickCounterScreen(onBack: () -> Unit = {}, onNavigateToRecords: () -> Unit = {}) {
    var kickCount by remember { mutableStateOf(0) }
    val target = 10

    Column(Modifier.fillMaxSize().background(AIBabyColors.Background)) {
        StatusBar()
        // Header
        Row(Modifier.fillMaxWidth().padding(start = 20.dp, end = 20.dp, top = 8.dp, bottom = 14.dp),
            verticalAlignment = Alignment.CenterVertically) {
            IconBtn("←") { onBack() }
            Spacer(Modifier.width(12.dp))
            Text("胎动计数", fontSize = 22.sp, fontWeight = FontWeight.SemiBold,
                fontFamily = FontFamily.Serif, letterSpacing = (-0.02).sp)
        }

        // Kick hero card
        Card(modifier = Modifier.fillMaxWidth().padding(horizontal = 20.dp),
            shape = AIBabyShape.Card,
            colors = CardDefaults.cardColors(containerColor = AIBabyColors.Surface),
            border = BorderStroke(1.dp, AIBabyColors.Border)) {
            Column(Modifier.padding(24.dp), horizontalAlignment = Alignment.CenterHorizontally) {
                Text("$kickCount", fontSize = 80.sp, fontWeight = FontWeight.SemiBold,
                    fontFamily = FontFamily.Serif, letterSpacing = (-0.03).sp,
                    color = AIBabyColors.Primary, lineHeight = 1.sp)
                Text("今日胎动次数", fontSize = 14.sp, color = AIBabyColors.TextSecondary,
                    modifier = Modifier.padding(top = 6.dp))
                // Kick button
                Box(Modifier.padding(vertical = 16.dp).size(80.dp)
                    .background(AIBabyColors.Primary, RoundedCornerShape(50))
                    .clickable { kickCount++ }, contentAlignment = Alignment.Center) {
                    Text("+1", fontSize = 14.sp, fontWeight = FontWeight.SemiBold, color = Color.White)
                }
                // Progress bar
                Box(Modifier.fillMaxWidth().height(6.dp)
                    .background(AIBabyColors.Border, RoundedCornerShape(999.dp))) {
                    Box(Modifier.fillMaxHeight()
                        .fillMaxWidth((kickCount.toFloat() / target).coerceAtMost(1f))
                        .background(AIBabyColors.Primary, RoundedCornerShape(999.dp)))
                }
                Text("目标 $target 次 · 还差 ${target - kickCount} 次",
                    fontSize = 11.sp, fontFamily = FontFamily.Monospace, color = AIBabyColors.TextSecondary,
                    modifier = Modifier.padding(top = 6.dp))
                Text("孕28周后每天记录，轻轻点击按钮计数",
                    fontSize = 12.sp, color = AIBabyColors.TextSecondary,
                    modifier = Modifier.padding(top = 12.dp))
            }
        }

        Spacer(Modifier.height(16.dp))

        // Today's records
        Column(Modifier.padding(horizontal = 20.dp)) {
            Text("今日记录", fontSize = 14.sp, color = AIBabyColors.TextSecondary,
                fontFamily = FontFamily.Monospace, letterSpacing = 0.06.sp,
                modifier = Modifier.padding(bottom = 10.dp))
            Card(shape = AIBabyShape.Card,
                colors = CardDefaults.cardColors(containerColor = AIBabyColors.Surface),
                border = BorderStroke(1.dp, AIBabyColors.Border)) {
                if (kickCount > 0) {
                    Column {
                        repeat(kickCount.coerceAtMost(5)) { i ->
                            Row(Modifier.fillMaxWidth().padding(14.dp, 16.dp),
                                verticalAlignment = Alignment.CenterVertically) {
                                Text("14:${30 + i}", fontSize = 12.sp, fontFamily = FontFamily.Monospace,
                                    color = AIBabyColors.TextSecondary, modifier = Modifier.width(48.dp))
                                Column(Modifier.weight(1f)) {
                                    Text("第 ${i + 1} 次胎动", fontSize = 15.sp, fontWeight = FontWeight.Medium)
                                    Text("活跃时段", fontSize = 12.sp, color = AIBabyColors.TextSecondary,
                                        modifier = Modifier.padding(top = 2.dp))
                                }
                            }
                            if (i < kickCount.coerceAtMost(5) - 1) HorizontalDivider(color = AIBabyColors.Border)
                        }
                    }
                } else {
                    Box(Modifier.fillMaxWidth().padding(24.dp), contentAlignment = Alignment.Center) {
                        Text("暂无记录", fontSize = 14.sp, color = AIBabyColors.TextSecondary)
                    }
                }
            }
        }
    }
}
