package com.aibaby.screens.vaccine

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
fun VaccineAddScreen(onBack: () -> Unit = {}, onSave: () -> Unit = {}) {
    var name by remember { mutableStateOf("") }
    var dose by remember { mutableStateOf("") }
    var date by remember { mutableStateOf("") }
    var batch by remember { mutableStateOf("") }
    var hospital by remember { mutableStateOf("") }
    var notes by remember { mutableStateOf("") }

    Column(Modifier.fillMaxSize().background(AIBabyColors.Background)) {
        StatusBar()
        Row(Modifier.fillMaxWidth().padding(horizontal = 20.dp, vertical = 8.dp),
            horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
            IconBtn("←") { onBack() }
            Text("添加疫苗", style = AIBabyType.Title)
            Text("保存", color = AIBabyColors.Primary, modifier = Modifier.clickable { onSave() }.padding(8.dp))
        }
        LazyColumn(Modifier.padding(24.dp), verticalArrangement = Arrangement.spacedBy(16.dp)) {
            item { SimpleTextField("疫苗名称", name) }
            item { SimpleTextField("针次", dose) }
            item { SimpleTextField("接种日期", date) }
            item { SimpleTextField("批次号", batch) }
            item { SimpleTextField("接种医院", hospital) }
            item { SimpleTextField("备注", notes) }
            item { Button(onClick = onSave, modifier = Modifier.fillMaxWidth(),
                colors = ButtonDefaults.buttonColors(containerColor = AIBabyColors.Primary)) { Text("保存") } }
        }
    }
}
