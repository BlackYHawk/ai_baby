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
fun BabyInfoEditScreen(babyId: String? = null, onBack: () -> Unit = {}, onSave: () -> Unit = {}) {
    var name by remember { mutableStateOf("") }
    var birthDate by remember { mutableStateOf("") }
    var gender by remember { mutableStateOf("") }
    var weight by remember { mutableStateOf("") }
    var height by remember { mutableStateOf("") }

    Column(Modifier.fillMaxSize().background(AIBabyColors.Background)) {
        StatusBar()
        Row(Modifier.fillMaxWidth().padding(horizontal = 20.dp, vertical = 8.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically) {
            IconBtn("←") { onBack() }
            Text(if (babyId != null) "编辑宝宝" else "添加宝宝", style = AIBabyType.Title)
            Text("保存", color = AIBabyColors.Primary, modifier = Modifier.clickable { onSave() }.padding(8.dp))
        }
        LazyColumn(Modifier.padding(24.dp), verticalArrangement = Arrangement.spacedBy(16.dp)) {
            item { SimpleTextField("宝宝昵称", name) }
            item { SimpleTextField("出生日期", birthDate) }
            item { SimpleTextField("性别", gender) }
            item { SimpleTextField("体重(kg)", weight) }
            item { SimpleTextField("身高(cm)", height) }
        }
    }
}
