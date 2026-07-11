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
    onNavigateToPregnancyGuest: () -> Unit = {},
    onNavigateToBabyGuest: () -> Unit = {},
    onNavigateToPreconceptionGuest: () -> Unit = {},
    onNavigateToInfo: () -> Unit = {},
    onNavigateToReminders: () -> Unit = {}
) {
    val hp = PlatformUtils.horizontalPadding()

    Column(Modifier.fillMaxSize().background(AIBabyColors.Background)) {
        StatusBar()

        // Scrollable content
        LazyColumn(Modifier.fillMaxSize(),
            contentPadding = PaddingValues(start = hp, end = PlatformUtils.endPadding(), bottom = 28.dp)) {

            // Header
            item {
                Column(Modifier.fillMaxWidth().padding(top = 8.dp, bottom = 16.dp)) {
                    Text("欢迎使用", fontSize = 11.sp, fontFamily = FontFamily.Monospace,
                        letterSpacing = 0.08.sp, color = AIBabyColors.TextSecondary,
                        modifier = Modifier.padding(bottom = 2.dp))
                    Text("孕妈伴侣", fontSize = 24.sp, fontWeight = FontWeight.SemiBold,
                        fontFamily = FontFamily.Serif, letterSpacing = (-0.02).sp,
                        lineHeight = 1.1.sp, color = AIBabyColors.TextPrimary)
                }
            }

            // Hero card matching design: guest-hero
            item {
                Card(modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(22.dp),
                    colors = CardDefaults.cardColors(containerColor = AIBabyColors.Surface),
                    border = BorderStroke(1.dp, AIBabyColors.Border)) {
                    Column(Modifier.padding(start = 28.dp, top = 24.dp, end = 28.dp, bottom = 24.dp),
                        horizontalAlignment = Alignment.CenterHorizontally) {
                        Box(Modifier.size(64.dp).background(AIBabyColors.AccentSoft, RoundedCornerShape(16.dp)),
                            contentAlignment = Alignment.Center) {
                            Text("⏰", fontSize = 32.sp)
                        }
                        Spacer(Modifier.height(14.dp))
                        Text("孕妈伴侣", fontSize = 26.sp, fontWeight = FontWeight.SemiBold,
                            fontFamily = FontFamily.Serif)
                        Spacer(Modifier.height(6.dp))
                        Text("专业母婴健康管理，陪伴孕期每一天\n记录宝宝成长每一步",
                            fontSize = 13.sp, color = AIBabyColors.TextSecondary,
                            textAlign = TextAlign.Center, lineHeight = 1.4.sp,
                            modifier = Modifier.padding(bottom = 20.dp))
                        Button(onClick = onNavigateToLogin, modifier = Modifier.fillMaxWidth(),
                            shape = RoundedCornerShape(12.dp),
                            colors = ButtonDefaults.buttonColors(containerColor = AIBabyColors.Primary)) {
                            Text("手机号注册 / 登录", fontSize = 15.sp, fontWeight = FontWeight.SemiBold)
                        }
                    }
                }
            }

            item { Spacer(Modifier.height(16.dp)) }

            // 5-feature grid matching design: guest-features
            item {
                Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                    // Row 1: 孕期跟踪 + 宝宝成长
                    Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                        GuestFeatureCard("📊", "孕期跟踪", "孕周自动算",
                            AIBabyColors.Primary, Modifier.weight(1f),
                            onClick = onNavigateToPregnancyGuest)
                        GuestFeatureCard("👶", "宝宝成长", "发育曲线记录",
                            Color(0xFFC07080), Modifier.weight(1f),
                            onClick = onNavigateToBabyGuest)
                    }
                    // Row 2: 健康资讯 + 提醒管理
                    Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                        GuestFeatureCard("📖", "健康资讯", "每日更新推送",
                            Color(0xFF4A85B0), Modifier.weight(1f),
                            onClick = onNavigateToInfo)
                        GuestFeatureCard("🔔", "提醒管理", "产检/疫苗/儿保",
                            Color(0xFFB08010), Modifier.weight(1f),
                            onClick = onNavigateToReminders)
                    }
                    // Row 3: 备孕调理 (centered)
                    Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.Center) {
                        GuestFeatureCard("🛡️", "备孕调理", "排卵追踪/孕前检查",
                            Color(0xFF4A8050), Modifier.fillMaxWidth(0.48f),
                            onClick = onNavigateToPreconceptionGuest)
                    }
                }
            }
        }
    }
}

@Composable
private fun GuestFeatureCard(
    icon: String, title: String, desc: String, iconColor: Color,
    modifier: Modifier, onClick: () -> Unit = {}
) {
    Card(modifier = modifier.clickable { onClick() }, shape = RoundedCornerShape(14.dp),
        colors = CardDefaults.cardColors(containerColor = AIBabyColors.Surface),
        border = BorderStroke(1.dp, AIBabyColors.Border)) {
        Column(Modifier.fillMaxWidth().padding(14.dp), horizontalAlignment = Alignment.CenterHorizontally) {
            Box(Modifier.size(40.dp).background(iconColor.copy(alpha = 0.14f), RoundedCornerShape(10.dp)),
                contentAlignment = Alignment.Center) { Text(icon, fontSize = 20.sp) }
            Spacer(Modifier.height(8.dp))
            Text(title, fontSize = 13.sp, fontWeight = FontWeight.SemiBold)
            Spacer(Modifier.height(3.dp))
            Text(desc, fontSize = 11.sp, color = AIBabyColors.TextSecondary)
        }
    }
}

@Composable
private fun GuestFeatureCard(icon: String, title: String, desc: String, iconColor: Color, modifier: Modifier) {
    Card(modifier = modifier, shape = RoundedCornerShape(14.dp),
        colors = CardDefaults.cardColors(containerColor = AIBabyColors.Surface),
        border = BorderStroke(1.dp, AIBabyColors.Border)) {
        Column(Modifier.fillMaxWidth().padding(14.dp), horizontalAlignment = Alignment.CenterHorizontally) {
            Box(Modifier.size(40.dp).background(iconColor.copy(alpha = 0.14f), RoundedCornerShape(10.dp)),
                contentAlignment = Alignment.Center) { Text(icon, fontSize = 20.sp) }
            Spacer(Modifier.height(8.dp))
            Text(title, fontSize = 13.sp, fontWeight = FontWeight.SemiBold)
            Spacer(Modifier.height(3.dp))
            Text(desc, fontSize = 11.sp, color = AIBabyColors.TextSecondary)
        }
    }
}
