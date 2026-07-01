package com.aibaby.screens.checkup

import com.tencent.kuikly.compose.foundation.*
import com.tencent.kuikly.compose.foundation.layout.*
import com.tencent.kuikly.compose.foundation.lazy.LazyColumn
import com.tencent.kuikly.compose.foundation.shape.RoundedCornerShape
import com.tencent.kuikly.compose.material3.*
import androidx.compose.runtime.*
import com.tencent.kuikly.compose.ui.*
import com.tencent.kuikly.compose.ui.text.font.FontFamily
import com.tencent.kuikly.compose.ui.text.font.FontWeight
import com.tencent.kuikly.compose.ui.unit.*
import com.aibaby.components.*
import com.aibaby.theme.*

@Composable
fun CheckupAddScreen(onBack: () -> Unit = {}, onSave: () -> Unit = {}) {
    var date by remember { mutableStateOf("2026年5月8日") }
    var hospital by remember { mutableStateOf("市妇幼保健院") }
    var type by remember { mutableStateOf("常规体检") }
    var height by remember { mutableStateOf("") }
    var weight by remember { mutableStateOf("") }
    var headCircumference by remember { mutableStateOf("") }
    var note by remember { mutableStateOf("") }

    Column(Modifier.fillMaxSize().background(AIBabyColors.Background)) {
        StatusBar()
        // Header (design: detail-header)
        Row(Modifier.fillMaxWidth().padding(horizontal = 20.dp, vertical = 8.dp),
            verticalAlignment = Alignment.CenterVertically) {
            IconBtn("←") { onBack() }
            Spacer(Modifier.width(12.dp))
            Text("新增检查记录", style = AIBabyType.Title)
        }
        LazyColumn(Modifier.fillMaxSize().padding(horizontal = 16.dp)) {
            item { Spacer(Modifier.height(8.dp)) }
            // 基本信息 section (design: add-form-section)
            item {
                Text("基本信息", fontSize = 12.sp, fontWeight = FontWeight.SemiBold,
                    color = AIBabyColors.TextSecondary, fontFamily = FontFamily.Monospace,
                    modifier = Modifier.padding(bottom = 8.dp))
                Card(shape = RoundedCornerShape(14.dp),
                    colors = CardDefaults.cardColors(containerColor = AIBabyColors.Surface),
                    border = BorderStroke(1.dp, AIBabyColors.Border)) {
                    Column {
                        PickerRow("检查日期", date)
                        HorizontalDivider(color = AIBabyColors.Border, modifier = Modifier.padding(horizontal = 16.dp))
                        PickerRow("检查机构", hospital)
                        HorizontalDivider(color = AIBabyColors.Border, modifier = Modifier.padding(horizontal = 16.dp))
                        PickerRow("检查类型", type)
                    }
                }
            }
            item { Spacer(Modifier.height(16.dp)) }
            // 生长发育指标 section (design: add-form-section with metrics grid)
            item {
                Text("生长发育指标", fontSize = 12.sp, fontWeight = FontWeight.SemiBold,
                    color = AIBabyColors.TextSecondary, fontFamily = FontFamily.Monospace,
                    modifier = Modifier.padding(bottom = 8.dp))
                Card(shape = RoundedCornerShape(14.dp),
                    colors = CardDefaults.cardColors(containerColor = AIBabyColors.Surface),
                    border = BorderStroke(1.dp, AIBabyColors.Border)) {
                    Row(Modifier.fillMaxWidth().padding(16.dp), horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                        MetricInput("身高 cm", "58", Modifier.weight(1f))
                        MetricInput("体重 kg", "5.8", Modifier.weight(1f))
                        MetricInput("头围 cm", "38", Modifier.weight(1f))
                    }
                }
            }
            item { Spacer(Modifier.height(16.dp)) }
            // 备注 section
            item {
                Text("备注", fontSize = 12.sp, fontWeight = FontWeight.SemiBold,
                    color = AIBabyColors.TextSecondary, fontFamily = FontFamily.Monospace,
                    modifier = Modifier.padding(bottom = 8.dp))
                Card(shape = RoundedCornerShape(14.dp),
                    colors = CardDefaults.cardColors(containerColor = AIBabyColors.Surface),
                    border = BorderStroke(1.dp, AIBabyColors.Border)) {
                    Box(Modifier.fillMaxWidth().height(80.dp).padding(12.dp)) {
                        Text(note.ifEmpty { "如有特殊情况请在此说明" },
                            fontSize = 14.sp,
                            color = if (note.isEmpty()) AIBabyColors.TextSecondary else AIBabyColors.TextPrimary)
                    }
                }
            }
            item { Spacer(Modifier.height(24.dp)) }
            // Save button (design: add-bottom-bar)
            item {
                Button(onClick = onSave, modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(12.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = AIBabyColors.Primary)) {
                    Text("保存记录", fontSize = 15.sp, fontWeight = FontWeight.SemiBold,
                        modifier = Modifier.padding(vertical = 2.dp))
                }
            }
            item { Spacer(Modifier.height(40.dp)) }
        }
    }
}

@Composable
private fun PickerRow(label: String, value: String) {
    Row(Modifier.fillMaxWidth().padding(16.dp), horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically) {
        Text(label, fontSize = 14.sp, color = AIBabyColors.TextSecondary)
        Row(verticalAlignment = Alignment.CenterVertically) {
            Text(value, fontSize = 14.sp, fontFamily = FontFamily.Monospace)
            Spacer(Modifier.width(4.dp))
            Text("›", fontSize = 14.sp, color = AIBabyColors.TextSecondary)
        }
    }
}

@Composable
private fun MetricInput(label: String, placeholder: String, modifier: Modifier) {
    Column(modifier) {
        Text(label, fontSize = 11.sp, color = AIBabyColors.TextSecondary,
            modifier = Modifier.padding(bottom = 4.dp))
        Box(Modifier.fillMaxWidth().background(AIBabyColors.Background, RoundedCornerShape(8.dp))
            .padding(12.dp)) {
            Text(placeholder, fontSize = 14.sp, color = AIBabyColors.TextSecondary)
        }
    }
}
