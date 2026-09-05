package com.aibaby.screens.guest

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
import com.tencent.kuikly.compose.ui.text.style.TextAlign
import com.tencent.kuikly.compose.ui.unit.*
import com.aibaby.components.*
import com.aibaby.theme.*
import com.aibaby.utils.PlatformUtils

@Composable
fun GuestScreen(
    onNavigateToLogin: () -> Unit = {},
    onNavigateToHome: () -> Unit = {},
    onBack: () -> Unit = {}
) {
    val hp = PlatformUtils.horizontalPadding()
    Column(Modifier.fillMaxSize().background(AIBabyColors.Background)) {
        LazyColumn(
            Modifier.fillMaxSize(),
            contentPadding = PaddingValues(bottom = 28.dp)
        ) {
            // Header
            item {
                Row(Modifier.fillMaxWidth().padding(start = hp, end = PlatformUtils.endPadding(), top = 8.dp, bottom = 16.dp),
                    verticalAlignment = Alignment.CenterVertically) {
                    Box(Modifier.size(36.dp).clickable(onClick = onBack),
                        contentAlignment = Alignment.Center) {
                        Text("←", fontSize = 20.sp, color = AIBabyColors.TextPrimary)
                    }
                    Spacer(Modifier.width(8.dp))
                    Text("孕妈伴侣", fontSize = 22.sp, fontWeight = FontWeight.SemiBold,
                        color = AIBabyColors.TextPrimary)
                }
            }

            // Hero
            item {
                Box(Modifier.padding(horizontal = 20.dp)) {
                    Card(
                        shape = RoundedCornerShape(22.dp),
                        colors = CardDefaults.cardColors(containerColor = AIBabyColors.Surface),
                        border = BorderStroke(1.dp, AIBabyColors.Border)
                    ) {
                        Column(
                            Modifier.padding(24.dp),
                            horizontalAlignment = Alignment.CenterHorizontally
                        ) {
                            Box(
                                Modifier.size(64.dp)
                                    .background(AIBabyColors.AccentSoft, RoundedCornerShape(16.dp)),
                                contentAlignment = Alignment.Center
                            ) {
                                Text("⏰", fontSize = 32.sp)
                            }
                            Text("孕妈伴侣", fontSize = 26.sp, fontWeight = FontWeight.SemiBold,
                                fontFamily = FontFamily.Serif, modifier = Modifier.padding(top = 14.dp),
                                color = AIBabyColors.TextPrimary)
                            Text(
                                "专业母婴健康管理，陪伴孕期每一天\n记录宝宝成长每一步",
                                fontSize = 13.sp, color = AIBabyColors.TextSecondary,
                                textAlign = TextAlign.Center,
                                modifier = Modifier.padding(top = 6.dp, bottom = 20.dp)
                            )
                            Button(
                                onClick = onNavigateToLogin,
                                modifier = Modifier.fillMaxWidth().height(48.dp),
                                shape = RoundedCornerShape(12.dp),
                                colors = ButtonDefaults.buttonColors(containerColor = AIBabyColors.Primary)
                            ) {
                                Text("手机号注册 / 登录", fontSize = 15.sp, fontWeight = FontWeight.SemiBold)
                            }
                        }
                    }
                }
            }

            // Features grid
            item {
                Column(
                    Modifier.padding(horizontal = 20.dp, vertical = 16.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                        GuestFeatureCard("📊", "孕期跟踪", "孕周自动算", AIBabyColors.Primary, Modifier.weight(1f))
                        GuestFeatureCard("👶", "宝宝成长", "发育曲线记录", Color(0xFFC07080), Modifier.weight(1f))
                    }
                    Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                        GuestFeatureCard("📖", "健康资讯", "每日更新推送", AIBabyColors.BlueText, Modifier.weight(1f))
                        GuestFeatureCard("🔔", "提醒管理", "产检/疫苗/儿保", AIBabyColors.Gold, Modifier.weight(1f))
                    }
                    Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.Center) {
                        GuestFeatureCard("🛡️", "备孕调理", "排卵追踪/孕前检查",
                            Color(0xFF4A8050), Modifier.fillMaxWidth(0.48f))
                    }
                }
            }
        }
    }
}

@Composable
private fun GuestFeatureCard(
    icon: String, title: String, desc: String,
    iconColor: Color, modifier: Modifier
) {
    Card(
        modifier = modifier,
        shape = RoundedCornerShape(14.dp),
        colors = CardDefaults.cardColors(containerColor = AIBabyColors.Surface),
        border = BorderStroke(1.dp, AIBabyColors.Border)
    ) {
        Column(
            Modifier.fillMaxWidth().padding(14.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Box(
                Modifier.size(40.dp).background(iconColor.copy(alpha = 0.14f), RoundedCornerShape(10.dp)),
                contentAlignment = Alignment.Center
            ) {
                Text(icon, fontSize = 20.sp)
            }
            Text(title, fontSize = 13.sp, fontWeight = FontWeight.SemiBold,
                color = AIBabyColors.TextPrimary, modifier = Modifier.padding(top = 8.dp))
            Text(desc, fontSize = 11.sp, color = AIBabyColors.TextSecondary,
                modifier = Modifier.padding(top = 2.dp))
        }
    }
}
