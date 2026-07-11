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
import com.aibaby.utils.PlatformUtils

@Composable
fun PregnancyGuestScreen(
    onNavigateToLogin: () -> Unit = {},
    onBack: () -> Unit = {}
) {
    val hp = PlatformUtils.horizontalPadding()

    Column(Modifier.fillMaxSize().background(AIBabyColors.Background)) {
        StatusBar()

        // Header with back button + title
        Row(Modifier.fillMaxWidth().padding(start = hp, end = PlatformUtils.endPadding(), top = 8.dp, bottom = 16.dp),
            verticalAlignment = Alignment.CenterVertically) {
            Box(Modifier.size(36.dp).clickable(onClick = onBack),
                contentAlignment = Alignment.Center) {
                Text("←", fontSize = 20.sp, color = AIBabyColors.TextPrimary)
            }
            Spacer(Modifier.width(8.dp))
            Text("孕期跟踪", fontSize = 22.sp, fontWeight = FontWeight.SemiBold,
                color = AIBabyColors.TextPrimary)
        }

        // Scrollable content
        Column(Modifier.fillMaxSize().padding(start = hp, end = PlatformUtils.endPadding())) {

            // Hero card
            Card(modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(22.dp),
                colors = CardDefaults.cardColors(containerColor = AIBabyColors.Surface),
                border = BorderStroke(1.dp, AIBabyColors.Border)) {
                Column(Modifier.padding(28.dp, 24.dp), horizontalAlignment = Alignment.CenterHorizontally) {
                    Box(Modifier.size(64.dp).background(Color(0xFFFCE4EC), RoundedCornerShape(16.dp)),
                        contentAlignment = Alignment.Center) {
                        Text("📊", fontSize = 32.sp)
                    }
                    Spacer(Modifier.height(14.dp))
                    Text("孕期管家", fontSize = 26.sp, fontWeight = FontWeight.SemiBold,
                        fontFamily = FontFamily.Serif, color = Color(0xFFC2185B))
                    Spacer(Modifier.height(6.dp))
                    Text("孕周自动计算，产检提醒\n胎动记录，孕期全程陪伴",
                        fontSize = 13.sp, color = AIBabyColors.TextSecondary,
                        textAlign = TextAlign.Center, lineHeight = 1.4.sp,
                        modifier = Modifier.padding(bottom = 20.dp))
                    Button(onClick = onNavigateToLogin, modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(12.dp),
                        colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFE91E63))) {
                        Text("登录开启孕期之旅", fontSize = 15.sp, fontWeight = FontWeight.SemiBold)
                    }
                }
            }

            Spacer(Modifier.height(20.dp))

            // Section header
            Text("登录后可用功能", fontSize = 15.sp, fontWeight = FontWeight.SemiBold,
                color = AIBabyColors.TextPrimary)

            Spacer(Modifier.height(14.dp))

            // 2×2 feature grid
            Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                    GuestFeatureCard("📋", "产检记录", "产检时间、结果、医生",
                        Color(0xFFE91E63), Modifier.weight(1f))
                    GuestFeatureCard("👣", "胎动计数", "按时记录，自动统计",
                        Color(0xFFFF9800), Modifier.weight(1f))
                }
                Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                    GuestFeatureCard("📚", "孕期知识", "每周变化，专家指导",
                        Color(0xFF4CAF50), Modifier.weight(1f))
                    GuestFeatureCard("📸", "孕期相册", "记录孕期美好瞬间",
                        Color(0xFF2196F3), Modifier.weight(1f))
                }
            }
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