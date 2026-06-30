package com.aibaby.screens.forum

import androidx.compose.runtime.*
import com.tencent.kuikly.compose.foundation.*
import com.tencent.kuikly.compose.foundation.layout.*
import com.tencent.kuikly.compose.foundation.lazy.LazyColumn
import com.tencent.kuikly.compose.foundation.shape.RoundedCornerShape
import com.tencent.kuikly.compose.material3.*
import com.tencent.kuikly.compose.ui.*
import com.tencent.kuikly.compose.ui.unit.*
import com.aibaby.components.*
import com.aibaby.theme.*

@Composable
fun ForumScreen(
    onBack: () -> Unit = {},
    onNavigateToDetail: (String) -> Unit = {},
    onNavigateToPost: () -> Unit = {}
) {
    var selectedTab by remember { mutableStateOf("全部") }
    val tabs = listOf("全部", "备孕", "孕期", "产后", "闲聊")

    Column(Modifier.fillMaxSize().background(AIBabyColors.Background)) {
        StatusBar()
        Row(Modifier.fillMaxWidth().padding(horizontal = 20.dp, vertical = 8.dp),
            horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                IconBtn("←") { onBack() }
                Spacer(Modifier.width(12.dp))
                Text("妈妈圈", style = AIBabyType.Title)
            }
            Text("+ 发帖", color = AIBabyColors.Primary, modifier = Modifier.clickable { onNavigateToPost() }.padding(8.dp))
        }
        Row(Modifier.fillMaxWidth().padding(horizontal = 20.dp, vertical = 8.dp),
            horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            tabs.forEach { tab ->
                Box(Modifier.background(if (tab == selectedTab) AIBabyColors.Primary else AIBabyColors.Surface, RoundedCornerShape(1000.dp))
                    .clickable { selectedTab = tab }.padding(horizontal = 14.dp, vertical = 6.dp)) {
                    Text(tab, style = AIBabyType.Meta, color = if (tab == selectedTab) AIBabyColors.OnPrimary else AIBabyColors.TextSecondary)
                }
            }
        }
        LazyColumn(Modifier.fillMaxSize().padding(horizontal = 20.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
            item {
                Card(shape = AIBabyShape.Card, colors = CardDefaults.cardColors(containerColor = AIBabyColors.Surface),
                    border = BorderStroke(1.dp, AIBabyColors.Border),
                    modifier = Modifier.clickable { onNavigateToDetail("post-1") }) {
                    Column(Modifier.padding(16.dp)) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Box(Modifier.size(36.dp).background(AIBabyColors.AccentSoft, RoundedCornerShape(1000.dp)),
                                contentAlignment = Alignment.Center) { Text("M", style = AIBabyType.Meta, color = AIBabyColors.Primary) }
                            Spacer(Modifier.width(10.dp))
                            Column { Text("妈妈用户", style = AIBabyType.BodyStrong); Text("2小时前", style = AIBabyType.Meta, color = AIBabyColors.TextSecondary) }
                        }
                        Spacer(Modifier.height(10.dp))
                        Text("分享一下我的备孕经验", style = AIBabyType.BodyStrong)
                        Text("经过三个月的努力，终于好孕了！", style = AIBabyType.Body, color = AIBabyColors.TextSecondary)
                        Spacer(Modifier.height(8.dp))
                        Row(horizontalArrangement = Arrangement.spacedBy(16.dp)) {
                            Text("💬 12", style = AIBabyType.Meta, color = AIBabyColors.TextSecondary)
                            Text("❤️ 28", style = AIBabyType.Meta, color = AIBabyColors.TextSecondary)
                        }
                    }
                }
            }
            item { Spacer(Modifier.height(28.dp)) }
        }
    }
}
