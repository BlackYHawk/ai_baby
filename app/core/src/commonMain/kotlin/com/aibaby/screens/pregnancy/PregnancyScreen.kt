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
import com.aibaby.screens.home.PregnancyHeroCard
import com.aibaby.theme.*

@Composable
fun PregnancyScreen(
    onBack: () -> Unit = {},
    onNavigateToCheckups: () -> Unit = {},
    onNavigateToFetalMovement: () -> Unit = {},
    onNavigateToUltrasounds: () -> Unit = {},
    onNavigateToPhotos: () -> Unit = {},
    onNavigateToReminders: () -> Unit = {}
) {
    Column(Modifier.fillMaxSize().background(AIBabyColors.Background)) {
        // Header
        Row(
            Modifier.fillMaxWidth().padding(start = 20.dp, end = 20.dp, top = 8.dp, bottom = 16.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.Top
        ) {
            Text("你好，晓晴", fontSize = 22.sp, fontWeight = FontWeight.SemiBold,
                fontFamily = FontFamily.Serif, letterSpacing = (-0.02).sp, color = AIBabyColors.TextPrimary)
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                IconBtn("🔔") { onNavigateToReminders() }
                IconBtn("⚙") { onBack() }
            }
        }

        LazyColumn(
            Modifier.fillMaxSize(),
            contentPadding = PaddingValues(bottom = 28.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            item {
                Box(Modifier.padding(horizontal = 20.dp)) {
                    PregnancyHeroCard("孕 28 周 + 3 天", "小豆苗正在健康成长中", 0.68f,
                        "预产期 2026年10月12日", "68%")
                }
            }
            item {
                Column(Modifier.padding(horizontal = 20.dp)) {
                    SectionTitle("孕期跟踪")
                    Spacer(Modifier.height(10.dp))
                    Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                        Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                            ModuleCard("🤰", "产检提醒", "第3次 · 明早9:00", AIBabyColors.Gold, Modifier.weight(1f), onNavigateToCheckups)
                            ModuleCard("⏱", "胎动计数", "孕28周后 · 每天20:00", AIBabyColors.Primary, Modifier.weight(1f), onNavigateToFetalMovement)
                        }
                        Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                            ModuleCard("📖", "健康资讯", "每日09:00更新", AIBabyColors.BlueText, Modifier.weight(1f), onNavigateToUltrasounds)
                            ModuleCard("📷", "孕期照片", "按周存档 · 28张", AIBabyColors.Gold, Modifier.weight(1f), onNavigateToPhotos)
                        }
                    }
                }
            }
            item {
                Column(Modifier.padding(horizontal = 20.dp)) {
                    SectionTitle("今日提醒")
                    Spacer(Modifier.height(10.dp))
                    SurfaceCard {
                        ReminderRow("⏰", AIBabyColors.AccentSoft, AIBabyColors.Primary,
                            "产检提醒", "第三次产检 · 明天 09:00", "明天", AIBabyColors.GoldSoft, AIBabyColors.Gold)
                        Spacer(Modifier.height(10.dp))
                        ReminderRow("🔔", AIBabyColors.BlueSoft, AIBabyColors.BlueText,
                            "胎动计数", "每天 20:00 提醒", "20:00", AIBabyColors.AccentSoft, AIBabyColors.Primary)
                    }
                }
            }
            item {
                Column(Modifier.padding(horizontal = 20.dp)) {
                    SectionTitle("为你推荐")
                    Spacer(Modifier.height(10.dp))
                    InfoCard("孕期护理", AIBabyColors.Primary,
                        "孕28周：进入孕晚期，这些变化是正常的",
                        "5月6日 · 阅读3min", "孕期护理",
                        onClick = {})
                }
            }
            item {
                Column(Modifier.padding(horizontal = 20.dp)) {
                    SectionTitle("孕期论坛")
                    Spacer(Modifier.height(10.dp))
                    InfoCard("互动社区", AIBabyColors.Pink,
                        "孕期交流区 · 姐妹们都在聊",
                        "1.2k帖子 · 3.8k回复", "孕期论坛",
                        gradientStart = Color(0x2DE91E63), gradientEnd = Color(0x0DE91E63),
                        tagBg = AIBabyColors.PinkSoft, tagFg = AIBabyColors.Pink, icon = "💬",
                        onClick = {})
                    Spacer(Modifier.height(10.dp))
                    ForumMiniPost("晴", AIBabyColors.Primary, "备孕小达人", "5分钟前",
                        "孕28周胎动好频繁，每天晚上都睡不好...") {}
                    Spacer(Modifier.height(8.dp))
                    ForumMiniPost("月", AIBabyColors.Pink, "小月月", "2小时前",
                        "孕吐严重吃什么？有没有缓解的办法？") {}
                }
            }
        }
    }
}
