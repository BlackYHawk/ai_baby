package com.aibaby.screens.prenatal

import androidx.compose.runtime.*
import com.tencent.kuikly.compose.foundation.*
import com.tencent.kuikly.compose.foundation.layout.*
import com.tencent.kuikly.compose.foundation.lazy.LazyColumn
import com.tencent.kuikly.compose.foundation.shape.RoundedCornerShape
import com.tencent.kuikly.compose.material3.*
import com.tencent.kuikly.compose.ui.*
import com.tencent.kuikly.compose.ui.text.font.FontWeight
import com.tencent.kuikly.compose.ui.unit.*
import com.aibaby.components.*
import com.aibaby.theme.*

@Composable
fun PrenatalRecordsScreen(onBack: () -> Unit = {}) {
    Column(Modifier.fillMaxSize().background(AIBabyColors.Background)) {
        StatusBar()
        Row(Modifier.fillMaxWidth().padding(horizontal = 20.dp, vertical = 8.dp),
            verticalAlignment = Alignment.CenterVertically) {
            IconBtn("←") { onBack() }
            Spacer(Modifier.width(12.dp))
            Text("产检档案", style = AIBabyType.Title)
        }
        LazyColumn(Modifier.fillMaxSize().padding(horizontal = 20.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)) {
            item {
                Card(shape = AIBabyShape.Card,
                    colors = CardDefaults.cardColors(containerColor = AIBabyColors.Surface),
                    border = BorderStroke(1.dp, AIBabyColors.Border)) {
                    Column(Modifier.padding(16.dp)) {
                        Text("孕早期 (1-12周)", style = AIBabyType.BodyStrong)
                        Spacer(Modifier.height(8.dp))
                        RecordItem("确认怀孕", "2025-09-01", "血HCG + B超")
                        RecordItem("NT检查", "2025-10-15", "颈后透明带扫描")
                    }
                }
            }
            item {
                Card(shape = AIBabyShape.Card,
                    colors = CardDefaults.cardColors(containerColor = AIBabyColors.Surface),
                    border = BorderStroke(1.dp, AIBabyColors.Border)) {
                    Column(Modifier.padding(16.dp)) {
                        Text("孕中期 (13-27周)", style = AIBabyType.BodyStrong)
                        Spacer(Modifier.height(8.dp))
                        RecordItem("唐氏筛查", "2025-11-01", "低风险")
                        RecordItem("大排畸", "2025-12-01", "B超系统筛查")
                        RecordItem("糖耐量测试", "2025-12-15", "OGTT 正常")
                    }
                }
            }
            item {
                Card(shape = AIBabyShape.Card,
                    colors = CardDefaults.cardColors(containerColor = AIBabyColors.Surface),
                    border = BorderStroke(1.dp, AIBabyColors.Border)) {
                    Column(Modifier.padding(16.dp)) {
                        Text("孕晚期 (28-40周)", style = AIBabyType.BodyStrong)
                        Spacer(Modifier.height(8.dp))
                        RecordItem("第28周产检", "2026-01-15", "B超+血常规")
                    }
                }
            }
            item { Spacer(Modifier.height(28.dp)) }
        }
    }
}

@Composable
private fun RecordItem(title: String, date: String, desc: String) {
    Row(Modifier.fillMaxWidth().padding(vertical = 6.dp)) {
        Box(Modifier.size(8.dp).background(AIBabyColors.Primary, RoundedCornerShape(1000.dp)))
        Spacer(Modifier.width(10.dp))
        Column(Modifier.weight(1f)) {
            Text(title, fontSize = 14.sp, fontWeight = FontWeight.Medium)
            Text("$date · $desc", style = AIBabyType.Meta, color = AIBabyColors.TextSecondary)
        }
    }
}
