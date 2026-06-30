package com.aibaby.screens.preconception

import androidx.compose.runtime.*
import com.tencent.kuikly.compose.foundation.*
import com.tencent.kuikly.compose.foundation.layout.*
import com.tencent.kuikly.compose.foundation.lazy.LazyColumn
import com.tencent.kuikly.compose.material3.*
import com.tencent.kuikly.compose.ui.*
import com.tencent.kuikly.compose.ui.unit.*
import com.aibaby.components.*
import com.aibaby.theme.*

@Composable
fun PreconceptionArticlesScreen(onBack: () -> Unit = {}) {
    Column(Modifier.fillMaxSize().background(AIBabyColors.Background)) {
        StatusBar()
        Row(Modifier.fillMaxWidth().padding(horizontal = 20.dp, vertical = 8.dp),
            verticalAlignment = Alignment.CenterVertically) {
            IconBtn("←") { onBack() }; Spacer(Modifier.width(12.dp)); Text("备孕文章", style = AIBabyType.Title)
        }
        LazyColumn(Modifier.fillMaxSize().padding(horizontal = 20.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
            item {
                Card(shape = AIBabyShape.Card, colors = CardDefaults.cardColors(containerColor = AIBabyColors.Surface),
                    border = BorderStroke(1.dp, AIBabyColors.Border)) {
                    Column(Modifier.padding(16.dp)) {
                        Text("备孕知识", style = AIBabyType.Meta, color = AIBabyColors.Primary)
                        Spacer(Modifier.height(4.dp))
                        Text("科学备孕指南：从饮食到生活习惯", style = AIBabyType.BodyStrong)
                        Text("了解备孕期的重要注意事项...", style = AIBabyType.Meta, color = AIBabyColors.TextSecondary)
                    }
                }
            }
            item {
                Card(shape = AIBabyShape.Card, colors = CardDefaults.cardColors(containerColor = AIBabyColors.Surface),
                    border = BorderStroke(1.dp, AIBabyColors.Border)) {
                    Column(Modifier.padding(16.dp)) {
                        Text("营养指导", style = AIBabyType.Meta, color = AIBabyColors.Primary)
                        Spacer(Modifier.height(4.dp))
                        Text("备孕期叶酸补充指南", style = AIBabyType.BodyStrong)
                        Text("叶酸对胎儿发育的重要性...", style = AIBabyType.Meta, color = AIBabyColors.TextSecondary)
                    }
                }
            }
            item { Spacer(Modifier.height(28.dp)) }
        }
    }
}
