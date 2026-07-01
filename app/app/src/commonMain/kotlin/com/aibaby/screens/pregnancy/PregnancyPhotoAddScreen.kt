package com.aibaby.screens.pregnancy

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
fun PregnancyPhotoAddScreen(onBack: () -> Unit = {}, onSave: () -> Unit = {}) {
    var selectedWeek by remember { mutableStateOf("第28周") }
    var date by remember { mutableStateOf("2026-05-08") }

    Column(Modifier.fillMaxSize().background(AIBabyColors.Background)) {
        StatusBar()
        // Header with save button (design: detail-header + save icon-btn)
        Row(Modifier.fillMaxWidth().padding(horizontal = 20.dp, vertical = 8.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                IconBtn("←") { onBack() }
                Spacer(Modifier.width(12.dp))
                Text("上传照片", style = AIBabyType.Title)
            }
            // Save button (design: btn-save-preg-photo)
            Box(Modifier.size(36.dp).background(AIBabyColors.Primary, RoundedCornerShape(999.dp))
                .clickable { onSave() }, contentAlignment = Alignment.Center) {
                Text("✓", fontSize = 16.sp, color = Color.White, fontWeight = FontWeight.SemiBold)
            }
        }
        LazyColumn(Modifier.fillMaxSize().padding(horizontal = 20.dp)) {
            item { Spacer(Modifier.height(8.dp)) }
            // Week selector (design: select#preg-photo-week)
            item {
                Text("选择孕周", fontSize = 12.sp, fontWeight = FontWeight.SemiBold,
                    color = AIBabyColors.TextSecondary, fontFamily = FontFamily.Monospace,
                    modifier = Modifier.padding(bottom = 6.dp))
                Box(Modifier.fillMaxWidth().background(AIBabyColors.Surface, RoundedCornerShape(12.dp))
                    .border(1.5.dp, AIBabyColors.Border, RoundedCornerShape(12.dp))
                    .padding(horizontal = 14.dp, vertical = 12.dp)) {
                    Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically) {
                        Text(selectedWeek, fontSize = 15.sp)
                        Text("▼", fontSize = 12.sp, color = AIBabyColors.TextSecondary)
                    }
                }
            }
            item { Spacer(Modifier.height(14.dp)) }
            // Date input (design: input#preg-photo-date)
            item {
                Text("记录日期", fontSize = 12.sp, fontWeight = FontWeight.SemiBold,
                    color = AIBabyColors.TextSecondary, fontFamily = FontFamily.Monospace,
                    modifier = Modifier.padding(bottom = 6.dp))
                Box(Modifier.fillMaxWidth().background(AIBabyColors.Surface, RoundedCornerShape(12.dp))
                    .border(1.5.dp, AIBabyColors.Border, RoundedCornerShape(12.dp))
                    .padding(horizontal = 14.dp, vertical = 12.dp)) {
                    Text(date, fontSize = 15.sp)
                }
            }
            item { Spacer(Modifier.height(16.dp)) }
            // Upload area (design: dashed border upload area)
            item {
                Box(Modifier.fillMaxWidth().border(2.dp, AIBabyColors.Border, RoundedCornerShape(12.dp))
                    .background(AIBabyColors.Surface, RoundedCornerShape(12.dp))
                    .clickable { }.padding(vertical = 40.dp, horizontal = 20.dp),
                    contentAlignment = Alignment.Center) {
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        Text("🖼", fontSize = 48.sp, color = AIBabyColors.TextSecondary)
                        Spacer(Modifier.height(8.dp))
                        Text("点击上传孕期照片", fontSize = 14.sp, color = AIBabyColors.TextSecondary)
                        Text("支持 JPG、PNG，最大 10MB", fontSize = 12.sp, color = AIBabyColors.TextSecondary)
                    }
                }
            }
            item { Spacer(Modifier.height(16.dp)) }
            // Action buttons (design: 拍照 + 相册选择)
            item {
                Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                    OutlinedButton(onClick = { }, modifier = Modifier.weight(1f),
                        shape = RoundedCornerShape(10.dp),
                        border = BorderStroke(1.dp, AIBabyColors.Border)) {
                        Text("拍照", fontSize = 14.sp)
                    }
                    Button(onClick = { }, modifier = Modifier.weight(1f),
                        shape = RoundedCornerShape(10.dp),
                        colors = ButtonDefaults.buttonColors(containerColor = AIBabyColors.Primary)) {
                        Text("相册选择", fontSize = 14.sp)
                    }
                }
            }
            item { Spacer(Modifier.height(40.dp)) }
        }
    }
}
