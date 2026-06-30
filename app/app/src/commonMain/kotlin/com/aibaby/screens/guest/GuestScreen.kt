package com.aibaby.screens.guest

import androidx.compose.runtime.*
import com.tencent.kuikly.compose.foundation.*
import com.tencent.kuikly.compose.foundation.layout.*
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

@Composable
fun GuestScreen(
    onNavigateToLogin: () -> Unit = {},
    onNavigateToHome: () -> Unit = {}
) {
    Column(Modifier.fillMaxSize().background(AIBabyColors.Background)) {
        StatusBar()
        // Header
        Row(Modifier.fillMaxWidth().padding(start = 20.dp, end = 20.dp, top = 8.dp, bottom = 16.dp),
            horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.Top) {
            Column {
                Text("欢迎使用", fontSize = 11.sp, fontFamily = FontFamily.Monospace,
                    letterSpacing = 0.08.sp, color = AIBabyColors.TextSecondary,
                    modifier = Modifier.padding(bottom = 2.dp))
                Text("孕妈伴侣", fontSize = 24.sp, fontWeight = FontWeight.SemiBold,
                    fontFamily = FontFamily.Serif, letterSpacing = (-0.02).sp,
                    lineHeight = 1.1.sp, color = AIBabyColors.TextPrimary)
            }
            Box(Modifier.size(36.dp).background(AIBabyColors.Primary, RoundedCornerShape(999.dp))
                .border(1.dp, AIBabyColors.Primary, RoundedCornerShape(999.dp)),
                contentAlignment = Alignment.Center) {
                Text("👤", fontSize = 16.sp, color = Color.White)
            }
        }
        // Hero card
        Card(modifier = Modifier.fillMaxWidth().padding(horizontal = 20.dp),
            shape = RoundedCornerShape(22.dp),
            colors = CardDefaults.cardColors(containerColor = AIBabyColors.Surface),
            border = BorderStroke(1.dp, AIBabyColors.Border)) {
            Column(Modifier.padding(28.dp, 24.dp), horizontalAlignment = Alignment.CenterHorizontally) {
                Box(Modifier.size(64.dp).background(AIBabyColors.AccentSoft, RoundedCornerShape(16.dp)),
                    contentAlignment = Alignment.Center) {
                    Text("⏰", fontSize = 32.sp)
                }
                Spacer(Modifier.height(14.dp))
                Text("孕妈伴侣", fontSize = 26.sp, fontWeight = FontWeight.SemiBold,
                    fontFamily = FontFamily.Serif, modifier = Modifier.padding(bottom = 6.dp))
                Text("专业母婴健康管理，陪伴孕期每一天\n记录宝宝成长每一步",
                    fontSize = 13.sp, color = AIBabyColors.TextSecondary,
                    textAlign = TextAlign.Center, lineHeight = 1.4.sp,
                    modifier = Modifier.padding(bottom = 20.dp))
                Button(onClick = onNavigateToLogin, modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(12.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = AIBabyColors.Primary)) {
                    Text("手机号注册 / 登录", fontSize = 15.sp, fontWeight = FontWeight.SemiBold,
                        modifier = Modifier.padding(vertical = 2.dp))
                }
            }
        }
        Spacer(Modifier.height(24.dp))
        // Feature grid
        Column(Modifier.padding(horizontal = 20.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
            Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                GuestFeature("🤰", "孕期跟踪", "孕周自动算", Color(0xFFC07080), Modifier.weight(1f))
                GuestFeature("👶", "宝宝成长", "发育曲线记录", AIBabyColors.Primary, Modifier.weight(1f))
            }
            Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                GuestFeature("📖", "健康资讯", "每日更新推送", Color(0xFF4A85B0), Modifier.weight(1f))
                GuestFeature("🔔", "提醒管理", "产检/疫苗/儿保", Color(0xFFB08010), Modifier.weight(1f))
            }
            Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                GuestFeature("🛡", "备孕调理", "排卵追踪/孕前检查", Color(0xFF4A8050), Modifier.weight(1f))
                Spacer(Modifier.weight(1f))
            }
        }
    }
}

@Composable
private fun GuestFeature(icon: String, title: String, desc: String, iconBg: Color, modifier: Modifier) {
    Card(modifier = modifier, shape = RoundedCornerShape(14.dp),
        colors = CardDefaults.cardColors(containerColor = AIBabyColors.Surface),
        border = BorderStroke(1.dp, AIBabyColors.Border)) {
        Column(Modifier.padding(14.dp), horizontalAlignment = Alignment.CenterHorizontally) {
            Box(Modifier.size(40.dp).background(iconBg.copy(alpha = 0.14f), RoundedCornerShape(10.dp)),
                contentAlignment = Alignment.Center) { Text(icon, fontSize = 20.sp) }
            Spacer(Modifier.height(8.dp))
            Text(title, fontSize = 13.sp, fontWeight = FontWeight.SemiBold)
            Text(desc, fontSize = 11.sp, color = AIBabyColors.TextSecondary)
        }
    }
}
