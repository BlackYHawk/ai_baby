package com.aibaby.screens.baby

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
fun GrowthAddScreen(onBack: () -> Unit = {}, onSave: () -> Unit = {}) {
    var date by remember { mutableStateOf("") }
    var weight by remember { mutableStateOf("") }
    var height by remember { mutableStateOf("") }
    var headCircumference by remember { mutableStateOf("") }
    var notes by remember { mutableStateOf("") }

    Column(Modifier.fillMaxSize().background(AIBabyColors.Background)) {
        StatusBar()
        Row(Modifier.fillMaxWidth().padding(horizontal = 20.dp, vertical = 8.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically) {
            IconBtn("←") { onBack() }
            Text("添加记录", style = AIBabyType.Title)
            Text("保存", color = AIBabyColors.Primary, modifier = Modifier.clickable { onSave() }.padding(8.dp))
        }
        LazyColumn(Modifier.padding(24.dp), verticalArrangement = Arrangement.spacedBy(16.dp)) {
            item { SimpleTextField("日期", date) }
            item { SimpleTextField("体重 (kg)", weight) }
            item { SimpleTextField("身高 (cm)", height) }
            item { SimpleTextField("头围 (cm)", headCircumference) }
            item { SimpleTextField("备注", notes) }
            item {
                Button(onClick = onSave, modifier = Modifier.fillMaxWidth(),
                    colors = ButtonDefaults.buttonColors(containerColor = AIBabyColors.Primary)) { Text("保存") }
            }
        }
    }
}
