package com.aibaby.screens.baby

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
fun BabyGrowthScreen(
    onBack: () -> Unit = {},
    onNavigateToBabyDetail: (String) -> Unit = {},
    onNavigateToVaccines: () -> Unit = {},
    onNavigateToCheckups: () -> Unit = {}
) {
    var selectedChartTab by remember { mutableStateOf(0) }

    Column(Modifier.fillMaxSize().background(AIBabyColors.Background)) {
        // Header
        Row(Modifier.fillMaxWidth().padding(
            start = PlatformUtils.horizontalPadding(),
            end = PlatformUtils.endPadding() + PlatformUtils.headerEndPadding(),
            top = 8.dp,
            bottom = 16.dp
        ),
            horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.Top) {
            Column {
                Text("宝宝成长", fontSize = 11.sp, fontFamily = FontFamily.Monospace,
                    letterSpacing = 0.08.sp, color = AIBabyColors.TextSecondary,
                    modifier = Modifier.padding(bottom = 2.dp))
                Text("小豆苗", fontSize = 28.sp, fontWeight = FontWeight.SemiBold,
                    fontFamily = FontFamily.Serif, letterSpacing = (-0.02).sp,
                    lineHeight = 1.1.sp, color = AIBabyColors.TextPrimary)
            }
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                IconBtn("🔔") {}
                IconBtn("⚙") {}
            }
        }

        LazyColumn(Modifier.fillMaxSize(),
            contentPadding = PaddingValues(
                start = PlatformUtils.horizontalPadding(),
                end = PlatformUtils.endPadding(),
                bottom = 28.dp
            ),
            verticalArrangement = Arrangement.spacedBy(16.dp)) {
            // Baby profile card
            item {
                Card(modifier = Modifier.fillMaxWidth().clickable { onNavigateToBabyDetail("baby-1") },
                    shape = AIBabyShape.Card,
                    colors = CardDefaults.cardColors(containerColor = AIBabyColors.Surface),
                    border = BorderStroke(1.dp, AIBabyColors.Border)) {
                    Row(Modifier.padding(16.dp), verticalAlignment = Alignment.CenterVertically) {
                        Box(Modifier.size(52.dp).background(AIBabyColors.AccentSoft, RoundedCornerShape(50))
                            .border(1.dp, AIBabyColors.Border, RoundedCornerShape(50)),
                            contentAlignment = Alignment.Center) {
                            Text("苗", fontSize = 18.sp, fontFamily = FontFamily.Serif, color = AIBabyColors.Primary)
                        }
                        Spacer(Modifier.width(14.dp))
                        Column(Modifier.weight(1f)) {
                            Text("小豆苗", fontSize = 18.sp, fontWeight = FontWeight.SemiBold,
                                fontFamily = FontFamily.Serif, modifier = Modifier.padding(bottom = 3.dp))
                            Text("2026年1月15日 · 0岁3个月", fontSize = 12.sp,
                                fontFamily = FontFamily.Monospace, color = AIBabyColors.TextSecondary,
                                modifier = Modifier.padding(bottom = 6.dp))
                            Pill("头胎", PillStyle.Accent)
                        }
                        Text("›", fontSize = 18.sp, color = AIBabyColors.TextSecondary)
                    }
                }
            }
            // Stats row
            item {
                Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                    StatCard("58", "身高 cm", "正常", AIBabyColors.Primary, Modifier.weight(1f))
                    StatCard("5.8", "体重 kg", "正常", AIBabyColors.Primary, Modifier.weight(1f))
                    StatCard("38", "头围 cm", "偏低", Color(0xFFB08010), Modifier.weight(1f))
                }
            }
            // Growth chart
            item {
                Card(shape = AIBabyShape.Card,
                    colors = CardDefaults.cardColors(containerColor = AIBabyColors.Surface),
                    border = BorderStroke(1.dp, AIBabyColors.Border)) {
                    Column {
                        // Chart tabs
                        Row(Modifier.fillMaxWidth().border(1.dp, AIBabyColors.Border)) {
                            listOf("身高", "体重", "头围").forEachIndexed { i, label ->
                                val isActive = i == selectedChartTab
                                Box(Modifier.weight(1f).clickable { selectedChartTab = i }
                                    .padding(vertical = 10.dp),
                                    contentAlignment = Alignment.Center) {
                                    Text(label, fontSize = 13.sp,
                                        color = if (isActive) AIBabyColors.Primary else AIBabyColors.TextSecondary,
                                        fontWeight = if (isActive) FontWeight.SemiBold else FontWeight.Normal)
                                }
                            }
                        }
                        // Chart content
                        Column(Modifier.padding(14.dp, 16.dp)) {
                            Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                                Text("身高曲线", fontSize = 14.sp, fontWeight = FontWeight.SemiBold)
                                Text("近6个月", fontSize = 11.sp, fontFamily = FontFamily.Monospace, color = AIBabyColors.TextSecondary)
                            }
                            Spacer(Modifier.height(8.dp))
                            // Data point visualization matching design SVG
                            Column(Modifier.fillMaxWidth().height(100.dp)) {
                                // Grid lines
                                listOf(0.2f, 0.4f, 0.6f, 0.8f).forEach { offset ->
                                    Box(Modifier.fillMaxWidth().height(1.dp)
                                        .padding(top = (90.dp * offset))
                                        .background(AIBabyColors.Border))
                                }
                                // Data points and connecting line
                                val dataPoints = listOf(55f, 52f, 48f, 44f, 40f, 38f, 35f)
                                val maxPoint = dataPoints.max()
                                val minPoint = dataPoints.min()
                                val chartHeight = 80.dp
                                val pointSpacing = (300.dp / (dataPoints.size - 1))
                                Row(Modifier.fillMaxWidth().height(chartHeight),
                                    horizontalArrangement = Arrangement.SpaceBetween) {
                                    dataPoints.forEach { value ->
                                        val yOffset = ((value - minPoint) / (maxPoint - minPoint)) * chartHeight
                                        Box(Modifier.size(8.dp)
                                            .offset(y = yOffset)
                                            .background(AIBabyColors.Primary, RoundedCornerShape(4.dp)))
                                    }
                                }
                                // Labels
                                Row(Modifier.fillMaxWidth().padding(top = 4.dp),
                                    horizontalArrangement = Arrangement.SpaceBetween) {
                                    listOf("1月","2月","3月","4月","5月","6月","7月").forEach { label ->
                                        Text(label, fontSize = 9.sp, fontFamily = FontFamily.Monospace,
                                            color = AIBabyColors.TextSecondary)
                                    }
                                }
                            }
                            Spacer(Modifier.height(4.dp))
                            Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.End) {
                                Text("高于同龄 15%", fontSize = 11.sp, color = AIBabyColors.TextSecondary)
                            }
                        }
                    }
                }
            }
            // Record section
            item {
                Text("记录", fontSize = 17.sp, fontWeight = FontWeight.SemiBold,
                    fontFamily = FontFamily.Serif, modifier = Modifier.padding(bottom = 10.dp))
                Card(shape = AIBabyShape.Card,
                    colors = CardDefaults.cardColors(containerColor = AIBabyColors.Surface),
                    border = BorderStroke(1.dp, AIBabyColors.Border)) {
                    Column {
                        RecordRow("📊", "生长发育曲线", "身高、体重、头围记录", Color(0xFF4A8050)) {}
                        HorizontalDivider(color = AIBabyColors.Border)
                        RecordRow("💉", "疫苗接种记录", "已接种 4/12 剂 · 下次脊灰 6月", Color(0xFFC07080), onNavigateToVaccines)
                        HorizontalDivider(color = AIBabyColors.Border)
                        RecordRow("📖", "儿保检查记录", "下次体检 6月15日 · 4月龄", Color(0xFF4A85B0), onNavigateToCheckups)
                    }
                }
            }
            // Info section
            item {
                Text("育儿资讯", fontSize = 17.sp, fontWeight = FontWeight.SemiBold,
                    fontFamily = FontFamily.Serif, modifier = Modifier.padding(bottom = 10.dp))
                Card(shape = AIBabyShape.Card,
                    colors = CardDefaults.cardColors(containerColor = AIBabyColors.Surface),
                    border = BorderStroke(1.dp, AIBabyColors.Border)) {
                    Column {
                        Box(Modifier.fillMaxWidth().height(110.dp)
                            .background(Color(0xFFE8F0FA)), contentAlignment = Alignment.Center) {
                            Text("📖", fontSize = 36.sp, color = Color(0xFF4A85B0).copy(alpha = 0.5f))
                        }
                        Column(Modifier.padding(14.dp)) {
                            Text("科学育儿", fontSize = 10.sp, fontFamily = FontFamily.Monospace,
                                letterSpacing = 0.06.sp, color = Color(0xFF4A85B0),
                                modifier = Modifier.padding(bottom = 4.dp))
                            Text("4月龄宝宝发育特点与早教建议", fontSize = 14.sp, fontWeight = FontWeight.SemiBold,
                                lineHeight = 1.3.sp, modifier = Modifier.padding(bottom = 8.dp))
                            Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically) {
                                Text("5月7日 · 阅读4min", fontSize = 11.sp, fontFamily = FontFamily.Monospace, color = AIBabyColors.TextSecondary)
                                Pill("育儿资讯", PillStyle.Info)
                            }
                        }
                    }
                }
            }
            // Forum section
            item {
                Text("育儿论坛", fontSize = 17.sp, fontWeight = FontWeight.SemiBold,
                    fontFamily = FontFamily.Serif, modifier = Modifier.padding(bottom = 10.dp))
                Card(shape = AIBabyShape.Card,
                    colors = CardDefaults.cardColors(containerColor = AIBabyColors.Surface),
                    border = BorderStroke(1.dp, AIBabyColors.Border)) {
                    Column {
                        Box(Modifier.fillMaxWidth().height(110.dp)
                            .background(Color(0xFFF8F0E0)), contentAlignment = Alignment.Center) {
                            Text("💬", fontSize = 36.sp, color = Color(0xFFB08010).copy(alpha = 0.5f))
                        }
                        Column(Modifier.padding(14.dp)) {
                            Text("互动社区", fontSize = 10.sp, fontFamily = FontFamily.Monospace,
                                letterSpacing = 0.06.sp, color = Color(0xFFB08010),
                                modifier = Modifier.padding(bottom = 4.dp))
                            Text("育儿交流区 · 宝妈宝爸都在聊", fontSize = 14.sp, fontWeight = FontWeight.SemiBold,
                                lineHeight = 1.3.sp, modifier = Modifier.padding(bottom = 8.dp))
                            Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically) {
                                Text("2.3k帖子 · 5.1k回复", fontSize = 11.sp, fontFamily = FontFamily.Monospace, color = AIBabyColors.TextSecondary)
                                Pill("育儿论坛", PillStyle.Warning)
                            }
                        }
                    }
                }
            }
            item { Spacer(Modifier.height(28.dp)) }
        }
    }
}

@Composable
private fun StatCard(value: String, label: String, status: String, statusColor: Color, modifier: Modifier) {
    Card(modifier = modifier, shape = AIBabyShape.Card,
        colors = CardDefaults.cardColors(containerColor = AIBabyColors.Surface),
        border = BorderStroke(1.dp, AIBabyColors.Border)) {
        Column(Modifier.padding(clamp(12.dp, 14.dp, 14.dp)), horizontalAlignment = Alignment.CenterHorizontally) {
            Text(value, fontSize = 22.sp, fontWeight = FontWeight.SemiBold, letterSpacing = (-0.02).sp)
            Text(label, fontSize = 11.sp, fontFamily = FontFamily.Monospace, color = AIBabyColors.TextSecondary,
                modifier = Modifier.padding(top = 2.dp))
            Pill(status, if (statusColor == AIBabyColors.Primary) PillStyle.Accent else PillStyle.Warning)
        }
    }
}

@Composable
private fun RecordRow(icon: String, title: String, subtitle: String, iconBg: Color, onClick: () -> Unit) {
    Row(Modifier.fillMaxWidth().clickable { onClick() }.padding(12.dp, 16.dp),
        verticalAlignment = Alignment.CenterVertically) {
        Box(Modifier.size(40.dp).background(iconBg.copy(alpha = 0.15f), RoundedCornerShape(12.dp)),
            contentAlignment = Alignment.Center) { Text(icon, fontSize = 20.sp) }
        Spacer(Modifier.width(12.dp))
        Column(Modifier.weight(1f)) {
            Text(title, fontSize = 15.sp, fontWeight = FontWeight.Medium, lineHeight = 1.25.sp)
            Text(subtitle, fontSize = 12.sp, color = AIBabyColors.TextSecondary,
                lineHeight = 1.3.sp, modifier = Modifier.padding(top = 2.dp))
        }
        Text("›", fontSize = 16.sp, color = AIBabyColors.TextSecondary)
    }
}

private fun clamp(min: Dp, max: Dp, value: Dp): Dp = if (value < min) min else if (value > max) max else value
