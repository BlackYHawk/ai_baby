package com.aibaby.screens.prenatal

import com.tencent.kuikly.compose.foundation.*
import com.tencent.kuikly.compose.foundation.layout.*
import com.tencent.kuikly.compose.foundation.lazy.LazyColumn
import com.tencent.kuikly.compose.foundation.shape.RoundedCornerShape
import com.tencent.kuikly.compose.material3.*
import androidx.compose.runtime.*
import com.tencent.kuikly.compose.ui.Alignment
import com.tencent.kuikly.compose.ui.Modifier
import com.tencent.kuikly.compose.ui.graphics.Color
import com.tencent.kuikly.compose.ui.text.font.FontFamily
import com.tencent.kuikly.compose.ui.text.font.FontWeight
import com.tencent.kuikly.compose.ui.unit.dp
import com.tencent.kuikly.compose.ui.unit.sp
import com.aibaby.components.*
import com.aibaby.theme.*

@Composable
fun PrenatalRecordsScreen(onBack: () -> Unit = {}, onAdd: () -> Unit = {}) {
    Box(Modifier.fillMaxSize().background(AIBabyColors.Background)) {
        Column(Modifier.fillMaxSize()) {
            StatusBar()
            // Header (design: detail-header)
            Row(Modifier.fillMaxWidth().padding(horizontal = 20.dp, vertical = 8.dp),
                verticalAlignment = Alignment.CenterVertically) {
                IconBtn("←") { onBack() }
                Spacer(Modifier.width(12.dp))
                Text("产检记录", style = AIBabyType.Title)
            }
            // Summary pills (design: pill + tag)
            Row(Modifier.padding(horizontal = 20.dp, vertical = 8.dp),
                horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                Text("共 3 条记录", fontSize = 12.sp, fontWeight = FontWeight.SemiBold,
                    color = AIBabyColors.Primary,
                    modifier = Modifier.background(AIBabyColors.Primary.copy(alpha = 0.12f), RoundedCornerShape(999.dp))
                        .padding(horizontal = 10.dp, vertical = 6.dp))
                Text("按时间倒序", fontSize = 12.sp, color = AIBabyColors.TextSecondary,
                    modifier = Modifier.background(AIBabyColors.Surface, RoundedCornerShape(999.dp))
                        .border(1.dp, AIBabyColors.Border, RoundedCornerShape(999.dp))
                        .padding(horizontal = 10.dp, vertical = 6.dp))
            }
            // Records list grouped by date (design: day-header + card with list-row)
            LazyColumn(Modifier.fillMaxSize().padding(horizontal = 20.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)) {
                // Today group
                item {
                    DayHeader("今天 · 5月15日")
                }
                item {
                    PrenatalRecordRow("第三次产检", "海军医院 · 妇产科", "05-15", "09:00")
                }
                // Earlier group
                item {
                    DayHeader("4月 · 更早")
                }
                item {
                    PrenatalRecordRow("第二次产检", "海军医院 · 妇产科", "04-10", "10:30")
                }
                item {
                    PrenatalRecordRow("第一次产检", "海军医院 · 妇产科", "03-01", "08:30")
                }
                item { Spacer(Modifier.height(80.dp)) }
            }
        }
        // FAB (design: fab-prenatal-records)
        Box(Modifier.align(Alignment.BottomEnd).padding(24.dp)
            .size(56.dp).background(AIBabyColors.Primary, RoundedCornerShape(50))
            .clickable { onAdd() }, contentAlignment = Alignment.Center) {
            Text("+", fontSize = 24.sp, fontWeight = FontWeight.SemiBold, color = Color.White)
        }
    }
}

@Composable
private fun DayHeader(text: String) {
    Row(Modifier.padding(vertical = 8.dp), verticalAlignment = Alignment.CenterVertically) {
        Box(Modifier.size(8.dp).background(AIBabyColors.Primary, RoundedCornerShape(1000.dp)))
        Spacer(Modifier.width(8.dp))
        Text(text, fontSize = 12.sp, color = AIBabyColors.TextSecondary, fontFamily = FontFamily.Monospace)
    }
}

@Composable
private fun PrenatalRecordRow(title: String, hospital: String, date: String, time: String) {
    Card(shape = AIBabyShape.Card,
        colors = CardDefaults.cardColors(containerColor = AIBabyColors.Surface),
        border = BorderStroke(1.dp, AIBabyColors.Border)) {
        Row(Modifier.fillMaxWidth().padding(16.dp), verticalAlignment = Alignment.CenterVertically) {
            Box(Modifier.size(40.dp).background(Color(0xFFC07080).copy(alpha = 0.15f), RoundedCornerShape(10.dp)),
                contentAlignment = Alignment.Center) {
                Text("🤰", fontSize = 18.sp)
            }
            Spacer(Modifier.width(12.dp))
            Column(Modifier.weight(1f)) {
                Text(title, fontSize = 14.sp, fontWeight = FontWeight.Medium)
                Text(hospital, fontSize = 12.sp, color = AIBabyColors.TextSecondary,
                    modifier = Modifier.padding(top = 2.dp))
            }
            Column(horizontalAlignment = Alignment.End) {
                Text(date, fontSize = 12.sp, color = AIBabyColors.TextSecondary)
                Text(time, fontSize = 11.sp, color = AIBabyColors.Primary, fontFamily = FontFamily.Monospace)
            }
        }
    }
}
