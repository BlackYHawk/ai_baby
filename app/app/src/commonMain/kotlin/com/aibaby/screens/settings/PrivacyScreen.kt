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
fun PrivacyScreen(onBack: () -> Unit = {}) {
    Column(Modifier.fillMaxSize().background(AIBabyColors.Background)) {
        StatusBar()
        Row(Modifier.fillMaxWidth().padding(horizontal = 20.dp, vertical = 8.dp),
            verticalAlignment = Alignment.CenterVertically) {
            IconBtn("←") { onBack() }
            Spacer(Modifier.width(12.dp))
            Text("隐私政策", style = AIBabyType.Title)
        }
        LazyColumn(Modifier.fillMaxSize().padding(horizontal = 20.dp)) {
            item {
                Text("隐私政策", style = AIBabyType.Title)
                Spacer(Modifier.height(16.dp))
                Text("更新日期：2025年1月1日", style = AIBabyType.Meta, color = AIBabyColors.TextSecondary)
                Spacer(Modifier.height(16.dp))
                Text("一、信息收集", style = AIBabyType.BodyStrong)
                Spacer(Modifier.height(8.dp))
                Text("我们收集您主动提供的信息，包括但不限于：注册信息、宝宝档案数据、健康记录等。", style = AIBabyType.Body)
                Spacer(Modifier.height(16.dp))
                Text("二、信息使用", style = AIBabyType.BodyStrong)
                Spacer(Modifier.height(8.dp))
                Text("我们使用收集的信息为您提供服务、改善用户体验、发送服务通知等。", style = AIBabyType.Body)
                Spacer(Modifier.height(16.dp))
                Text("三、信息保护", style = AIBabyType.BodyStrong)
                Spacer(Modifier.height(8.dp))
                Text("我们采用业界标准的安全措施保护您的个人信息安全。", style = AIBabyType.Body)
                Spacer(Modifier.height(28.dp))
            }
        }
    }
}
