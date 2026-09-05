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

@Composable
fun BabyGrowthScreen(
    onBack: () -> Unit = {},
    onNavigateToBabyDetail: (String) -> Unit = {},
    onNavigateToVaccines: () -> Unit = {},
    onNavigateToCheckups: () -> Unit = {}
) {
    Column(Modifier.fillMaxSize().background(AIBabyColors.Background)) {
        // Header with child selector
        Row(
            Modifier.fillMaxWidth().padding(start = 20.dp, end = 20.dp, top = 8.dp, bottom = 8.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column {
                Text("宝宝成长", fontSize = 12.sp, color = AIBabyColors.TextSecondary)
                Text("小豆苗", fontSize = 22.sp, fontWeight = FontWeight.SemiBold,
                    fontFamily = FontFamily.Serif, letterSpacing = (-0.02).sp,
                    color = AIBabyColors.TextPrimary)
            }
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                IconBtn("🔔") { }
                IconBtn("⚙") { onBack() }
            }
        }

        LazyColumn(
            Modifier.fillMaxSize(),
            contentPadding = PaddingValues(bottom = 28.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            // Child selector
            item {
                Row(
                    Modifier.padding(horizontal = 20.dp),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Tag("小豆苗 👧", active = true)
                    Tag("小豆芽 👦")
                }
            }

            // Baby profile card
            item {
                Box(Modifier.padding(horizontal = 20.dp)) {
                    Row(
                        Modifier.fillMaxWidth()
                            .background(AIBabyColors.Surface, RoundedCornerShape(14.dp))
                            .border(1.dp, AIBabyColors.Border, RoundedCornerShape(14.dp))
                            .padding(16.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        UserAvatar("苗", AIBabyColors.Primary, 40)
                        Spacer(Modifier.width(12.dp))
                        Column(Modifier.weight(1f)) {
                            Text("小豆苗", fontSize = 15.sp, fontWeight = FontWeight.SemiBold, color = AIBabyColors.TextPrimary)
                            Text("2026年1月15日 · 0岁3个月", fontSize = 11.sp, color = AIBabyColors.TextSecondary)
                            Badge("头胎", modifier = Modifier.padding(top = 4.dp))
                        }
                        Text("›", fontSize = 16.sp, color = AIBabyColors.TextSecondary)
                    }
                }
            }

            // Stats grid (3 cols)
            item {
                Row(
                    Modifier.padding(horizontal = 20.dp),
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    StatCard("58", "身高 cm", "正常", modifier = Modifier.weight(1f))
                    StatCard("5.8", "体重 kg", "正常", modifier = Modifier.weight(1f))
                    StatCard("38", "头围 cm", "偏低", tagBg = AIBabyColors.GoldSoft, tagFg = AIBabyColors.Gold, modifier = Modifier.weight(1f))
                }
            }

            // Growth chart tabs
            item {
                Column(Modifier.padding(horizontal = 20.dp)) {
                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        Tag("身高", active = true)
                        Tag("体重")
                        Tag("头围")
                    }
                    Spacer(Modifier.height(10.dp))
                    SurfaceCard {
                        Text("身高曲线", fontSize = 14.sp, fontWeight = FontWeight.SemiBold, color = AIBabyColors.TextPrimary)
                        Text("近6个月", fontSize = 11.sp, color = AIBabyColors.TextSecondary,
                            fontFamily = FontFamily.Monospace, modifier = Modifier.padding(bottom = 12.dp))
                        ProgressBar(0.78f, AIBabyColors.Border, AIBabyColors.Primary, 4)
                    }
                }
            }

            // Module grid
            item {
                Column(Modifier.padding(horizontal = 20.dp)) {
                    SectionTitle("宝宝工具")
                    Spacer(Modifier.height(10.dp))
                    Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                        ModuleCard("💉", "疫苗接种", "脊灰疫苗第2剂", AIBabyColors.BlueText, Modifier.weight(1f), onNavigateToVaccines)
                        ModuleCard("🏥", "儿保检查", "4月龄体检", AIBabyColors.Gold, Modifier.weight(1f), onNavigateToCheckups)
                    }
                }
            }

            // Forum mini
            item {
                Column(Modifier.padding(horizontal = 20.dp)) {
                    SectionTitle("育儿社区")
                    Spacer(Modifier.height(10.dp))
                    InfoCard("互动社区", AIBabyColors.Pink,
                        "育儿交流区 · 宝妈宝爸都在聊", "2.3k帖子 · 5.1k回复", "育儿论坛",
                        icon = "💬", onClick = {})
                    Spacer(Modifier.height(10.dp))
                    ForumMiniPost("豆", AIBabyColors.BlueText, "小豆苗妈", "10分钟前",
                        "宝宝4个月了，奶量突然下降是怎么回事？") {}
                    Spacer(Modifier.height(8.dp))
                    ForumMiniPost("阳", AIBabyColors.Gold, "阳阳爸", "1小时前",
                        "分享一下我家宝宝厌奶期的应对经验") {}
                }
            }
        }
    }
}
