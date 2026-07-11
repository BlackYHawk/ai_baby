package com.aibaby.screens.reminders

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
import com.aibaby.utils.PlatformUtils

@Composable
fun RemindersScreen(onBack: () -> Unit = {}, onAddReminder: () -> Unit = {}) {
    Column(Modifier.fillMaxSize().background(AIBabyColors.Background)) {
        // Header
        Row(Modifier.fillMaxWidth().padding(
            start = PlatformUtils.horizontalPadding(),
            end = PlatformUtils.endPadding() + PlatformUtils.headerEndPadding(),
            top = 8.dp, bottom = 14.dp),
            verticalAlignment = Alignment.CenterVertically) {
            IconBtn("←") { onBack() }
            Spacer(Modifier.width(12.dp))
            Text("提醒管理", fontSize = 26.sp, fontWeight = FontWeight.SemiBold,
                fontFamily = FontFamily.Serif, letterSpacing = (-0.02).sp)
            Spacer(Modifier.weight(1f))
            IconBtn("+") { onAddReminder() }
        }

        LazyColumn(Modifier.fillMaxSize()
            .padding(start = PlatformUtils.horizontalPadding(), end = PlatformUtils.endPadding()),
            verticalArrangement = Arrangement.spacedBy(8.dp)) {
            // Today section
            item {
                Text("今天", fontSize = 12.sp, fontWeight = FontWeight.SemiBold,
                    color = AIBabyColors.TextSecondary, fontFamily = FontFamily.Monospace,
                    letterSpacing = 0.06.sp, modifier = Modifier.padding(bottom = 8.dp))
            }
            item {
                ReminderCard("⏰", "产检提醒", "第三次产检 · 海军医院",
                    Color(0xFFCF6A5F), AIBabyColors.Primary, "今天", PillStyle.Accent)
            }
            item {
                ReminderCard("📷", "内容推送", "每日健康资讯 · 已开启",
                    Color(0xFF4A85B0), Color(0xFF4A85B0), "09:00", null)
            }
            // This week section
            item {
                Text("本周", fontSize = 12.sp, fontWeight = FontWeight.SemiBold,
                    color = AIBabyColors.TextSecondary, fontFamily = FontFamily.Monospace,
                    letterSpacing = 0.06.sp, modifier = Modifier.padding(top = 12.dp, bottom = 8.dp))
            }
            item {
                ReminderCard("⏰", "产检提醒", "第三次产检 · 明天 09:00",
                    Color(0xFFCF6A5F), AIBabyColors.Primary, "明天", PillStyle.Warning)
            }
            item {
                ReminderCard("💉", "疫苗提醒", "脊灰疫苗第2剂 · 6月3日",
                    Color(0xFFD4A0C0), Color(0xFFB07098), "提前3天", null)
            }
            item {
                ReminderCard("📖", "儿保提醒", "4月龄体检 · 6月15日",
                    Color(0xFF4A85B0), Color(0xFF4A85B0), "提前3天", null)
            }
            item {
                ReminderCard("👶", "胎动计数", "孕28周后开启 · 每天 20:00",
                    Color(0xFFCF6A5F), AIBabyColors.Primary, "每天", null)
            }
            item { Spacer(Modifier.height(28.dp)) }
        }
    }
}

@Composable
private fun ReminderCard(icon: String, title: String, subtitle: String,
                          iconBg: Color, iconFg: Color, time: String, badgeStyle: PillStyle?) {
    Card(shape = AIBabyShape.Card,
        colors = CardDefaults.cardColors(containerColor = AIBabyColors.Surface),
        border = BorderStroke(1.dp, AIBabyColors.Border)) {
        Row(Modifier.padding(13.dp, 15.dp), verticalAlignment = Alignment.CenterVertically) {
            Box(Modifier.size(36.dp).background(iconBg.copy(alpha = 0.15f), RoundedCornerShape(10.dp)),
                contentAlignment = Alignment.Center) { Text(icon, fontSize = 16.sp) }
            Spacer(Modifier.width(12.dp))
            Column(Modifier.weight(1f)) {
                Text(title, fontSize = 14.sp, fontWeight = FontWeight.Medium)
                Text(subtitle, fontSize = 12.sp, color = AIBabyColors.TextSecondary,
                    modifier = Modifier.padding(top = 1.dp))
            }
            if (badgeStyle != null) {
                Pill(time, badgeStyle)
            } else {
                Text(time, fontSize = 11.sp, fontFamily = FontFamily.Monospace, color = AIBabyColors.TextSecondary)
            }
        }
    }
}
