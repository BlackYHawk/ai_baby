package com.aibaby.screens.home

import androidx.compose.runtime.*
import com.tencent.kuikly.compose.foundation.*
import com.tencent.kuikly.compose.foundation.layout.*
import com.tencent.kuikly.compose.foundation.lazy.LazyColumn
import com.tencent.kuikly.compose.foundation.shape.CircleShape
import com.tencent.kuikly.compose.foundation.shape.RoundedCornerShape
import com.tencent.kuikly.compose.material3.*
import com.tencent.kuikly.compose.ui.*
import com.tencent.kuikly.compose.ui.graphics.Brush
import com.tencent.kuikly.compose.ui.graphics.Color
import com.tencent.kuikly.compose.ui.text.font.FontFamily
import com.tencent.kuikly.compose.ui.text.font.FontWeight
import com.tencent.kuikly.compose.ui.text.style.TextOverflow
import com.tencent.kuikly.compose.ui.unit.*
import com.aibaby.components.*
import com.aibaby.theme.*
import com.aibaby.utils.PlatformUtils

// ═══════════════════════════════════════
// Navigation callbacks consolidated
// ═══════════════════════════════════════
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

// ═══════════════════════════════════════
// Color constants for home screen
// ═══════════════════════════════════════
private object HomeColors {
    val KickIconBg = Color(0xFF7BAAD4)
    val ForumAccent = Color(0xFFC07080)
    val ForumGradientStart = Color(0xFFF8E8F0)
    val ForumGradientEnd = Color(0xFFF0D0E0)
    val ArticleGradientStart = AIBabyColors.Primary.copy(alpha = 0.18f)
    val ArticleGradientEnd = AIBabyColors.Primary.copy(alpha = 0.05f)
    val BadgeYellow = Color(0xFFB08010)
}

@Composable
fun HomeScreen(
    navigation: HomeNavigation = HomeNavigation()
) {
    // Memoize current date string to avoid recomposition
    val currentDate by remember { mutableStateOf("星期四 · 5月7日") }

    Column(Modifier.fillMaxSize().background(AIBabyColors.Background)) {

        // ─── Header ───
        HeaderSection(
            date = currentDate,
            userName = "晓晴",
            onNotifications = navigation.onNotifications,
            onSettings = navigation.onSettings
        )

        // ─── Scrollable content ───
        LazyColumn(
            Modifier.fillMaxSize(),
            contentPadding = PaddingValues(bottom = 28.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            // ─── 孕期状态卡片 ───
            item(key = "pregnancy_status") {
                Box(Modifier.padding(horizontal = 20.dp)) {
                    PregnancyStatusCard()
                }
            }

            // ─── 孕期跟踪 (2x2 grid) ───
            item(key = "module_grid") {
                SectionBlock("孕期跟踪") {
                    ModuleGrid(
                        onCheckup = navigation.onCheckups,
                        onKick = navigation.onKick,
                        onInfo = navigation.onInfoFeed,
                        onPhotos = navigation.onPhotos
                    )
                }
            }

            // ─── 今日提醒 ───
            item(key = "today_reminders") {
                SectionBlock("今日提醒") {
                    TodayRemindersCard()
                }
            }

            // ─── 为你推荐 ───
            item(key = "recommended_article") {
                SectionBlock("为你推荐") {
                    RecommendedArticleCard(onClick = navigation.onArticleDetail)
                }
            }

            // ─── 孕期论坛 ───
            item(key = "forum_section") {
                SectionBlock("孕期论坛") {
                    ForumEntryCard(onClick = navigation.onForum)
                    Spacer(Modifier.height(10.dp))
                    ForumMiniPost(
                        avatar = "晴",
                        avatarBg = AIBabyColors.Primary,
                        name = "备孕小达人",
                        time = "5分钟前",
                        content = "孕28周胎动好频繁，每天晚上都睡不好...",
                        onClick = navigation.onForumDetail
                    )
                    Spacer(Modifier.height(8.dp))
                    ForumMiniPost(
                        avatar = "月",
                        avatarBg = HomeColors.ForumAccent,
                        name = "小月月",
                        time = "2小时前",
                        content = "孕吐严重吃什么？有没有缓解的办法？",
                        onClick = navigation.onForumDetail
                    )
                }
            }
        }
    }
}

// ═══════════════════════════════════════
// Header section with date and action buttons
// ═══════════════════════════════════════
@Composable
private fun HeaderSection(
    date: String,
    userName: String,
    onNotifications: () -> Unit,
    onSettings: () -> Unit
) {
    Row(
        Modifier.fillMaxWidth().padding(
            start = PlatformUtils.horizontalPadding(),
            end = PlatformUtils.endPadding() + PlatformUtils.headerEndPadding(),
            top = 8.dp,
            bottom = 16.dp
        ),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.Top
    ) {
        Column {
            Text(
                date,
                fontSize = 11.sp,
                fontFamily = FontFamily.Monospace,
                letterSpacing = 0.08.sp,
                color = AIBabyColors.TextSecondary,
                modifier = Modifier.padding(bottom = 2.dp)
            )
            Text(
                "你好，$userName",
                fontSize = 28.sp,
                fontWeight = FontWeight.SemiBold,
                fontFamily = FontFamily.Serif,
                letterSpacing = (-0.02).sp,
                lineHeight = 1.1.sp,
                color = AIBabyColors.TextPrimary
            )
        }
        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            IconBtn("🔔") { onNotifications() }
            IconBtn("⚙") { onSettings() }
        }
    }
}

// ═══════════════════════════════════════
// Section wrapper with title
// ═══════════════════════════════════════
@Composable
private fun SectionBlock(
    title: String,
    content: @Composable ColumnScope.() -> Unit
) {
    Column(Modifier.padding(
        start = PlatformUtils.horizontalPadding(),
        end = PlatformUtils.endPadding()
    )) {
        Text(
            title,
            fontSize = 17.sp,
            fontWeight = FontWeight.SemiBold,
            fontFamily = FontFamily.Serif,
            modifier = Modifier.padding(bottom = 10.dp)
        )
        content()
    }
}

// ═══════════════════════════════════════
// 孕期状态卡片 — accent bg, big week number
// ═══════════════════════════════════════
@Composable
private fun PregnancyStatusCard() {
    // Memoize static values
    val progress by remember { mutableFloatStateOf(0.68f) }
    val weekText by remember { mutableStateOf("孕 28 周 + 3 天") }
    val dueDate by remember { mutableStateOf("预产期 2026年10月12日") }
    val progressPercent by remember { mutableStateOf("68%") }

    Card(
        shape = RoundedCornerShape(22.dp),
        colors = CardDefaults.cardColors(containerColor = AIBabyColors.Primary),
        border = BorderStroke(0.dp, Color.Transparent)
    ) {
        Column(Modifier.padding(20.dp)) {
            // Big week number
            Text(
                weekText,
                fontSize = 48.sp,
                fontWeight = FontWeight.SemiBold,
                fontFamily = FontFamily.Serif,
                letterSpacing = (-0.03).sp,
                lineHeight = 1.sp,
                color = Color.White
            )
            // Subtitle
            Text(
                "小豆苗正在健康成长中",
                fontSize = 13.sp,
                color = Color.White.copy(alpha = 0.8f),
                modifier = Modifier.padding(bottom = 16.dp)
            )
            // Progress bar
            Box(
                Modifier.fillMaxWidth().height(6.dp)
                    .background(Color.White.copy(alpha = 0.25f), RoundedCornerShape(999.dp))
            ) {
                Box(
                    Modifier.fillMaxHeight().fillMaxWidth(progress)
                        .background(Color.White, RoundedCornerShape(999.dp))
                )
            }
            // Bottom row: due date + percentage
            Row(
                Modifier.fillMaxWidth().padding(top = 8.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    dueDate,
                    fontSize = 13.sp,
                    color = Color.White.copy(alpha = 0.72f),
                    fontFamily = FontFamily.Monospace
                )
                Text(
                    progressPercent,
                    fontSize = 11.sp,
                    color = Color.White.copy(alpha = 0.72f),
                    fontFamily = FontFamily.Monospace
                )
            }
        }
    }
}

// ═══════════════════════════════════════
// 模块入口 — 2x2 grid
// ═══════════════════════════════════════
@Composable
private fun ModuleGrid(
    onCheckup: () -> Unit,
    onKick: () -> Unit,
    onInfo: () -> Unit,
    onPhotos: () -> Unit
) {
    Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
        Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(10.dp)) {
            ModuleCard("🤰", "产检提醒", "第3次 · 明早9:00", HomeColors.BadgeYellow, Modifier.weight(1f), onCheckup)
            ModuleCard("⏱", "胎动计数", "孕28周后 · 每天20:00", AIBabyColors.Primary, Modifier.weight(1f), onKick)
        }
        Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(10.dp)) {
            ModuleCard("📖", "健康资讯", "每日09:00更新", Color(0xFF4A85B0), Modifier.weight(1f), onInfo)
            ModuleCard("📷", "孕期照片", "按周存档 · 28张", HomeColors.BadgeYellow, Modifier.weight(1f), onPhotos)
        }
    }
}

@Composable
private fun ModuleCard(
    icon: String,
    title: String,
    subtitle: String,
    iconBg: Color,
    modifier: Modifier,
    onClick: () -> Unit
) {
    Card(
        modifier = modifier.clickable { onClick() },
        shape = AIBabyShape.Card,
        colors = CardDefaults.cardColors(containerColor = AIBabyColors.Surface),
        border = BorderStroke(1.dp, AIBabyColors.Border)
    ) {
        Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
            Box(
                Modifier.size(44.dp).background(iconBg.copy(alpha = 0.15f), RoundedCornerShape(12.dp)),
                contentAlignment = Alignment.Center
            ) {
                Text(icon, fontSize = 20.sp)
            }
            Text(title, fontSize = 13.sp, fontWeight = FontWeight.SemiBold)
            Text(subtitle, fontSize = 11.sp, color = AIBabyColors.TextSecondary, fontFamily = FontFamily.Monospace)
        }
    }
}

// ═══════════════════════════════════════
// 今日提醒 — card with list rows
// ═══════════════════════════════════════
@Composable
private fun TodayRemindersCard() {
    Card(
        shape = AIBabyShape.Card,
        colors = CardDefaults.cardColors(containerColor = AIBabyColors.Surface),
        border = BorderStroke(1.dp, AIBabyColors.Border)
    ) {
        Column(Modifier.padding(16.dp)) {
            // Reminder 1: 产检提醒
            ReminderRow(
                icon = "⏰",
                iconBg = AIBabyColors.Primary.copy(alpha = 0.15f),
                title = "产检提醒",
                subtitle = "第三次产检 · 明天 09:00",
                badge = "明天",
                badgeBg = HomeColors.BadgeYellow.copy(alpha = 0.12f),
                badgeFg = HomeColors.BadgeYellow
            )
            Spacer(Modifier.height(10.dp))
            // Reminder 2: 胎动计数
            ReminderRow(
                icon = "🔔",
                iconBg = HomeColors.KickIconBg.copy(alpha = 0.15f),
                title = "胎动计数",
                subtitle = "每天 20:00 提醒",
                badge = "20:00",
                badgeBg = AIBabyColors.Primary.copy(alpha = 0.14f),
                badgeFg = AIBabyColors.Primary
            )
        }
    }
}

@Composable
private fun ReminderRow(
    icon: String,
    iconBg: Color,
    title: String,
    subtitle: String,
    badge: String,
    badgeBg: Color,
    badgeFg: Color
) {
    Row(Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
        Box(
            Modifier.size(34.dp).background(iconBg, RoundedCornerShape(9.dp)),
            contentAlignment = Alignment.Center
        ) { Text(icon, fontSize = 16.sp) }
        Spacer(Modifier.width(10.dp))
        Column(Modifier.weight(1f)) {
            Text(title, fontSize = 14.sp, fontWeight = FontWeight.Medium)
            Text(subtitle, fontSize = 12.sp, color = AIBabyColors.TextSecondary)
        }
        Badge(badge, badgeBg, badgeFg)
    }
}

@Composable
private fun Badge(text: String, bg: Color, fg: Color) {
    Text(
        text,
        fontSize = 10.sp,
        fontFamily = FontFamily.Monospace,
        color = fg,
        modifier = Modifier
            .background(bg, RoundedCornerShape(999.dp))
            .padding(horizontal = 8.dp, vertical = 3.dp)
    )
}

// ═══════════════════════════════════════
// 为你推荐 — article card
// ═══════════════════════════════════════
@Composable
private fun RecommendedArticleCard(onClick: () -> Unit) {
    Card(
        modifier = Modifier.fillMaxWidth().clickable { onClick() },
        shape = AIBabyShape.Card,
        colors = CardDefaults.cardColors(containerColor = AIBabyColors.Surface),
        border = BorderStroke(1.dp, AIBabyColors.Border)
    ) {
        Column {
            // Image placeholder
            Box(
                Modifier.fillMaxWidth().height(110.dp)
                    .background(
                        Brush.linearGradient(
                            listOf(HomeColors.ArticleGradientStart, HomeColors.ArticleGradientEnd)
                        )
                    ),
                contentAlignment = Alignment.Center
            ) {
                Text("📊", fontSize = 40.sp, color = AIBabyColors.Primary.copy(alpha = 0.5f))
            }
            // Body
            Column(Modifier.padding(14.dp)) {
                Text(
                    "孕期护理",
                    fontSize = 10.sp,
                    fontFamily = FontFamily.Monospace,
                    letterSpacing = 0.06.sp,
                    color = AIBabyColors.Primary,
                    modifier = Modifier.padding(bottom = 4.dp)
                )
                Text(
                    "孕28周：进入孕晚期，这些变化是正常的",
                    fontSize = 14.sp,
                    fontWeight = FontWeight.SemiBold,
                    lineHeight = 1.3.sp,
                    modifier = Modifier.padding(bottom = 4.dp)
                )
                Row(
                    Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        "5月6日 · 阅读3min",
                        fontSize = 11.sp,
                        color = AIBabyColors.TextSecondary,
                        fontFamily = FontFamily.Monospace
                    )
                    Text(
                        "孕期护理",
                        fontSize = 10.sp,
                        color = AIBabyColors.Primary,
                        modifier = Modifier
                            .background(AIBabyColors.Primary.copy(alpha = 0.1f), RoundedCornerShape(999.dp))
                            .padding(horizontal = 8.dp, vertical = 2.dp)
                    )
                }
            }
        }
    }
}

// ═══════════════════════════════════════
// 孕期论坛 — entry card
// ═══════════════════════════════════════
@Composable
private fun ForumEntryCard(onClick: () -> Unit) {
    Card(
        modifier = Modifier.fillMaxWidth().clickable { onClick() },
        shape = AIBabyShape.Card,
        colors = CardDefaults.cardColors(containerColor = AIBabyColors.Surface),
        border = BorderStroke(1.dp, AIBabyColors.Border)
    ) {
        Column {
            // Image placeholder
            Box(
                Modifier.fillMaxWidth().height(110.dp)
                    .background(Brush.linearGradient(listOf(HomeColors.ForumGradientStart, HomeColors.ForumGradientEnd))),
                contentAlignment = Alignment.Center
            ) {
                Text("💬", fontSize = 40.sp, color = AIBabyColors.Primary.copy(alpha = 0.5f))
            }
            // Body
            Column(Modifier.padding(14.dp)) {
                Text(
                    "互动社区",
                    fontSize = 10.sp,
                    fontFamily = FontFamily.Monospace,
                    letterSpacing = 0.06.sp,
                    color = HomeColors.ForumAccent,
                    modifier = Modifier.padding(bottom = 4.dp)
                )
                Text(
                    "孕期交流区 · 姐妹们都在聊",
                    fontSize = 14.sp,
                    fontWeight = FontWeight.SemiBold,
                    lineHeight = 1.3.sp,
                    modifier = Modifier.padding(bottom = 4.dp)
                )
                Row(
                    Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        "1.2k帖子 · 3.8k回复",
                        fontSize = 11.sp,
                        color = AIBabyColors.TextSecondary,
                        fontFamily = FontFamily.Monospace
                    )
                    Text(
                        "孕期论坛",
                        fontSize = 10.sp,
                        color = HomeColors.ForumAccent,
                        modifier = Modifier
                            .background(HomeColors.ForumAccent.copy(alpha = 0.12f), RoundedCornerShape(999.dp))
                            .padding(horizontal = 8.dp, vertical = 2.dp)
                    )
                }
            }
        }
    }
}

// ═══════════════════════════════════════
// Forum mini post row
// ═══════════════════════════════════════
@Composable
private fun ForumMiniPost(
    avatar: String,
    avatarBg: Color,
    name: String,
    time: String,
    content: String,
    onClick: () -> Unit
) {
    Card(
        modifier = Modifier.fillMaxWidth().clickable { onClick() },
        shape = RoundedCornerShape(10.dp),
        colors = CardDefaults.cardColors(containerColor = AIBabyColors.Surface),
        border = BorderStroke(1.dp, AIBabyColors.Border)
    ) {
        Column(Modifier.padding(horizontal = 14.dp, vertical = 10.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Box(
                    Modifier.size(22.dp).background(avatarBg, CircleShape),
                    contentAlignment = Alignment.Center
                ) {
                    Text(avatar, fontSize = 9.sp, fontWeight = FontWeight.SemiBold, color = Color.White)
                }
                Spacer(Modifier.width(8.dp))
                Text(name, fontSize = 11.sp, fontWeight = FontWeight.SemiBold)
                Spacer(Modifier.weight(1f))
                Text(time, fontSize = 9.sp, color = AIBabyColors.TextSecondary)
            }
            Text(
                content,
                fontSize = 12.sp,
                lineHeight = 1.4.sp,
                color = AIBabyColors.TextPrimary,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis,
                modifier = Modifier.padding(top = 4.dp)
            )
        }
    }
}
