package com.aibaby.screens.pregnancy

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
fun KickRecordsScreen(onBack: () -> Unit = {}) {
    Column(Modifier.fillMaxSize().background(AIBabyColors.Background)) {
        StatusBar()
        // Header (design: detail-header)
        Row(Modifier.fillMaxWidth().padding(horizontal = 20.dp, vertical = 8.dp),
            verticalAlignment = Alignment.CenterVertically) {
            IconBtn("←") { onBack() }
            Spacer(Modifier.width(12.dp))
            Text("胎动记录", style = AIBabyType.Title)
        }
        // Summary pills (design: pill + tag)
        Row(Modifier.padding(horizontal = 20.dp, vertical = 8.dp),
            horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            Text("共 7 天记录", fontSize = 12.sp, fontWeight = FontWeight.SemiBold,
                color = AIBabyColors.Primary,
                modifier = Modifier.background(AIBabyColors.Primary.copy(alpha = 0.12f), RoundedCornerShape(999.dp))
                    .padding(horizontal = 10.dp, vertical = 6.dp))
            Text("按日期倒序", fontSize = 12.sp, color = AIBabyColors.TextSecondary,
                modifier = Modifier.background(AIBabyColors.Surface, RoundedCornerShape(999.dp))
                    .border(1.dp, AIBabyColors.Border, RoundedCornerShape(999.dp))
                    .padding(horizontal = 10.dp, vertical = 6.dp))
        }
        // Records list grouped by date (design: day-header + card with list-row)
        LazyColumn(Modifier.fillMaxSize().padding(horizontal = 20.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)) {
            // Today group
            item { KickDayHeader("今天 · 5月8日") }
            item { KickRecordRow("05月08日", "今日已记录", 8, true) }
            // Yesterday group
            item { KickDayHeader("昨天") }
            item { KickRecordRow("05月07日", "活跃", 12, false) }
            // Earlier group
            item { KickDayHeader("更早") }
            item { KickRecordRow("05月06日", "正常", 10, false) }
            item { KickRecordRow("05月05日", "正常", 9, false) }
            item { KickRecordRow("05月04日", "偏少", 6, false) }
            item { KickRecordRow("05月03日", "正常", 11, false) }
            item { KickRecordRow("05月02日", "正常", 8, false) }
            item { Spacer(Modifier.height(28.dp)) }
        }
    }
}

@Composable
private fun KickDayHeader(text: String) {
    Row(Modifier.padding(vertical = 8.dp), verticalAlignment = Alignment.CenterVertically) {
        Box(Modifier.size(8.dp).background(AIBabyColors.Primary, RoundedCornerShape(1000.dp)))
        Spacer(Modifier.width(8.dp))
        Text(text, fontSize = 12.sp, color = AIBabyColors.TextSecondary, fontFamily = FontFamily.Monospace)
    }
}

@Composable
private fun KickRecordRow(date: String, status: String, count: Int, isHighlight: Boolean) {
    Card(shape = AIBabyShape.Card,
        colors = CardDefaults.cardColors(containerColor = AIBabyColors.Surface),
        border = BorderStroke(1.dp, AIBabyColors.Border)) {
        Row(Modifier.fillMaxWidth().padding(16.dp), verticalAlignment = Alignment.CenterVertically) {
            Box(Modifier.size(40.dp).background(Color(0xFF7BAAD4).copy(alpha = 0.15f), RoundedCornerShape(10.dp)),
                contentAlignment = Alignment.Center) {
                Text("⏱", fontSize = 18.sp)
            }
            Spacer(Modifier.width(12.dp))
            Column(Modifier.weight(1f)) {
                Text(date, fontSize = 14.sp, fontWeight = FontWeight.Medium)
                Text(status, fontSize = 12.sp, color = AIBabyColors.TextSecondary,
                    modifier = Modifier.padding(top = 2.dp))
            }
            Column(horizontalAlignment = Alignment.End) {
                Text("$count", fontSize = 18.sp, fontWeight = FontWeight.SemiBold,
                    color = if (isHighlight) AIBabyColors.Primary else AIBabyColors.TextPrimary)
                Text("次", fontSize = 11.sp, color = AIBabyColors.TextSecondary, fontFamily = FontFamily.Monospace)
            }
        }
    }
}
