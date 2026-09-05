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
fun KickCounterScreen(
    onBack: () -> Unit = {},
    onNavigateToRecords: () -> Unit = {}
) {
    var kickCount by remember { mutableStateOf(3) }
    val target = 10
    val progress = (kickCount.toFloat() / target).coerceIn(0f, 1f)

    Column(Modifier.fillMaxSize().background(AIBabyColors.Background)) {
        DetailHeader("胎动计数", onBack)

        LazyColumn(
            Modifier.fillMaxSize(),
            contentPadding = PaddingValues(bottom = 28.dp)
        ) {
            // Hero card
            item {
                Box(
                    Modifier
                        .padding(horizontal = 20.dp, vertical = 12.dp)
                        .background(AIBabyColors.Surface, RoundedCornerShape(14.dp))
                        .border(1.dp, AIBabyColors.Border, RoundedCornerShape(14.dp))
                        .padding(24.dp),
                    contentAlignment = Alignment.Center
                ) {
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        Text(kickCount.toString(), fontSize = 80.sp,
                            fontWeight = FontWeight.Bold, fontFamily = FontFamily.Monospace,
                            color = AIBabyColors.Primary)
                        Text("今日胎动次数", fontSize = 14.sp, color = AIBabyColors.TextSecondary,
                            modifier = Modifier.padding(bottom = 16.dp))
                        Box(
                            Modifier
                                .size(80.dp)
                                .background(AIBabyColors.Primary, RoundedCornerShape(40.dp))
                                .clickable { if (kickCount < target) kickCount++ },
                            contentAlignment = Alignment.Center
                        ) {
                            Text("+1", fontSize = 28.sp, fontWeight = FontWeight.Bold, color = Color.White)
                        }
                        Spacer(Modifier.height(20.dp))
                        ProgressBar(progress, AIBabyColors.Border, AIBabyColors.Primary, 6)
                        Text(
                            "目标 ${target} 次 · 还差 ${target - kickCount} 次",
                            fontSize = 12.sp, color = AIBabyColors.TextSecondary,
                            fontFamily = FontFamily.Monospace, modifier = Modifier.padding(top = 8.dp)
                        )
                        Text("孕28周后每天记录，轻轻点击按钮计数",
                            fontSize = 11.sp, color = AIBabyColors.TextSecondary,
                            modifier = Modifier.padding(top = 12.dp))
                    }
                }
            }

            // Today records
            item {
                Column(Modifier.padding(horizontal = 20.dp)) {
                    SectionTitle("今日记录")
                    Spacer(Modifier.height(10.dp))
                    KickRecordRow("14:30", "第 1 次胎动", "活跃时段")
                    Spacer(Modifier.height(8.dp))
                    KickRecordRow("15:45", "第 2 次胎动", "活跃时段")
                    Spacer(Modifier.height(8.dp))
                    KickRecordRow("18:20", "第 3 次胎动", "活跃时段")
                }
            }
        }
    }
}

@Composable
private fun KickRecordRow(time: String, title: String, subtitle: String) {
    Row(
        Modifier.fillMaxWidth()
            .background(AIBabyColors.Surface, RoundedCornerShape(14.dp))
            .border(1.dp, AIBabyColors.Border, RoundedCornerShape(14.dp))
            .padding(14.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(time, fontSize = 12.sp, fontFamily = FontFamily.Monospace,
            color = AIBabyColors.TextSecondary, modifier = Modifier.width(48.dp))
        Column(Modifier.weight(1f)) {
            Text(title, fontSize = 14.sp, fontWeight = FontWeight.Medium, color = AIBabyColors.TextPrimary)
            Text(subtitle, fontSize = 12.sp, color = AIBabyColors.TextSecondary)
        }
    }
}
