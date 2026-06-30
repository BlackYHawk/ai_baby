package com.aibaby.screens.baby

import androidx.compose.runtime.*
import com.tencent.kuikly.compose.foundation.*
import com.tencent.kuikly.compose.foundation.layout.*
import com.tencent.kuikly.compose.foundation.lazy.LazyColumn
import com.tencent.kuikly.compose.foundation.shape.RoundedCornerShape
import com.tencent.kuikly.compose.material3.*
import com.tencent.kuikly.compose.ui.*
import com.tencent.kuikly.compose.ui.unit.*
import com.aibaby.components.*
import com.aibaby.theme.*

@Composable
fun BabyDetailScreen(babyId: String, onBack: () -> Unit = {}) {
    Column(Modifier.fillMaxSize().background(AIBabyColors.Background)) {
        StatusBar()
        Row(
            Modifier.fillMaxWidth().padding(horizontal = 20.dp, vertical = 8.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            IconBtn("←") { onBack() }
            Spacer(Modifier.width(12.dp))
            Text("宝宝详情", style = AIBabyType.Title)
        }
        LazyColumn(
            Modifier.fillMaxSize().padding(horizontal = 20.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            item {
                Card(
                    shape = AIBabyShape.Card,
                    colors = CardDefaults.cardColors(containerColor = AIBabyColors.Surface),
                    border = BorderStroke(1.dp, AIBabyColors.Border)
                ) {
                    Column(Modifier.padding(16.dp), horizontalAlignment = Alignment.CenterHorizontally) {
                        Box(
                            Modifier.size(80.dp)
                                .background(AIBabyColors.AccentSoft, RoundedCornerShape(1000.dp)),
                            contentAlignment = Alignment.Center
                        ) {
                            Text("👶", fontSize = 36.sp)
                        }
                        Spacer(Modifier.height(12.dp))
                        Text("小豆豆", style = AIBabyType.Title)
                        Text(
                            "2025-06-15 · 男 · 9个月",
                            style = AIBabyType.Meta,
                            color = AIBabyColors.TextSecondary
                        )
                    }
                }
            }
            item {
                SectionHeader("基本信息")
                Card(
                    shape = AIBabyShape.Card,
                    colors = CardDefaults.cardColors(containerColor = AIBabyColors.Surface),
                    border = BorderStroke(1.dp, AIBabyColors.Border)
                ) {
                    Column(Modifier.padding(16.dp)) {
                        InfoRow("出生日期", "2025-06-15")
                        HorizontalDivider(color = AIBabyColors.Border)
                        InfoRow("性别", "男")
                        HorizontalDivider(color = AIBabyColors.Border)
                        InfoRow("出生体重", "3.2 kg")
                        HorizontalDivider(color = AIBabyColors.Border)
                        InfoRow("出身身高", "50 cm")
                    }
                }
            }
            item { Spacer(Modifier.height(28.dp)) }
        }
    }
}

@Composable
private fun InfoRow(label: String, value: String) {
    Row(
        Modifier.fillMaxWidth().padding(vertical = 10.dp),
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Text(label, style = AIBabyType.Body, color = AIBabyColors.TextSecondary)
        Text(value, style = AIBabyType.BodyStrong)
    }
}
