package com.aibaby.screens.checkup

import androidx.compose.runtime.*
import com.tencent.kuikly.compose.foundation.*
import com.tencent.kuikly.compose.foundation.layout.*
import com.tencent.kuikly.compose.foundation.lazy.LazyColumn
import com.tencent.kuikly.compose.foundation.shape.RoundedCornerShape
import com.tencent.kuikly.compose.material3.*
import com.tencent.kuikly.compose.ui.*
import com.tencent.kuikly.compose.ui.graphics.Color
import com.tencent.kuikly.compose.ui.unit.*
import com.aibaby.components.*
import com.aibaby.theme.*

@Composable
fun CheckupListScreen(
    onBack: () -> Unit = {},
    onAddCheckup: () -> Unit = {}
) {
    Box(Modifier.fillMaxSize().background(AIBabyColors.Background)) {
        Column(Modifier.fillMaxSize()) {
            StatusBar()
            Row(Modifier.fillMaxWidth().padding(horizontal = 20.dp, vertical = 8.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    IconBtn("←") { onBack() }
                    Spacer(Modifier.width(12.dp))
                    Text("产检记录", style = AIBabyType.Title)
                }
                Text("+ 添加", color = AIBabyColors.Primary, modifier = Modifier.clickable { onAddCheckup() })
            }
            LazyColumn(Modifier.fillMaxSize().padding(horizontal = 20.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)) {
                item {
                    Card(shape = AIBabyShape.Card,
                        colors = CardDefaults.cardColors(containerColor = AIBabyColors.Surface),
                        border = BorderStroke(1.dp, AIBabyColors.Border)) {
                        Column(Modifier.padding(16.dp)) {
                            Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                                Text("第28周产检", style = AIBabyType.BodyStrong)
                                Pill("已完成", PillStyle.Success)
                            }
                            Spacer(Modifier.height(8.dp))
                            Text("2026-01-15 09:00", style = AIBabyType.Meta, color = AIBabyColors.TextSecondary)
                            Spacer(Modifier.height(4.dp))
                            Text("项目: B超、血常规、尿常规", style = AIBabyType.Meta, color = AIBabyColors.TextSecondary)
                            Text("医院: 市妇幼保健院", style = AIBabyType.Meta, color = AIBabyColors.TextSecondary)
                        }
                    }
                }
                item {
                    Card(shape = AIBabyShape.Card,
                        colors = CardDefaults.cardColors(containerColor = AIBabyColors.Surface),
                        border = BorderStroke(1.dp, AIBabyColors.Border)) {
                        Column(Modifier.padding(16.dp)) {
                            Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                                Text("第32周产检", style = AIBabyType.BodyStrong)
                                Pill("待完成", PillStyle.Warning)
                            }
                            Spacer(Modifier.height(8.dp))
                            Text("2026-02-12 09:00", style = AIBabyType.Meta, color = AIBabyColors.TextSecondary)
                            Spacer(Modifier.height(4.dp))
                            Text("项目: 胎心监护、B超", style = AIBabyType.Meta, color = AIBabyColors.TextSecondary)
                        }
                    }
                }
                item { Spacer(Modifier.height(28.dp)) }
            }
        }
        Box(Modifier.align(Alignment.BottomEnd).padding(20.dp, 28.dp)) {
            Box(Modifier.size(48.dp).background(AIBabyColors.Primary, RoundedCornerShape(1000.dp))
                .clickable { onAddCheckup() }, contentAlignment = Alignment.Center) {
                Text("+", fontSize = 20.sp, color = Color.White)
            }
        }
    }
}
