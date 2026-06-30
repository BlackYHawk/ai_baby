package com.aibaby.screens.settings

import androidx.compose.runtime.*
import com.tencent.kuikly.compose.foundation.*
import com.tencent.kuikly.compose.foundation.layout.*
import com.tencent.kuikly.compose.material3.*
import com.tencent.kuikly.compose.ui.*
import com.tencent.kuikly.compose.ui.unit.*
import com.aibaby.components.*
import com.aibaby.theme.*

@Composable
fun PrivacyPermissionsScreen(onBack: () -> Unit = {}) {
    var camera by remember { mutableStateOf(true) }
    var photos by remember { mutableStateOf(true) }
    var notifications by remember { mutableStateOf(true) }
    var location by remember { mutableStateOf(false) }

    Column(Modifier.fillMaxSize().background(AIBabyColors.Background)) {
        StatusBar()
        Row(Modifier.fillMaxWidth().padding(horizontal = 20.dp, vertical = 8.dp),
            verticalAlignment = Alignment.CenterVertically) {
            IconBtn("←") { onBack() }
            Spacer(Modifier.width(12.dp))
            Text("隐私权限", style = AIBabyType.Title)
        }
        Column(Modifier.padding(20.dp)) {
            Card(shape = AIBabyShape.Card, colors = CardDefaults.cardColors(containerColor = AIBabyColors.Surface),
                border = BorderStroke(1.dp, AIBabyColors.Border)) {
                Column(Modifier.fillMaxWidth()) {
                    PermissionRow("相机", "用于拍照记录", camera) { camera = it }
                    HorizontalDivider(color = AIBabyColors.Border)
                    PermissionRow("相册", "用于保存和选择照片", photos) { photos = it }
                    HorizontalDivider(color = AIBabyColors.Border)
                    PermissionRow("通知", "用于提醒和消息推送", notifications) { notifications = it }
                    HorizontalDivider(color = AIBabyColors.Border)
                    PermissionRow("位置", "用于查找附近医院", location) { location = it }
                }
            }
        }
    }
}

@Composable
private fun PermissionRow(label: String, desc: String, checked: Boolean, onCheckedChange: (Boolean) -> Unit) {
    Row(Modifier.fillMaxWidth().padding(14.dp, 12.dp),
        horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
        Column(Modifier.weight(1f)) {
            Text(label, style = AIBabyType.BodyStrong)
            Text(desc, style = AIBabyType.Meta, color = AIBabyColors.TextSecondary)
        }
        Switch(checked = checked, onCheckedChange = onCheckedChange)
    }
}
