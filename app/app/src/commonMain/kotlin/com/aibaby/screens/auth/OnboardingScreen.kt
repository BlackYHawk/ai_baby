package com.aibaby.screens.auth

import androidx.compose.runtime.*
import com.tencent.kuikly.compose.foundation.*
import com.tencent.kuikly.compose.foundation.layout.*
import com.tencent.kuikly.compose.foundation.shape.RoundedCornerShape
import com.tencent.kuikly.compose.material3.*
import com.tencent.kuikly.compose.ui.*
import com.tencent.kuikly.compose.ui.graphics.Color
import com.tencent.kuikly.compose.ui.text.style.TextAlign
import com.tencent.kuikly.compose.ui.unit.*
import com.aibaby.modules.UserPreferences
import com.aibaby.theme.*

@Composable
fun OnboardingScreen(
    onModeSelected: (UserPreferences.UserMode) -> Unit
) {
    // 全屏展示，延伸覆盖状态栏
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(AIBabyColors.Background)
            .padding(top = 18.dp), // 为状态栏留出空间
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text("孕妈伴侣", style = AIBabyType.Display, color = AIBabyColors.TextPrimary)
        Spacer(Modifier.height(6.dp))
        Text("选择你的当前状态，开启专属守护", style = AIBabyType.Body, color = AIBabyColors.TextSecondary)
        Spacer(Modifier.height(40.dp))
        Row(Modifier.fillMaxWidth().padding(horizontal = 24.dp), horizontalArrangement = Arrangement.spacedBy(10.dp)) {
            ModeCard(
                title = "备孕调理",
                desc = "排卵追踪、体温记录",
                iconColor = Color(0xFF4A8050),
                modifier = Modifier.weight(1f),
                onClick = {
                    onModeSelected(UserPreferences.UserMode.PRECONCEPTION)
                }
            )
            ModeCard(
                title = "孕期跟踪",
                desc = "孕周计算、产检提醒",
                iconColor = Color(0xFFC07080),
                modifier = Modifier.weight(1f),
                onClick = {
                    onModeSelected(UserPreferences.UserMode.PREGNANCY)
                }
            )
            ModeCard(
                title = "宝宝成长",
                desc = "档案管理、发育曲线",
                iconColor = AIBabyColors.Primary,
                modifier = Modifier.weight(1f),
                onClick = {
                    onModeSelected(UserPreferences.UserMode.BABY)
                }
            )
        }
        Spacer(Modifier.height(24.dp))
        Text("已在孕育中？", style = AIBabyType.Meta, color = AIBabyColors.TextSecondary)
        Text("切换孕期模式", style = AIBabyType.Meta, color = AIBabyColors.Primary,
            modifier = Modifier.clickable {
                onModeSelected(UserPreferences.UserMode.PREGNANCY)
            })
    }
}

@Composable
private fun ModeCard(title: String, desc: String, iconColor: Color, modifier: Modifier, onClick: () -> Unit) {
    Card(
        modifier = modifier.clickable { onClick() },
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(containerColor = AIBabyColors.Surface),
        border = BorderStroke(1.5.dp, AIBabyColors.Border)
    ) {
        Column(
            modifier = Modifier.padding(12.dp).fillMaxWidth(),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Box(
                modifier = Modifier.size(56.dp).background(iconColor.copy(alpha = 0.15f), RoundedCornerShape(16.dp)),
                contentAlignment = Alignment.Center
            ) {
                Text(title.first().toString(), fontSize = 24.sp, color = iconColor)
            }
            Spacer(Modifier.height(10.dp))
            Text(title, style = AIBabyType.BodyStrong, color = AIBabyColors.TextPrimary)
            Spacer(Modifier.height(4.dp))
            Text(desc, style = AIBabyType.Meta, color = AIBabyColors.TextSecondary, textAlign = TextAlign.Center)
        }
    }
}
