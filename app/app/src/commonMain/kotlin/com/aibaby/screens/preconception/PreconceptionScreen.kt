package com.aibaby.screens.preconception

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
import com.aibaby.utils.PlatformUtils

@Composable
fun PreconceptionScreen(
    onBack: () -> Unit = {},
    onNavigateToOvulation: () -> Unit = {},
    onNavigateToBBT: () -> Unit = {},
    onNavigateToIntimacy: () -> Unit = {},
    onNavigateToCheckupPre: () -> Unit = {},
    onNavigateToArticles: () -> Unit = {}
) {
    Column(Modifier.fillMaxSize().background(AIBabyColors.Background)) {
        StatusBar()
        // Header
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
                    "备孕中",
                    fontSize = 11.sp,
                    fontFamily = FontFamily.Monospace,
                    letterSpacing = 0.08.sp,
                    color = AIBabyColors.TextSecondary,
                    modifier = Modifier.padding(bottom = 2.dp)
                )
                Text(
                    "你好，静宜",
                    fontSize = 28.sp,
                    fontWeight = FontWeight.SemiBold,
                    fontFamily = FontFamily.Serif,
                    letterSpacing = (-0.02).sp,
                    lineHeight = 1.1.sp,
                    color = AIBabyColors.TextPrimary
                )
            }
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                IconBtn("⚙") { onBack() }
            }
        }

        LazyColumn(
            Modifier.fillMaxSize(),
            contentPadding = PaddingValues(bottom = 28.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            // Cycle Hero
            item {
                Box(Modifier.padding(start = PlatformUtils.horizontalPadding(), end = PlatformUtils.endPadding())) {
                    CycleHeroCard()
                }
            }

            // Quick Actions - 备孕工具
            item {
                SectionBlock("备孕工具") {
                    ModuleGrid(
                        onOvulation = onNavigateToOvulation,
                        onBBT = onNavigateToBBT,
                        onCheckupPre = onNavigateToCheckupPre,
                        onIntimacy = onNavigateToIntimacy
                    )
                }
            }

            // Stats Row
            item {
                Box(Modifier.padding(start = PlatformUtils.horizontalPadding(), end = PlatformUtils.endPadding())) {
                    StatsRow()
                }
            }

            // Articles - 备孕知识
            item {
                SectionBlock("备孕知识") {
                    ArticleCard(onClick = onNavigateToArticles)
                }
            }

            // Forum Entry - 备孕论坛
            item {
                SectionBlock("备孕论坛") {
                    ForumEntryCard()
                }
            }
        }
    }
}

@Composable
private fun CycleHeroCard() {
    Card(
        shape = RoundedCornerShape(18.dp),
        colors = CardDefaults.cardColors(containerColor = Color.Transparent)
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .background(
                    Brush.linearGradient(
                        listOf(Color(0xFF4A8050), Color(0xFF6A9A70))
                    )
                )
                .padding(20.dp)
        ) {
            Column {
                Row(
                    Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Column {
                        Text(
                            "第 14 天",
                            fontSize = 32.sp,
                            fontWeight = FontWeight.SemiBold,
                            fontFamily = FontFamily.Serif,
                            letterSpacing = (-0.02).sp,
                            lineHeight = 1.sp,
                            color = Color.White
                        )
                        Text(
                            "月经周期第 · 排卵期",
                            fontSize = 12.sp,
                            color = Color.White.copy(alpha = 0.8f),
                            modifier = Modifier.padding(top = 2.dp)
                        )
                    }
                    Column(horizontalAlignment = Alignment.End) {
                        Text(
                            "预计排卵日",
                            fontSize = 12.sp,
                            color = Color.White.copy(alpha = 0.8f)
                        )
                        Text(
                            "5月14日",
                            fontSize = 13.sp,
                            fontWeight = FontWeight.SemiBold,
                            fontFamily = FontFamily.Monospace,
                            color = Color.White
                        )
                    }
                }
                Spacer(Modifier.height(12.dp))
                // Progress bar
                Box(
                    Modifier.fillMaxWidth().height(6.dp)
                        .background(Color.White.copy(alpha = 0.25f), RoundedCornerShape(999.dp))
                ) {
                    Box(
                        Modifier.fillMaxHeight().fillMaxWidth(0.5f)
                            .background(Color.White, RoundedCornerShape(999.dp))
                    )
                }
                Row(
                    Modifier.fillMaxWidth().padding(top = 8.dp),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Text("月经期", fontSize = 11.sp, color = Color.White.copy(alpha = 0.75f), fontFamily = FontFamily.Monospace)
                    Text("排卵期 · 备孕黄金期", fontSize = 11.sp, color = Color.White.copy(alpha = 0.75f), fontFamily = FontFamily.Monospace)
                    Text("黄体期", fontSize = 11.sp, color = Color.White.copy(alpha = 0.75f), fontFamily = FontFamily.Monospace)
                }
            }
        }
    }
}

@Composable
private fun ModuleGrid(
    onOvulation: () -> Unit,
    onBBT: () -> Unit,
    onCheckupPre: () -> Unit,
    onIntimacy: () -> Unit
) {
    Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
        Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(12.dp)) {
            ModuleCard(
                icon = "🛡",
                title = "排卵追踪",
                subtitle = "记录 / 预测",
                iconColor = Color(0xFF4A8050),
                modifier = Modifier.weight(1f),
                onClick = onOvulation
            )
            ModuleCard(
                icon = "🌡",
                title = "基础体温",
                subtitle = "持续监测 · 找规律",
                iconColor = Color(0xFFB08010),
                modifier = Modifier.weight(1f),
                onClick = onBBT
            )
        }
        Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(12.dp)) {
            ModuleCard(
                icon = "💓",
                title = "孕前检查",
                subtitle = "TORCH / 血常规",
                iconColor = Color(0xFF4A85B0),
                modifier = Modifier.weight(1f),
                onClick = onCheckupPre
            )
            ModuleCard(
                icon = "💕",
                title = "同房记录",
                subtitle = "抓住排卵黄金期",
                iconColor = Color(0xFFD4A0C0),
                modifier = Modifier.weight(1f),
                onClick = onIntimacy
            )
        }
    }
}

@Composable
private fun ModuleCard(
    icon: String,
    title: String,
    subtitle: String,
    iconColor: Color,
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
                Modifier.size(44.dp).background(iconColor.copy(alpha = 0.15f), RoundedCornerShape(12.dp)),
                contentAlignment = Alignment.Center
            ) {
                Text(icon, fontSize = 20.sp)
            }
            Text(title, fontSize = 13.sp, fontWeight = FontWeight.SemiBold)
            Text(subtitle, fontSize = 11.sp, color = AIBabyColors.TextSecondary, fontFamily = FontFamily.Monospace)
        }
    }
}

@Composable
private fun StatsRow() {
    Row(
        Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(10.dp)
    ) {
        StatCard("32", "备孕天数", Modifier.weight(1f))
        StatCard("2", "已排卵", Modifier.weight(1f))
        StatCard("0", "已同房", Modifier.weight(1f))
    }
}

@Composable
private fun StatCard(value: String, label: String, modifier: Modifier) {
    Card(
        modifier = modifier,
        shape = AIBabyShape.Card,
        colors = CardDefaults.cardColors(containerColor = AIBabyColors.Surface),
        border = BorderStroke(1.dp, AIBabyColors.Border)
    ) {
        Column(
            Modifier.padding(14.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                value,
                fontSize = 22.sp,
                fontWeight = FontWeight.SemiBold,
                letterSpacing = (-0.02).sp
            )
            Text(
                label,
                fontSize = 11.sp,
                fontFamily = FontFamily.Monospace,
                color = AIBabyColors.TextSecondary,
                modifier = Modifier.padding(top = 2.dp)
            )
        }
    }
}

@Composable
private fun ArticleCard(onClick: () -> Unit) {
    Card(
        modifier = Modifier.fillMaxWidth().clickable { onClick() },
        shape = AIBabyShape.Card,
        colors = CardDefaults.cardColors(containerColor = AIBabyColors.Surface),
        border = BorderStroke(1.dp, AIBabyColors.Border)
    ) {
        Column {
            Box(
                Modifier.fillMaxWidth().height(110.dp)
                    .background(
                        Brush.linearGradient(
                            listOf(Color(0xFFF0E8F8), Color(0xFFE8D8F0))
                        )
                    ),
                contentAlignment = Alignment.Center
            ) {
                Text("📊", fontSize = 40.sp, color = Color(0xFF9060C0).copy(alpha = 0.6f))
            }
            Column(Modifier.padding(14.dp)) {
                Text(
                    "备孕必读",
                    fontSize = 10.sp,
                    fontFamily = FontFamily.Monospace,
                    letterSpacing = 0.06.sp,
                    color = Color(0xFF9060C0),
                    modifier = Modifier.padding(bottom = 4.dp)
                )
                Text(
                    "排卵试纸怎么用？抓住受孕黄金24小时",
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
                        "阅读 2,341",
                        fontSize = 11.sp,
                        color = AIBabyColors.TextSecondary,
                        fontFamily = FontFamily.Monospace
                    )
                    Text(
                        "备孕必读",
                        fontSize = 10.sp,
                        color = Color(0xFF9060C0),
                        modifier = Modifier
                            .background(Color(0xFF9060C0).copy(alpha = 0.1f), RoundedCornerShape(999.dp))
                            .padding(horizontal = 8.dp, vertical = 2.dp)
                    )
                }
            }
        }
    }
}

@Composable
private fun ForumEntryCard() {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = AIBabyShape.Card,
        colors = CardDefaults.cardColors(containerColor = AIBabyColors.Surface),
        border = BorderStroke(1.dp, AIBabyColors.Border)
    ) {
        Column(Modifier.padding(14.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Box(
                    Modifier.size(44.dp).background(Color(0xFF9A7FD4).copy(alpha = 0.15f), RoundedCornerShape(12.dp)),
                    contentAlignment = Alignment.Center
                ) {
                    Text("💬", fontSize = 20.sp)
                }
                Spacer(Modifier.width(12.dp))
                Column(Modifier.weight(1f)) {
                    Text(
                        "姐妹们，我备孕3个月终于好孕了！",
                        fontSize = 13.sp,
                        fontWeight = FontWeight.SemiBold
                    )
                    Text(
                        "分享经验 · 326 回复",
                        fontSize = 11.sp,
                        color = AIBabyColors.TextSecondary,
                        modifier = Modifier.padding(top = 2.dp)
                    )
                }
            }
            Spacer(Modifier.height(10.dp))
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                Tag("#好孕分享")
                Tag("#排卵试纸")
                Tag("#备孕经验")
            }
        }
    }
}

@Composable
private fun Tag(text: String) {
    Text(
        text,
        fontSize = 11.sp,
        color = AIBabyColors.TextSecondary,
        modifier = Modifier
            .background(AIBabyColors.Surface, RoundedCornerShape(999.dp))
            .border(1.dp, AIBabyColors.Border, RoundedCornerShape(999.dp))
            .padding(horizontal = 12.dp, vertical = 8.dp)
    )
}

// ═══════════════════════════════════════
// Section wrapper with title
// ═══════════════════════════════════════
@Composable
private fun SectionBlock(
    title: String,
    content: @Composable ColumnScope.() -> Unit
) {
    Column(Modifier.padding(start = PlatformUtils.horizontalPadding(), end = PlatformUtils.endPadding())) {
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
