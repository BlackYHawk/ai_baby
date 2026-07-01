package com.aibaby.screens.baby

import com.tencent.kuikly.compose.foundation.*
import com.tencent.kuikly.compose.foundation.layout.*
import com.tencent.kuikly.compose.foundation.lazy.LazyColumn
import com.tencent.kuikly.compose.foundation.shape.RoundedCornerShape
import com.tencent.kuikly.compose.material3.*
import androidx.compose.runtime.*
import com.tencent.kuikly.compose.ui.*
import com.tencent.kuikly.compose.ui.graphics.Color
import com.tencent.kuikly.compose.ui.text.font.FontFamily
import com.tencent.kuikly.compose.ui.text.font.FontWeight
import com.tencent.kuikly.compose.ui.unit.*
import com.aibaby.components.*
import com.aibaby.theme.*

@Composable
fun BabyInfoEditScreen(babyId: String? = null, onBack: () -> Unit = {}, onSave: () -> Unit = {}) {
    var name by remember { mutableStateOf("小豆苗") }
    var birthDate by remember { mutableStateOf("2026-01-15") }
    var selectedGender by remember { mutableStateOf("girl") }
    var height by remember { mutableStateOf("50") }
    var weight by remember { mutableStateOf("3.3") }
    var bloodType by remember { mutableStateOf("AB型") }
    var momName by remember { mutableStateOf("李晴") }
    var relation by remember { mutableStateOf("亲生") }

    Column(Modifier.fillMaxSize().background(AIBabyColors.Background)) {
        StatusBar()
        // Header (design: detail-header)
        Row(Modifier.fillMaxWidth().padding(horizontal = 20.dp, vertical = 8.dp),
            verticalAlignment = Alignment.CenterVertically) {
            IconBtn("←") { onBack() }
            Spacer(Modifier.width(12.dp))
            Text("编辑宝宝信息", style = AIBabyType.Title)
        }
        LazyColumn(Modifier.fillMaxSize().padding(horizontal = 16.dp)) {
            // Avatar + name row (design: baby-edit-avatar-row)
            item {
                Row(Modifier.fillMaxWidth().padding(vertical = 16.dp),
                    verticalAlignment = Alignment.CenterVertically) {
                    Box(Modifier.size(72.dp).background(AIBabyColors.AccentSoft, RoundedCornerShape(50))
                        .border(1.dp, AIBabyColors.Border, RoundedCornerShape(50)),
                        contentAlignment = Alignment.Center) {
                        Text("苗", fontSize = 28.sp, fontFamily = FontFamily.Serif, color = AIBabyColors.Primary)
                    }
                    Spacer(Modifier.width(16.dp))
                    Column(Modifier.weight(1f)) {
                        Text("宝宝小名", fontSize = 12.sp, color = AIBabyColors.TextSecondary,
                            modifier = Modifier.padding(bottom = 4.dp))
                        Box(Modifier.fillMaxWidth().background(AIBabyColors.Surface, RoundedCornerShape(8.dp))
                            .border(1.dp, AIBabyColors.Border, RoundedCornerShape(8.dp))
                            .padding(horizontal = 12.dp, vertical = 10.dp)) {
                            Text(name, fontSize = 15.sp)
                        }
                    }
                }
            }
            // Basic info card (design: add-form-card)
            item {
                Card(shape = RoundedCornerShape(14.dp),
                    colors = CardDefaults.cardColors(containerColor = AIBabyColors.Surface),
                    border = BorderStroke(1.dp, AIBabyColors.Border)) {
                    Column(Modifier.padding(16.dp)) {
                        EditFormRow("出生日期", birthDate)
                        HorizontalDivider(color = AIBabyColors.Border, modifier = Modifier.padding(vertical = 12.dp))
                        // Gender toggle (design: gender-toggle)
                        Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically) {
                            Text("性别", fontSize = 14.sp, color = AIBabyColors.TextSecondary)
                            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                                GenderChip("👧 女", selectedGender == "girl") { selectedGender = "girl" }
                                GenderChip("👦 男", selectedGender == "boy") { selectedGender = "boy" }
                            }
                        }
                        HorizontalDivider(color = AIBabyColors.Border, modifier = Modifier.padding(vertical = 12.dp))
                        EditFormRow("出生身长", "$height cm")
                        HorizontalDivider(color = AIBabyColors.Border, modifier = Modifier.padding(vertical = 12.dp))
                        EditFormRow("出生体重", "$weight kg")
                        HorizontalDivider(color = AIBabyColors.Border, modifier = Modifier.padding(vertical = 12.dp))
                        EditFormRow("血型", bloodType)
                    }
                }
            }
            // Mom info card (design: add-form-card)
            item {
                Spacer(Modifier.height(12.dp))
                Card(shape = RoundedCornerShape(14.dp),
                    colors = CardDefaults.cardColors(containerColor = AIBabyColors.Surface),
                    border = BorderStroke(1.dp, AIBabyColors.Border)) {
                    Column(Modifier.padding(16.dp)) {
                        EditFormRow("妈妈姓名", momName)
                        HorizontalDivider(color = AIBabyColors.Border, modifier = Modifier.padding(vertical = 12.dp))
                        EditFormRow("宝宝与妈妈的血缘关系", relation)
                    }
                }
            }
            // Save button (design: add-bottom-bar)
            item {
                Spacer(Modifier.height(24.dp))
                Button(onClick = onSave, modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(12.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = AIBabyColors.Primary)) {
                    Text("保存", fontSize = 15.sp, fontWeight = FontWeight.SemiBold,
                        modifier = Modifier.padding(vertical = 2.dp))
                }
                Spacer(Modifier.height(40.dp))
            }
        }
    }
}

@Composable
private fun EditFormRow(label: String, value: String) {
    Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween,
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
private fun GenderChip(label: String, isSelected: Boolean, onClick: () -> Unit) {
    Text(label, fontSize = 13.sp,
        color = if (isSelected) AIBabyColors.Primary else AIBabyColors.TextSecondary,
        modifier = Modifier
            .background(
                if (isSelected) AIBabyColors.Primary.copy(alpha = 0.12f) else AIBabyColors.Background,
                RoundedCornerShape(999.dp)
            )
            .clickable { onClick() }
            .padding(horizontal = 12.dp, vertical = 6.dp)
    )
}
