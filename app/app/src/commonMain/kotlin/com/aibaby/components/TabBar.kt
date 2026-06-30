package com.aibaby.components

import androidx.compose.runtime.Composable
import com.tencent.kuikly.compose.foundation.background
import com.tencent.kuikly.compose.foundation.border
import com.tencent.kuikly.compose.foundation.clickable
import com.tencent.kuikly.compose.foundation.layout.*
import com.tencent.kuikly.compose.material3.Text
import com.tencent.kuikly.compose.ui.Alignment
import com.tencent.kuikly.compose.ui.Modifier
import com.tencent.kuikly.compose.ui.graphics.Color
import com.tencent.kuikly.compose.ui.text.font.FontWeight
import com.tencent.kuikly.compose.ui.unit.dp
import com.tencent.kuikly.compose.ui.unit.sp
import com.aibaby.theme.AIBabyColors

enum class TabItem(val icon: String, val label: String, val index: Int) {
    HOME("🏠", "首页", 0),
    BABY("👶", "宝宝", 1),
    INFO("📖", "资讯", 2),
    REMINDERS("🔔", "提醒", 3)
}

@Composable
fun TabBar(selectedTab: TabItem, onTabSelected: (TabItem) -> Unit) {
    Row(
        modifier = Modifier.fillMaxWidth()
            .background(AIBabyColors.Surface.copy(alpha = 0.92f))
            .border(width = 1.dp, color = AIBabyColors.Border)
            .padding(horizontal = 8.dp, vertical = 8.dp),
        horizontalArrangement = Arrangement.SpaceEvenly
    ) {
        TabItem.entries.forEach { tab ->
            val isActive = tab == selectedTab
            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                modifier = Modifier.clickable { onTabSelected(tab) }.padding(vertical = 8.dp)
            ) {
                Text(
                    text = tab.icon,
                    fontSize = 22.sp,
                    color = if (isActive) AIBabyColors.Primary else AIBabyColors.TextSecondary
                )
                Text(
                    text = tab.label,
                    fontSize = 10.sp,
                    letterSpacing = 0.02.sp,
                    fontWeight = if (isActive) FontWeight.SemiBold else FontWeight.Normal,
                    color = if (isActive) AIBabyColors.Primary else AIBabyColors.TextSecondary
                )
            }
        }
    }
}
