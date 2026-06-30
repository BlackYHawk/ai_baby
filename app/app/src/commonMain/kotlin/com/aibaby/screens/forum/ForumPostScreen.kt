package com.aibaby.screens.forum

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
fun ForumPostScreen(onBack: () -> Unit = {}, onPost: () -> Unit = {}) {
    var title by remember { mutableStateOf("") }
    var content by remember { mutableStateOf("") }
    var selectedCategory by remember { mutableStateOf("闲聊") }
    val categories = listOf("备孕", "孕期", "产后", "闲聊")

    Column(Modifier.fillMaxSize().background(AIBabyColors.Background)) {
        StatusBar()
        Row(Modifier.fillMaxWidth().padding(horizontal = 20.dp, vertical = 8.dp),
            horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
            IconBtn("←") { onBack() }
            Text("发帖", style = AIBabyType.Title)
            Text("发布", color = AIBabyColors.Primary, modifier = Modifier.clickable { onPost() }.padding(8.dp))
        }
        LazyColumn(Modifier.padding(24.dp), verticalArrangement = Arrangement.spacedBy(16.dp)) {
            item {
                Text("分类", style = AIBabyType.Meta, color = AIBabyColors.TextSecondary)
                Spacer(Modifier.height(8.dp))
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    categories.forEach { cat ->
                        Box(Modifier.background(if (cat == selectedCategory) AIBabyColors.Primary else AIBabyColors.Surface, RoundedCornerShape(1000.dp))
                            .clickable { selectedCategory = cat }.padding(horizontal = 14.dp, vertical = 6.dp)) {
                            Text(cat, style = AIBabyType.Meta, color = if (cat == selectedCategory) AIBabyColors.OnPrimary else AIBabyColors.TextSecondary)
                        }
                    }
                }
            }
            item { SimpleTextField("标题", title) }
            item { SimpleTextField("内容", content) }
            item { Button(onClick = onPost, modifier = Modifier.fillMaxWidth()) { Text("发布") } }
        }
    }
}
