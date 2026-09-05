package com.aibaby.screens.auth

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
import com.aibaby.modules.UserPreferences
import com.aibaby.theme.*

@Composable
fun OnboardingScreen(
    onModeSelected: (UserPreferences.UserMode) -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(AIBabyColors.Background),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(
            "孕妈伴侣",
            fontSize = 28.sp,
            fontWeight = FontWeight.SemiBold,
            fontFamily = FontFamily.Serif,
            color = AIBabyColors.TextPrimary
        )

        Text(
            "选择你的当前状态，开启专属守护",
            fontSize = 14.sp,
            color = AIBabyColors.TextSecondary,
            modifier = Modifier.padding(top = 6.dp, bottom = 40.dp)
        )

        // 3 mode cards — vertical stack matching design spec
        Column(
            modifier = Modifier.padding(horizontal = 24.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            ModeCard(
                emoji = "🔬",
                title = "备孕调理",
                desc = "排卵追踪、体温记录\n孕前检查、同房安排",
                color = Color(0xFF4CAF50),
                onClick = { onModeSelected(UserPreferences.UserMode.PRECONCEPTION) }
            )
            ModeCard(
                emoji = "🤰",
                title = "孕期跟踪",
                desc = "孕周计算、产检提醒\n胎动记录、孕期照片",
                color = Color(0xFFCF6A5F),
                onClick = { onModeSelected(UserPreferences.UserMode.PREGNANCY) }
            )
            ModeCard(
                emoji = "👶",
                title = "宝宝成长",
                desc = "档案管理、发育曲线\n疫苗接种、儿保检查",
                color = Color(0xFF7BAAD4),
                onClick = { onModeSelected(UserPreferences.UserMode.BABY) }
            )
        }

        Spacer(Modifier.height(32.dp))

        Text(
            "已在孕育中？切换孕期模式",
            fontSize = 12.sp,
            color = AIBabyColors.Primary,
            modifier = Modifier.clickable { onModeSelected(UserPreferences.UserMode.PREGNANCY) }
        )
    }
}

@Composable
private fun ModeCard(
    emoji: String,
    title: String,
    desc: String,
    color: Color,
    onClick: () -> Unit
) {
    Card(
        modifier = Modifier.fillMaxWidth().clickable { onClick() },
        shape = RoundedCornerShape(18.dp),
        colors = CardDefaults.cardColors(containerColor = AIBabyColors.Surface),
        border = BorderStroke(1.dp, AIBabyColors.Border)
    ) {
        Row(
            modifier = Modifier.padding(18.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                modifier = Modifier
                    .size(56.dp)
                    .background(color.copy(alpha = 0.15f), RoundedCornerShape(16.dp)),
                contentAlignment = Alignment.Center
            ) {
                Text(emoji, fontSize = 26.sp)
            }
            Spacer(Modifier.width(16.dp))
            Column {
                Text(
                    title,
                    fontSize = 16.sp,
                    fontWeight = FontWeight.SemiBold,
                    color = AIBabyColors.TextPrimary
                )
                Text(
                    desc,
                    fontSize = 12.sp,
                    color = AIBabyColors.TextSecondary,
                    modifier = Modifier.padding(top = 4.dp)
                )
            }
        }
    }
}
