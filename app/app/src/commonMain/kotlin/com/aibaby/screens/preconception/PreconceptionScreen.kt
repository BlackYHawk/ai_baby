package com.aibaby.screens.preconception

import androidx.compose.runtime.*
import com.tencent.kuikly.compose.foundation.*
import com.tencent.kuikly.compose.foundation.layout.*
import com.tencent.kuikly.compose.foundation.lazy.LazyColumn
import com.tencent.kuikly.compose.foundation.lazy.LazyRow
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

        Row(
            Modifier.fillMaxWidth().padding(start = 20.dp, end = 20.dp, top = 8.dp, bottom = 8.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.Top
        ) {
            Column {
                Text("备孕中", fontSize = 12.sp, color = AIBabyColors.TextSecondary)
                Text("你好，静宜", fontSize = 22.sp, fontWeight = FontWeight.SemiBold,
                    fontFamily = FontFamily.Serif, letterSpacing = (-0.02).sp,
                    color = AIBabyColors.TextPrimary)
            }
            IconBtn("⚙") { onBack() }
        }

        LazyColumn(
            Modifier.fillMaxSize(),
            contentPadding = PaddingValues(bottom = 28.dp)
        ) {
            // Cycle Hero
            item {
                Box(
                    Modifier
                        .padding(horizontal = 20.dp, vertical = 8.dp)
                        .background(
                            Brush.linearGradient(listOf(Color(0xFF4A8050), Color(0xFF6A9A70))),
                            RoundedCornerShape(18.dp)
                        )
                        .padding(20.dp)
                ) {
                    Column {
                        Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                            Column {
                                Text("第 14 天", fontSize = 32.sp, fontWeight = FontWeight.SemiBold,
                                    fontFamily = FontFamily.Serif, letterSpacing = (-0.02).sp,
                                    color = Color.White)
                                Text("月经周期第 · 排卵期", fontSize = 12.sp,
                                    color = Color.White.copy(alpha = 0.8f), modifier = Modifier.padding(top = 2.dp))
                            }
                            Column(horizontalAlignment = Alignment.End) {
                                Text("预计排卵日", fontSize = 12.sp, color = Color.White.copy(alpha = 0.8f))
                                Text("5月14日", fontSize = 13.sp, fontFamily = FontFamily.Monospace,
                                    fontWeight = FontWeight.SemiBold, color = Color.White)
                            }
                        }
                        Spacer(Modifier.height(12.dp))
                        ProgressBar(0.5f, Color.White.copy(alpha = 0.25f), Color.White)
                        Row(Modifier.fillMaxWidth().padding(top = 8.dp), horizontalArrangement = Arrangement.SpaceBetween) {
                            Text("月经期", fontSize = 11.sp, fontFamily = FontFamily.Monospace, color = Color.White.copy(alpha = 0.75f))
                            Text("排卵期 · 备孕黄金期", fontSize = 11.sp, fontFamily = FontFamily.Monospace, color = Color.White.copy(alpha = 0.75f))
                            Text("黄体期", fontSize = 11.sp, fontFamily = FontFamily.Monospace, color = Color.White.copy(alpha = 0.75f))
                        }
                    }
                }
            }

            // Quick actions
            item {
                Column(Modifier.padding(horizontal = 20.dp)) {
                    SectionTitle("备孕工具")
                    Spacer(Modifier.height(10.dp))
                    Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                        ModuleCard("📅", "排卵检测", "预测排卵日", Color(0xFF4A8050), Modifier.weight(1f), onNavigateToOvulation)
                        ModuleCard("🌡", "基础体温", "BBT曲线", Color(0xFF7BAAD4), Modifier.weight(1f), onNavigateToBBT)
                    }
                    Spacer(Modifier.height(8.dp))
                    Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                        ModuleCard("💕", "同房记录", "合理安排", Color(0xFFC07080), Modifier.weight(1f), onNavigateToIntimacy)
                        ModuleCard("🏥", "孕前检查", "清单管理", AIBabyColors.Gold, Modifier.weight(1f), onNavigateToCheckupPre)
                    }
                }
            }

            // Article cards
            item {
                Column(Modifier.padding(horizontal = 20.dp)) {
                    SectionTitle("备孕知识", rightLabel = "全部 →", onRightClick = onNavigateToArticles)
                    Spacer(Modifier.height(10.dp))
                    LazyRow(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                        item {
                            InfoCard(
                                category = "备孕必读", categoryColor = Color(0xFF4A8050),
                                title = "如何准确计算排卵日？掌握科学备孕时机",
                                date = "阅读 2,346", tag = "备孕必读",
                                gradientStart = Color(0x2D4A8050), gradientEnd = Color(0x0D4A8050),
                                tagBg = Color(0x224A8050), tagFg = Color(0xFF4A8050),
                                onClick = onNavigateToArticles
                            )
                        }
                        item {
                            InfoCard(
                                category = "实用技巧", categoryColor = AIBabyColors.Gold,
                                title = "基础体温曲线：这样测才准确",
                                date = "阅读 1,892", tag = "实用技巧",
                                gradientStart = Color(0x2DFF9800), gradientEnd = Color(0x0DFF9800),
                                tagBg = AIBabyColors.GoldSoft, tagFg = AIBabyColors.Gold,
                                onClick = onNavigateToArticles
                            )
                        }
                    }
                }
            }

            // Forum entry
            item {
                Column(Modifier.padding(horizontal = 20.dp, vertical = 8.dp)) {
                    SectionTitle("备孕论坛", rightLabel = "全部帖子 →", onRightClick = {})
                    Spacer(Modifier.height(10.dp))
                    ForumPostCard(
                        avatar = "晴", avatarBg = AIBabyColors.Primary,
                        userName = "备孕小达人", time = "5分钟前",
                        badge = "好孕分享",
                        title = "姐妹们，我备孕3个月终于好孕了！分享一下我的经验",
                        excerpt = "从备孕开始就用排卵试纸，每天固定时间测体温...",
                        likes = "♡ 328", replies = "💬 326回复", views = "👁 1.2k浏览",
                        onClick = {}
                    )
                    Spacer(Modifier.height(12.dp))
                    ForumPostCard(
                        avatar = "林", avatarBg = Color(0xFF7DA870),
                        userName = "林医生", time = "官方认证",
                        badge = "专家", badgeBg = Color(0x227DA870), badgeFg = Color(0xFF4A8050),
                        title = "【科普】备孕前检查，这些项目必须做！",
                        excerpt = "TORCH检查、血常规、尿常规、白带常规...",
                        likes = "♡ 2.1k", replies = "💬 89回复", views = "👁 5.6k浏览",
                        onClick = {}
                    )
                }
            }
        }
    }
}
