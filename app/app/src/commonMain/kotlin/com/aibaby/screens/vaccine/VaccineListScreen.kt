package com.aibaby.screens.vaccine

import com.tencent.kuikly.compose.foundation.BorderStroke
import com.tencent.kuikly.compose.foundation.background
import com.tencent.kuikly.compose.foundation.clickable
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
fun VaccineListScreen(
    onBack: () -> Unit = {},
    onAddVaccine: () -> Unit = {}
) {
    Box(Modifier.fillMaxSize().background(AIBabyColors.Background)) {
        Column(Modifier.fillMaxSize()) {
            StatusBar()
            // Header (design: detail-header)
            Row(Modifier.fillMaxWidth().padding(horizontal = 20.dp, vertical = 8.dp),
                verticalAlignment = Alignment.CenterVertically) {
                IconBtn("←") { onBack() }
                Spacer(Modifier.width(12.dp))
                Text("疫苗接种记录", style = AIBabyType.Title)
            }
            // Progress summary (design: 接种进度 4/12 剂已完成)
            Row(Modifier.fillMaxWidth().padding(horizontal = 20.dp, vertical = 8.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically) {
                Text("接种进度", fontSize = 14.sp, fontWeight = FontWeight.SemiBold)
                Text("4/12 剂已完成", fontSize = 12.sp, color = AIBabyColors.TextSecondary,
                    fontFamily = FontFamily.Monospace)
            }
            // Vaccine timeline (design: vaccine-timeline)
            LazyColumn(Modifier.fillMaxSize().padding(horizontal = 20.dp),
                verticalArrangement = Arrangement.spacedBy(0.dp)) {
                item { VaccineTimelineItem("卡介苗 + 乙肝疫苗（第1剂）", "出生时", "2026年1月15日", true) }
                item { VaccineTimelineItem("乙肝疫苗（第2剂）", "1月龄", "2026年2月15日", true) }
                item { VaccineTimelineItem("脊灰疫苗（第1剂）", "2月龄", "2026年3月15日", true) }
                item { VaccineTimelineItem("百白破疫苗（第1剂） + 脊灰疫苗（第2剂）", "3月龄", "2026年4月15日", true) }
                item { VaccineTimelineItem("百白破疫苗（第2剂） + 脊灰疫苗（第3剂）", "4月龄", "2026年6月3日", false) }
                item { VaccineTimelineItem("百白破疫苗（第3剂） + 脊灰疫苗（第4剂）", "5月龄", "2026年7月待定", false) }
                item { Spacer(Modifier.height(80.dp)) }
            }
        }
        // FAB (design: fab-vaccine)
        Box(Modifier.align(Alignment.BottomEnd).padding(24.dp)
            .size(56.dp).background(AIBabyColors.Primary, RoundedCornerShape(50))
            .clickable { onAddVaccine() }, contentAlignment = Alignment.Center) {
            Text("+", fontSize = 24.sp, fontWeight = FontWeight.SemiBold, color = Color.White)
        }
    }
}

@Composable
private fun VaccineTimelineItem(name: String, stage: String, date: String, done: Boolean) {
    Row(Modifier.fillMaxWidth().padding(vertical = 8.dp)) {
        // Timeline dot and line
        Column(horizontalAlignment = Alignment.CenterHorizontally, modifier = Modifier.width(24.dp)) {
            Box(Modifier.size(12.dp).background(
                if (done) AIBabyColors.Primary else AIBabyColors.Border,
                RoundedCornerShape(1000.dp)
            ))
            Box(Modifier.width(2.dp).height(40.dp).background(AIBabyColors.Border))
        }
        Spacer(Modifier.width(12.dp))
        // Content
        Column(Modifier.weight(1f)) {
            Text(name, fontSize = 14.sp, fontWeight = FontWeight.Medium)
            Text(stage, fontSize = 12.sp, color = AIBabyColors.TextSecondary,
                modifier = Modifier.padding(top = 2.dp))
            Text(date, fontSize = 12.sp, color = AIBabyColors.TextSecondary,
                fontFamily = FontFamily.Monospace, modifier = Modifier.padding(top = 4.dp))
        }
    }
}
