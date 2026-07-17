package com.aibaby.screens.home

import androidx.compose.runtime.*
import com.tencent.kuikly.compose.foundation.*
import com.tencent.kuikly.compose.foundation.layout.*
import com.tencent.kuikly.compose.foundation.lazy.LazyColumn
import com.tencent.kuikly.compose.foundation.shape.RoundedCornerShape
import com.tencent.kuikly.compose.material3.*
import com.tencent.kuikly.compose.ui.*
import com.tencent.kuikly.compose.ui.graphics.Brush
import com.tencent.kuikly.compose.ui.graphics.Color
import com.tencent.kuikly.compose.ui.text.font.FontFamily
import com.tencent.kuikly.compose.ui.text.font.FontWeight
import com.tencent.kuikly.compose.ui.unit.*
import com.aibaby.components.*
import com.aibaby.theme.*

data class HomeNavigation(
    val onPregnancy: () -> Unit = {},
    val onBaby: () -> Unit = {},
    val onCheckups: () -> Unit = {},
    val onVaccines: () -> Unit = {},
    val onInfoFeed: () -> Unit = {},
    val onReminders: () -> Unit = {},
    val onBabyDetail: (String) -> Unit = {},
    val onNotifications: () -> Unit = {},
    val onSettings: () -> Unit = {},
    val onForum: () -> Unit = {},
    val onForumDetail: () -> Unit = {},
    val onKick: () -> Unit = {},
    val onPhotos: () -> Unit = {},
    val onArticleDetail: () -> Unit = {}
)

@Composable
fun HomeScreen(navigation: HomeNavigation = HomeNavigation()) {
    val currentDate by remember { mutableStateOf("星期四 · 5月7日") }

    Column(Modifier.fillMaxSize().background(AIBabyColors.Background)) {
        // Header
        Row(
            Modifier.fillMaxWidth().padding(start = 20.dp, end = 20.dp, top = 8.dp, bottom = 16.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.Top
        ) {
            Column {
                Text(currentDate, fontSize = 11.sp, fontFamily = FontFamily.Monospace,
                    letterSpacing = 0.08.sp, color = AIBabyColors.TextSecondary)
                Text("你好，晓晴", fontSize = 28.sp, fontWeight = FontWeight.SemiBold,
                    fontFamily = FontFamily.Serif, letterSpacing = (-0.02).sp,
                    color = AIBabyColors.TextPrimary)
            }
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                IconBtn("🔔") { navigation.onNotifications() }
                IconBtn("⚙") { navigation.onSettings() }
            }
        }

        LazyColumn(
            Modifier.fillMaxSize(),
            contentPadding = PaddingValues(bottom = 28.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            // Pregnancy hero card
            item(key = "hero") {
                Box(Modifier.padding(horizontal = 20.dp)) {
                    PregnancyHeroCard(
                        week = "孕 28 周 + 3 天",
                        subtitle = "小豆苗正在健康成长中",
                        progress = 0.68f,
                        dueDate = "预产期 2026年10月12日",
                        percent = "68%"
                    )
                }
            }

            // Module grid
            item(key = "modules") {
                Column(Modifier.padding(horizontal = 20.dp)) {
                    SectionTitle("孕期跟踪")
                    Spacer(Modifier.height(10.dp))
                    Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                        Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                            ModuleCard("🤰", "产检提醒", "第3次 · 明早9:00", AIBabyColors.Gold,
                                Modifier.weight(1f), navigation.onCheckups)
                            ModuleCard("⏱", "胎动计数", "孕28周后 · 每天20:00", AIBabyColors.Primary,
                                Modifier.weight(1f), navigation.onKick)
                        }
                        Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                            ModuleCard("📖", "健康资讯", "每日09:00更新", AIBabyColors.BlueText,
                                Modifier.weight(1f), navigation.onInfoFeed)
                            ModuleCard("📷", "孕期照片", "按周存档 · 28张", AIBabyColors.Gold,
                                Modifier.weight(1f), navigation.onPhotos)
                        }
                    }
                }
            }

            // Today reminders
            item(key = "reminders") {
                Column(Modifier.padding(horizontal = 20.dp)) {
                    SectionTitle("今日提醒")
                    Spacer(Modifier.height(10.dp))
                    SurfaceCard {
                        ReminderRow("⏰", AIBabyColors.AccentSoft, AIBabyColors.Primary,
                            "产检提醒", "第三次产检 · 明天 09:00", "明天",
                            AIBabyColors.GoldSoft, AIBabyColors.Gold)
                        Spacer(Modifier.height(10.dp))
                        ReminderRow("🔔", AIBabyColors.BlueSoft, AIBabyColors.BlueText,
                            "胎动计数", "每天 20:00 提醒", "20:00",
                            AIBabyColors.AccentSoft, AIBabyColors.Primary)
                    }
                }
            }

            // Article
            item(key = "article") {
                Column(Modifier.padding(horizontal = 20.dp)) {
                    SectionTitle("为你推荐")
                    Spacer(Modifier.height(10.dp))
                    InfoCard(
                        category = "孕期护理", categoryColor = AIBabyColors.Primary,
                        title = "孕28周：进入孕晚期，这些变化是正常的",
                        date = "5月6日 · 阅读 3min", tag = "孕期护理",
                        gradientStart = AIBabyColors.Primary.copy(alpha = 0.18f),
                        gradientEnd = AIBabyColors.Primary.copy(alpha = 0.05f),
                        icon = "📊", onClick = navigation.onArticleDetail
                    )
                }
            }

            // Forum
            item(key = "forum") {
                Column(Modifier.padding(horizontal = 20.dp)) {
                    SectionTitle("孕期论坛")
                    Spacer(Modifier.height(10.dp))
                    InfoCard(
                        category = "互动社区", categoryColor = AIBabyColors.Pink,
                        title = "孕期交流区 · 姐妹们都在聊",
                        date = "1.2k帖子 · 3.8k回复", tag = "孕期论坛",
                        gradientStart = Color(0x2DE91E63), gradientEnd = Color(0x0DE91E63),
                        tagBg = AIBabyColors.PinkSoft, tagFg = AIBabyColors.Pink,
                        icon = "💬", onClick = navigation.onForum
                    )
                    Spacer(Modifier.height(10.dp))
                    ForumMiniPost("晴", AIBabyColors.Primary, "备孕小达人", "5分钟前",
                        "孕28周胎动好频繁，每天晚上都睡不好...", navigation.onForumDetail)
                    Spacer(Modifier.height(8.dp))
                    ForumMiniPost("月", AIBabyColors.Pink, "小月月", "2小时前",
                        "孕吐严重吃什么？有没有缓解的办法？", navigation.onForumDetail)
                }
            }
        }
    }
}

@Composable
fun PregnancyHeroCard(
    week: String, subtitle: String, progress: Float,
    dueDate: String, percent: String
) {
    Card(
        shape = RoundedCornerShape(22.dp),
        colors = CardDefaults.cardColors(containerColor = AIBabyColors.SageSolid),
        border = BorderStroke(0.dp, Color.Transparent)
    ) {
        Column(Modifier.padding(20.dp)) {
            Text(week, fontSize = 48.sp, fontWeight = FontWeight.SemiBold,
                fontFamily = FontFamily.Serif, letterSpacing = (-0.03).sp,
                lineHeight = 52.sp, color = Color.White)
            Text(subtitle, fontSize = 13.sp, color = Color.White.copy(alpha = 0.8f),
                modifier = Modifier.padding(bottom = 16.dp))
            ProgressBar(progress, Color.White.copy(alpha = 0.25f), Color.White, 6)
            Row(Modifier.fillMaxWidth().padding(top = 8.dp),
                horizontalArrangement = Arrangement.SpaceBetween) {
                Text(dueDate, fontSize = 13.sp, color = Color.White.copy(alpha = 0.72f), fontFamily = FontFamily.Monospace)
                Text(percent, fontSize = 11.sp, color = Color.White.copy(alpha = 0.72f), fontFamily = FontFamily.Monospace)
            }
        }
    }
}
