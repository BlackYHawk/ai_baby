package com.aibaby.screens.settings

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
fun ProfileInfoScreen(onBack: () -> Unit = {}, onSave: () -> Unit = {}) {
    var nickname by remember { mutableStateOf("") }
    var phone by remember { mutableStateOf("") }

    Column(Modifier.fillMaxSize().background(AIBabyColors.Background)) {
        StatusBar()
        Row(Modifier.fillMaxWidth().padding(horizontal = 20.dp, vertical = 8.dp),
            horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
            IconBtn("←") { onBack() }
            Text("个人信息", style = AIBabyType.Title)
            Text("保存", color = AIBabyColors.Primary, modifier = Modifier.clickable { onSave() }.padding(8.dp))
        }
        LazyColumn(Modifier.padding(24.dp), verticalArrangement = Arrangement.spacedBy(16.dp)) {
            item {
                Column(Modifier.fillMaxWidth(), horizontalAlignment = Alignment.CenterHorizontally) {
                    Box(Modifier.size(80.dp).background(AIBabyColors.AccentSoft, com.tencent.kuikly.compose.foundation.shape.RoundedCornerShape(1000.dp))
                        .border(1.dp, AIBabyColors.Border, com.tencent.kuikly.compose.foundation.shape.RoundedCornerShape(1000.dp)),
                        contentAlignment = Alignment.Center) { Text("📷", fontSize = 28.sp) }
                    Spacer(Modifier.height(8.dp))
                    Text("更换头像", style = AIBabyType.Meta, color = AIBabyColors.Primary)
                }
            }
            item { SimpleTextField("昵称", nickname) }
            item { SimpleTextField("手机号", phone) }
        }
    }
}
