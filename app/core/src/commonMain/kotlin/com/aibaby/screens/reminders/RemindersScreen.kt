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

@Composable
fun RemindersScreen(
    onBack: () -> Unit = {},
    onAddReminder: () -> Unit = {}
) {
    Column(Modifier.fillMaxSize().background(AIBabyColors.Background)) {
        // Header
        Box(Modifier.fillMaxWidth().padding(start = 16.dp, end = 16.dp, top = 8.dp)) {
            BackBtn(onClick = onBack)
            Text("提醒管理", fontSize = 17.sp, fontWeight = FontWeight.SemiBold,
                color = AIBabyColors.TextPrimary,
                modifier = Modifier.align(Alignment.Center).padding(horizontal = 48.dp))
            Text("+", fontSize = 22.sp, color = AIBabyColors.TextPrimary,
                modifier = Modifier.align(Alignment.CenterEnd))
        }

        LazyColumn(
            Modifier.fillMaxSize().padding(top = 8.dp),
            contentPadding = PaddingValues(bottom = 28.dp)
        ) {
            // Today
            item {
                ReminderSection("今天") {
                    ReminderCard("⏰", "产检提醒", "第三次产检 · 海军医院",
                        AIBabyColors.AccentSoft, AIBabyColors.Primary, "今天",
                        AIBabyColors.AccentSoft, AIBabyColors.Primary)
                    ReminderCard("📱", "内容推送", "每日健康资讯 · 已开启",
                        AIBabyColors.BlueSoft, AIBabyColors.BlueText, "09:00")
                }
            }

            // This week
            item {
                ReminderSection("本周") {
                    ReminderCard("⏰", "产检提醒", "第三次产检 · 明天 09:00",
                        AIBabyColors.AccentSoft, AIBabyColors.Primary, "明天",
                        AIBabyColors.GoldSoft, AIBabyColors.Gold)
                    ReminderCard("💉", "疫苗提醒", "脊灰疫苗第2剂 · 6月3日",
                        Color(0x26D4A0C0), Color(0xFFB07098), "提前3天")
                    ReminderCard("🏥", "儿保提醒", "4月龄体检 · 6月15日",
                        AIBabyColors.BlueSoft, AIBabyColors.BlueText, "提前3天")
                    ReminderCard("⏱", "胎动计数", "孕28周后开启 · 每天 20:00",
                        AIBabyColors.AccentSoft, AIBabyColors.Primary, "每天")
                }
            }
        }
    }
}

@Composable
private fun ReminderSection(title: String, content: @Composable ColumnScope.() -> Unit) {
    Column(Modifier.padding(horizontal = 20.dp, vertical = 8.dp)) {
        Text(title, fontSize = 15.sp, fontWeight = FontWeight.SemiBold,
            color = AIBabyColors.TextPrimary, modifier = Modifier.padding(bottom = 10.dp))
        content()
    }
}

@Composable
private fun ReminderCard(
    icon: String, title: String, subtitle: String,
    iconBg: Color, iconFg: Color, badge: String,
    badgeBg: Color = AIBabyColors.AccentSoft, badgeFg: Color = AIBabyColors.Primary
) {
    Row(
        Modifier.fillMaxWidth()
            .background(AIBabyColors.Surface, RoundedCornerShape(14.dp))
            .border(1.dp, AIBabyColors.Border, RoundedCornerShape(14.dp))
            .padding(14.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Box(
            Modifier.size(36.dp)
                .background(iconBg, RoundedCornerShape(10.dp)),
            contentAlignment = Alignment.Center
        ) {
            Text(icon, fontSize = 17.sp)
        }
        Spacer(Modifier.width(12.dp))
        Column(Modifier.weight(1f)) {
            Text(title, fontSize = 14.sp, fontWeight = FontWeight.Medium, color = AIBabyColors.TextPrimary)
            Text(subtitle, fontSize = 12.sp, color = AIBabyColors.TextSecondary)
        }
        Badge(badge, badgeBg, badgeFg)
    }
}
