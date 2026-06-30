package com.aibaby.screens.baby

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
fun GrowthRecordsScreen(onBack: () -> Unit = {}, onAdd: () -> Unit = {}) {
    Column(Modifier.fillMaxSize().background(AIBabyColors.Background)) {
        StatusBar()
        Row(Modifier.fillMaxWidth().padding(horizontal = 20.dp, vertical = 8.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                IconBtn("←") { onBack() }
                Spacer(Modifier.width(12.dp))
                Text("成长记录", style = AIBabyType.Title)
            }
            Text("+ 添加", color = AIBabyColors.Primary, modifier = Modifier.clickable { onAdd() }.padding(8.dp))
        }
        LazyColumn(Modifier.fillMaxSize().padding(horizontal = 20.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)) {
            item {
                Card(shape = AIBabyShape.Card, colors = CardDefaults.cardColors(containerColor = AIBabyColors.Surface),
                    border = BorderStroke(1.dp, AIBabyColors.Border)) {
                    Row(Modifier.fillMaxWidth().padding(16.dp), horizontalArrangement = Arrangement.SpaceBetween) {
                        Column {
                            Text("2025-12-01", style = AIBabyType.Meta, color = AIBabyColors.TextSecondary)
                            Text("9个月体检", style = AIBabyType.BodyStrong)
                        }
                        Column(horizontalAlignment = Alignment.End) {
                            Text("8.5kg / 72cm", style = AIBabyType.Body)
                            Text("头围 45cm", style = AIBabyType.Meta, color = AIBabyColors.TextSecondary)
                        }
                    }
                }
            }
            item {
                Card(shape = AIBabyShape.Card, colors = CardDefaults.cardColors(containerColor = AIBabyColors.Surface),
                    border = BorderStroke(1.dp, AIBabyColors.Border)) {
                    Row(Modifier.fillMaxWidth().padding(16.dp), horizontalArrangement = Arrangement.SpaceBetween) {
                        Column {
                            Text("2025-11-01", style = AIBabyType.Meta, color = AIBabyColors.TextSecondary)
                            Text("8个月体检", style = AIBabyType.BodyStrong)
                        }
                        Column(horizontalAlignment = Alignment.End) {
                            Text("7.8kg / 68cm", style = AIBabyType.Body)
                            Text("头围 43cm", style = AIBabyType.Meta, color = AIBabyColors.TextSecondary)
                        }
                    }
                }
            }
            item { Spacer(Modifier.height(28.dp)) }
        }
    }
}
