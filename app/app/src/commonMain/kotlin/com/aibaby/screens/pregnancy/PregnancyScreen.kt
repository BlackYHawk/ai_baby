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
    Box(Modifier.fillMaxSize().background(AIBabyColors.Background)) {
        Column(Modifier.fillMaxSize()) {
            StatusBar()

            // ─── Header ───
            Row(
                Modifier.fillMaxWidth().padding(start = 20.dp, end = 20.dp, top = 8.dp, bottom = 16.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.Top
            ) {
                Column {
                    Text("星期四 · 5月7日", fontSize = 11.sp, fontFamily = FontFamily.Monospace,
                        letterSpacing = 0.08.sp, color = AIBabyColors.TextSecondary,
                        modifier = Modifier.padding(bottom = 2.dp))
                    Text("你好，晓晴", fontSize = 28.sp, fontWeight = FontWeight.SemiBold,
                        fontFamily = FontFamily.Serif, letterSpacing = (-0.02).sp,
                        lineHeight = 1.1.sp, color = AIBabyColors.TextPrimary)
                }
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    IconBtn("🔔") { onNavigateToReminders() }
                    IconBtn("⚙") {}
                }
            }

            LazyColumn(
                Modifier.fillMaxSize(),
                contentPadding = PaddingValues(start = 20.dp, end = 20.dp, bottom = 80.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                // ─── 孕期 Hero ───
                item {
                    Card(
                        shape = RoundedCornerShape(22.dp),
                        colors = CardDefaults.cardColors(containerColor = AIBabyColors.Primary)
                    ) {
                        Column(Modifier.padding(20.dp)) {
                            Text("孕 28 周 + 3 天", fontSize = 28.sp, fontWeight = FontWeight.SemiBold,
                                fontFamily = FontFamily.Serif, color = Color.White)
                            Text("小豆苗正在健康成长中", fontSize = 13.sp,
                                color = Color.White.copy(alpha = 0.85f),
                                modifier = Modifier.padding(top = 4.dp, bottom = 14.dp))
                            Box(Modifier.fillMaxWidth().height(6.dp)
                                .background(Color.White.copy(alpha = 0.25f), RoundedCornerShape(999.dp))) {
                                Box(Modifier.fillMaxHeight().fillMaxWidth(0.68f)
                                    .background(Color.White, RoundedCornerShape(999.dp)))
                            }
                            Row(Modifier.fillMaxWidth().padding(top = 8.dp),
                                horizontalArrangement = Arrangement.SpaceBetween) {
                                Text("预产期 2026年10月12日", fontSize = 12.sp,
                                    fontFamily = FontFamily.Monospace, color = Color.White.copy(alpha = 0.72f))
                                Text("68%", fontSize = 11.sp,
                                    fontFamily = FontFamily.Monospace, color = Color.White.copy(alpha = 0.72f))
                            }
                        }
                    }
                }

                // ─── 孕期跟踪模块 ───
                item {
                    Text("孕期跟踪", fontSize = 17.sp, fontWeight = FontWeight.SemiBold,
                        fontFamily = FontFamily.Serif, modifier = Modifier.padding(bottom = 10.dp))
                    Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                        Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                            ModuleCard("🤰", "产检提醒", "第3次 · 明早9:00", Color(0xFFC07080), Modifier.weight(1f), onNavigateToCheckups)
                            ModuleCard("⏰", "胎动计数", "孕28周后 · 每天20:00", AIBabyColors.Primary, Modifier.weight(1f), onNavigateToFetalMovement)
                        }
                        Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                            ModuleCard("📖", "健康资讯", "每日09:00更新", Color(0xFF4A85B0), Modifier.weight(1f) , {})
                            ModuleCard("📷", "孕期照片", "按周存档 · 28张", Color(0xFFB08010), Modifier.weight(1f), onNavigateToPhotos)
                        }
                    }
                }

                // ─── 今日提醒 ───
                item {
                    Text("今日提醒", fontSize = 17.sp, fontWeight = FontWeight.SemiBold,
                        fontFamily = FontFamily.Serif, modifier = Modifier.padding(bottom = 10.dp))
                    Card(shape = AIBabyShape.Card,
                        colors = CardDefaults.cardColors(containerColor = AIBabyColors.Surface),
                        border = BorderStroke(1.dp, AIBabyColors.Border)) {
                        Column(Modifier.padding(16.dp)) {
                            Row(Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
                                Box(Modifier.size(36.dp).background(AIBabyColors.Primary.copy(alpha = 0.15f), RoundedCornerShape(10.dp)),
                                    contentAlignment = Alignment.Center) { Text("⏰", fontSize = 16.sp) }
                                Spacer(Modifier.width(12.dp))
                                Column(Modifier.weight(1f)) {
                                    Text("产检提醒", fontSize = 14.sp, fontWeight = FontWeight.Medium)
                                    Text("第三次产检 · 明天 09:00", fontSize = 13.sp, color = AIBabyColors.TextSecondary)
                                }
                                Pill("明天", PillStyle.Warning)
                            }
                            Spacer(Modifier.height(8.dp))
                            Row(Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
                                Box(Modifier.size(36.dp).background(Color(0xFF4A85B0).copy(alpha = 0.15f), RoundedCornerShape(10.dp)),
                                    contentAlignment = Alignment.Center) { Text("🔔", fontSize = 16.sp) }
                                Spacer(Modifier.width(12.dp))
                                Column(Modifier.weight(1f)) {
                                    Text("胎动计数", fontSize = 14.sp, fontWeight = FontWeight.Medium)
                                    Text("每天 20:00 提醒", fontSize = 13.sp, color = AIBabyColors.TextSecondary)
                                }
                                Pill("20:00", PillStyle.Accent)
                            }
                        }
                    }
                }

                // ─── 为你推荐 ───
                item {
                    Text("为你推荐", fontSize = 17.sp, fontWeight = FontWeight.SemiBold,
                        fontFamily = FontFamily.Serif, modifier = Modifier.padding(bottom = 10.dp))
                    Card(shape = AIBabyShape.Card,
                        colors = CardDefaults.cardColors(containerColor = AIBabyColors.Surface),
                        border = BorderStroke(1.dp, AIBabyColors.Border)) {
                        Column {
                            Box(Modifier.fillMaxWidth().height(110.dp)
                                .background(AIBabyColors.AccentSoft), contentAlignment = Alignment.Center) {
                                Text("📖", fontSize = 36.sp, color = AIBabyColors.Primary.copy(alpha = 0.5f))
                            }
                            Column(Modifier.padding(14.dp)) {
                                Text("孕期护理", fontSize = 10.sp, fontFamily = FontFamily.Monospace,
                                    letterSpacing = 0.06.sp, color = AIBabyColors.Primary,
                                    modifier = Modifier.padding(bottom = 4.dp))
                                Text("孕28周：进入孕晚期，这些变化是正常的", fontSize = 14.sp, fontWeight = FontWeight.SemiBold,
                                    lineHeight = 1.3.sp, modifier = Modifier.padding(bottom = 8.dp))
                                Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween,
                                    verticalAlignment = Alignment.CenterVertically) {
                                    Text("5月6日 · 阅读3min", fontSize = 11.sp, fontFamily = FontFamily.Monospace, color = AIBabyColors.TextSecondary)
                                    Pill("孕期护理", PillStyle.Accent)
                                }
                            }
                        }
                    }
                }

                item { Spacer(Modifier.height(28.dp)) }
            }
        }

        // ─── FAB ───
        Box(Modifier.align(Alignment.BottomEnd).padding(20.dp, 28.dp)) {
            Box(Modifier.size(56.dp).background(AIBabyColors.Primary, RoundedCornerShape(1000.dp))
                .clickable { onNavigateToCheckups() }, contentAlignment = Alignment.Center) {
                Text("📖", fontSize = 22.sp, color = Color.White)
            }
        }
    }
}

@Composable
private fun ModuleCard(icon: String, title: String, subtitle: String, iconBg: Color, modifier: Modifier, onClick: () -> Unit) {
    Card(modifier = modifier.clickable { onClick() }, shape = AIBabyShape.Card,
        colors = CardDefaults.cardColors(containerColor = AIBabyColors.Surface),
        border = BorderStroke(1.dp, AIBabyColors.Border)) {
        Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
            Box(Modifier.size(44.dp).background(iconBg.copy(alpha = 0.15f), RoundedCornerShape(12.dp)),
                contentAlignment = Alignment.Center) { Text(icon, fontSize = 20.sp) }
            Text(title, fontSize = 13.sp, fontWeight = FontWeight.SemiBold)
            Text(subtitle, fontSize = 11.sp, fontFamily = FontFamily.Monospace, color = AIBabyColors.TextSecondary)
        }
    }
}
