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
fun ForumDetailScreen(postId: String = "", onBack: () -> Unit = {}) {
    Column(Modifier.fillMaxSize().background(AIBabyColors.Background)) {
        StatusBar()
        Row(Modifier.fillMaxWidth().padding(horizontal = 20.dp, vertical = 8.dp),
            verticalAlignment = Alignment.CenterVertically) {
            IconBtn("←") { onBack() }
            Spacer(Modifier.width(12.dp))
            Text("帖子详情", style = AIBabyType.Title)
        }
        LazyColumn(Modifier.weight(1f).padding(horizontal = 20.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
            item {
                Card(shape = AIBabyShape.Card, colors = CardDefaults.cardColors(containerColor = AIBabyColors.Surface),
                    border = BorderStroke(1.dp, AIBabyColors.Border)) {
                    Column(Modifier.padding(16.dp)) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Box(Modifier.size(40.dp).background(AIBabyColors.AccentSoft, RoundedCornerShape(1000.dp)),
                                contentAlignment = Alignment.Center) { Text("M", style = AIBabyType.BodyStrong, color = AIBabyColors.Primary) }
                            Spacer(Modifier.width(12.dp))
                            Column { Text("妈妈用户", style = AIBabyType.BodyStrong); Text("2小时前", style = AIBabyType.Meta, color = AIBabyColors.TextSecondary) }
                        }
                        Spacer(Modifier.height(12.dp))
                        Text("分享一下我的备孕经验", style = AIBabyType.Title)
                        Spacer(Modifier.height(8.dp))
                        Text("经过三个月的努力，终于好孕了！分享一些心得体会。", style = AIBabyType.Body)
                        Spacer(Modifier.height(12.dp))
                        Row(horizontalArrangement = Arrangement.spacedBy(16.dp)) {
                            Text("💬 12", style = AIBabyType.Meta, color = AIBabyColors.TextSecondary)
                            Text("❤️ 28", style = AIBabyType.Meta, color = AIBabyColors.TextSecondary)
                        }
                    }
                }
            }
            item { Text("回复 (2)", style = AIBabyType.BodyStrong, modifier = Modifier.padding(vertical = 8.dp)) }
            item {
                Card(shape = AIBabyShape.Card, colors = CardDefaults.cardColors(containerColor = AIBabyColors.Surface),
                    border = BorderStroke(1.dp, AIBabyColors.Border)) {
                    Column(Modifier.padding(14.dp)) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Box(Modifier.size(32.dp).background(AIBabyColors.FgSoft, RoundedCornerShape(1000.dp)),
                                contentAlignment = Alignment.Center) { Text("L", style = AIBabyType.Meta, color = AIBabyColors.Primary) }
                            Spacer(Modifier.width(8.dp))
                            Column { Text("乐乐妈", style = AIBabyType.Meta); Text("1小时前", style = AIBabyType.Meta, color = AIBabyColors.TextSecondary) }
                        }
                        Spacer(Modifier.height(8.dp))
                        Text("恭喜恭喜！请问你是怎么调理的？", style = AIBabyType.Body)
                    }
                }
            }
            item { Spacer(Modifier.height(16.dp)) }
        }
        Row(Modifier.fillMaxWidth().background(AIBabyColors.Surface).padding(12.dp, 8.dp),
            verticalAlignment = Alignment.CenterVertically) {
            Box(Modifier.weight(1f).background(AIBabyColors.Surface, RoundedCornerShape(12.dp))
                .border(1.dp, AIBabyColors.Border, RoundedCornerShape(12.dp)).padding(14.dp, 12.dp)) {
                Text("写回复...", style = AIBabyType.Meta, color = AIBabyColors.TextSecondary)
            }
            Spacer(Modifier.width(8.dp))
            Button(onClick = { }) { Text("发送", style = AIBabyType.Meta) }
        }
    }
}
