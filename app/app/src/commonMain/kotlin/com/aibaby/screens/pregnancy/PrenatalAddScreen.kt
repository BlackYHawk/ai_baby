package com.aibaby.screens.pregnancy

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
fun PrenatalAddScreen(onBack: () -> Unit = {}, onSave: () -> Unit = {}) {
    var date by remember { mutableStateOf("2026-05-15") }
    var time by remember { mutableStateOf("09:00") }
    var hospital by remember { mutableStateOf("海军医院") }
    var dept by remember { mutableStateOf("妇产科") }
    var type by remember { mutableStateOf("常规检查") }
    var note by remember { mutableStateOf("") }

    Column(Modifier.fillMaxSize().background(AIBabyColors.Background)) {
        StatusBar()
        // Header (design: detail-header)
        Row(Modifier.fillMaxWidth().padding(horizontal = 20.dp, vertical = 8.dp),
            verticalAlignment = Alignment.CenterVertically) {
            IconBtn("←") { onBack() }
            Spacer(Modifier.width(12.dp))
            Text("新增产检记录", style = AIBabyType.Title)
        }
        LazyColumn(Modifier.fillMaxSize().padding(horizontal = 16.dp)) {
            item { Spacer(Modifier.height(8.dp)) }
            // Date & Time card (design: add-form-card)
            item {
                Card(shape = RoundedCornerShape(14.dp),
                    colors = CardDefaults.cardColors(containerColor = AIBabyColors.Surface),
                    border = BorderStroke(1.dp, AIBabyColors.Border)) {
                    Column(Modifier.padding(16.dp)) {
                        FormRow("产检日期", date)
                        HorizontalDivider(color = AIBabyColors.Border, modifier = Modifier.padding(vertical = 12.dp))
                        FormRow("产检时间", time)
                    }
                }
            }
            item { Spacer(Modifier.height(16.dp)) }
            // Hospital Info section (design: add-form-section-title + add-form-card)
            item {
                Text("医院信息", fontSize = 12.sp, fontWeight = FontWeight.SemiBold,
                    color = AIBabyColors.TextSecondary, fontFamily = FontFamily.Monospace,
                    modifier = Modifier.padding(bottom = 8.dp))
                Card(shape = RoundedCornerShape(14.dp),
                    colors = CardDefaults.cardColors(containerColor = AIBabyColors.Surface),
                    border = BorderStroke(1.dp, AIBabyColors.Border)) {
                    Column(Modifier.padding(16.dp)) {
                        FormRow("产检医院", hospital)
                        HorizontalDivider(color = AIBabyColors.Border, modifier = Modifier.padding(vertical = 12.dp))
                        FormRow("科室", dept)
                        HorizontalDivider(color = AIBabyColors.Border, modifier = Modifier.padding(vertical = 12.dp))
                        FormRow("产检类型", type)
                    }
                }
            }
            item { Spacer(Modifier.height(16.dp)) }
            // Notes section (design: add-form-section-title + add-form-card with textarea)
            item {
                Text("备注", fontSize = 12.sp, fontWeight = FontWeight.SemiBold,
                    color = AIBabyColors.TextSecondary, fontFamily = FontFamily.Monospace,
                    modifier = Modifier.padding(bottom = 8.dp))
                Card(shape = RoundedCornerShape(14.dp),
                    colors = CardDefaults.cardColors(containerColor = AIBabyColors.Surface),
                    border = BorderStroke(1.dp, AIBabyColors.Border)) {
                    Column(Modifier.padding(16.dp)) {
                        Text("备注", fontSize = 12.sp, fontWeight = FontWeight.SemiBold,
                            color = AIBabyColors.TextSecondary, modifier = Modifier.padding(bottom = 8.dp))
                        Box(Modifier.fillMaxWidth().height(80.dp)
                            .background(AIBabyColors.Background, RoundedCornerShape(8.dp))
                            .padding(12.dp)) {
                            Text(note.ifEmpty { "如有特殊情况请在此说明" },
                                fontSize = 14.sp,
                                color = if (note.isEmpty()) AIBabyColors.TextSecondary else AIBabyColors.TextPrimary)
                        }
                    }
                }
            }
            item { Spacer(Modifier.height(24.dp)) }
            // Save button (design: add-bottom-bar with btn-save)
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
private fun FormRow(label: String, value: String) {
    Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically) {
        Text(label, fontSize = 14.sp, color = AIBabyColors.TextSecondary)
        Text(value, fontSize = 14.sp, fontFamily = FontFamily.Monospace)
    }
}
