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

private val GreenPrimary = Color(0xFF4CAF50)
private val GreenDark = Color(0xFF2E7D32)
private val GreenSoft = Color(0xFFE8F5E9)
private val Orange = Color(0xFFFF9800)
private val Pink = Color(0xFFE91E63)
private val Blue = Color(0xFF2196F3)

@Composable
fun PreconceptionGuestScreen(
    onNavigateToLogin: () -> Unit = {},
    onBack: () -> Unit = {}
) {
    val hp = PlatformUtils.horizontalPadding()

    Column(Modifier.fillMaxSize().background(AIBabyColors.Background)) {
        StatusBar()

        // Header: back button + title
        Row(
            Modifier
                .fillMaxWidth()
                .padding(start = hp, end = PlatformUtils.endPadding(), top = 8.dp, bottom = 16.dp),
            horizontalArrangement = Arrangement.Start,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                "←",
                fontSize = 20.sp,
                color = AIBabyColors.TextPrimary,
                modifier = Modifier
                    .clickable { onBack() }
                    .padding(end = 12.dp)
            )
            Text(
                "备孕调理",
                fontSize = 22.sp,
                fontWeight = FontWeight.SemiBold,
                fontFamily = FontFamily.Serif,
                color = AIBabyColors.TextPrimary
            )
        }

        // Hero card
        Box(Modifier.padding(horizontal = hp)) {
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(22.dp),
                colors = CardDefaults.cardColors(containerColor = AIBabyColors.Surface),
                border = BorderStroke(1.dp, AIBabyColors.Border)
            ) {
                Column(
                    Modifier.padding(start = 28.dp, end = 28.dp, top = 24.dp, bottom = 24.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Box(
                        Modifier.size(64.dp).background(GreenSoft, RoundedCornerShape(16.dp)),
                        contentAlignment = Alignment.Center
                    ) {
                        Text("🛡️", fontSize = 32.sp)
                    }
                    Spacer(Modifier.height(14.dp))
                    Text(
                        "备孕调理助手",
                        fontSize = 26.sp,
                        fontWeight = FontWeight.SemiBold,
                        fontFamily = FontFamily.Serif,
                        color = GreenDark
                    )
                    Spacer(Modifier.height(6.dp))
                    Text(
                        "科学备孕指导，排卵追踪\n孕前检查提醒，好孕陪伴",
                        fontSize = 13.sp,
                        color = AIBabyColors.TextSecondary,
                        textAlign = TextAlign.Center,
                        lineHeight = 1.4.sp,
                        modifier = Modifier.padding(bottom = 20.dp)
                    )
                    Button(
                        onClick = onNavigateToLogin,
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(12.dp),
                        colors = ButtonDefaults.buttonColors(containerColor = GreenPrimary)
                    ) {
                        Text("登录开启备孕之旅", fontSize = 15.sp, fontWeight = FontWeight.SemiBold)
                    }
                }
            }
        }

        Spacer(Modifier.height(20.dp))

        // Section header
        Text(
            "登录后可用功能",
            fontSize = 15.sp,
            fontWeight = FontWeight.Medium,
            color = AIBabyColors.TextPrimary,
            modifier = Modifier.padding(start = hp, bottom = 12.dp)
        )

        // 2×2 feature grid
        Box(Modifier.padding(horizontal = hp)) {
            Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                    GuestFeatureCard("📅", "排卵追踪", "LH试纸记录\n排卵日预测", GreenPrimary, Modifier.weight(1f))
                    GuestFeatureCard("📋", "孕前检查", "检查项目清单\n按时提醒", Orange, Modifier.weight(1f))
                }
                Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                    GuestFeatureCard("💕", "同房记录", "亲密记录\n科学备孕", Pink, Modifier.weight(1f))
                    GuestFeatureCard("💬", "备孕论坛", "经验交流\n姐妹陪伴", Blue, Modifier.weight(1f))
                }
            }
        }
    }
}

@Composable
private fun GuestFeatureCard(icon: String, title: String, desc: String, iconColor: Color, modifier: Modifier) {
    Card(
        modifier = modifier,
        shape = RoundedCornerShape(14.dp),
        colors = CardDefaults.cardColors(containerColor = AIBabyColors.Surface),
        border = BorderStroke(1.dp, AIBabyColors.Border)
    ) {
        Column(Modifier.fillMaxWidth().padding(14.dp), horizontalAlignment = Alignment.CenterHorizontally) {
            Box(
                Modifier.size(40.dp).background(iconColor.copy(alpha = 0.14f), RoundedCornerShape(10.dp)),
                contentAlignment = Alignment.Center
            ) { Text(icon, fontSize = 20.sp) }
            Spacer(Modifier.height(8.dp))
            Text(title, fontSize = 13.sp, fontWeight = FontWeight.SemiBold, color = AIBabyColors.TextPrimary)
            Spacer(Modifier.height(3.dp))
            Text(desc, fontSize = 11.sp, color = AIBabyColors.TextSecondary, textAlign = TextAlign.Center, lineHeight = 1.3.sp)
        }
    }
}