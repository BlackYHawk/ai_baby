package com.aibaby.screens.settings

import com.tencent.kuikly.compose.foundation.*
import com.tencent.kuikly.compose.foundation.layout.*
import com.tencent.kuikly.compose.foundation.lazy.LazyColumn
import com.tencent.kuikly.compose.material3.*
import androidx.compose.runtime.*
import com.tencent.kuikly.compose.ui.*
import com.tencent.kuikly.compose.ui.unit.*
import com.aibaby.components.*
import com.aibaby.theme.*

@Composable
fun PrivacyScreen(onBack: () -> Unit = {}) {
    Column(Modifier.fillMaxSize().background(AIBabyColors.Background)) {
        StatusBar()
        // Header (design: detail-header)
        Row(Modifier.fillMaxWidth().padding(horizontal = 20.dp, vertical = 8.dp),
            verticalAlignment = Alignment.CenterVertically) {
            IconBtn("←") { onBack() }
            Spacer(Modifier.width(12.dp))
            Text("隐私政策", style = AIBabyType.Title)
        }
        // Content (design: policy-content with 5 sections)
        LazyColumn(Modifier.fillMaxSize().padding(horizontal = 20.dp)) {
            item {
                PrivacySection("信息收集",
                    "孕妈伴侣严格遵守相关法律法规，在您使用本应用时，我们仅收集为您提供服务所必需的信息，包括：孕期信息（末次月经日期、预产期、产检记录等）、宝宝信息（出生日期、发育记录、疫苗接种信息等）、以及您主动填写的健康数据。")
            }
            item {
                PrivacySection("信息使用",
                    "您的个人信息仅用于提供精准的孕期跟踪服务、宝宝发育评估、提醒推送及健康资讯推荐。我们不会将您的个人信息出售给任何第三方，亦不会将其用于与本服务无关的商业目的。")
            }
            item {
                PrivacySection("信息保护",
                    "我们采用行业标准的安全措施保护您的数据，包括数据加密存储、访问权限控制。如发生安全事件，我们将依法及时通知您，并采取应急处置措施。")
            }
            item {
                PrivacySection("您的权利",
                    "您有权随时查看、导出、更正或删除您的个人数据。如需注销账号或删除全部数据，请联系客服。我们将在15个工作日内完成处理。")
            }
            item {
                PrivacySection("未成年人保护",
                    "本应用面向孕期用户及0-6岁儿童家长。我们承诺严格保护未成年人个人信息，不收集不满14周岁儿童的个人信息。")
            }
            item {
                Spacer(Modifier.height(16.dp))
                Text("孕妈伴侣 v1.0 · 更新日期：2026年1月1日",
                    fontSize = 12.sp, color = AIBabyColors.TextSecondary)
                Spacer(Modifier.height(40.dp))
            }
        }
    }
}

@Composable
private fun PrivacySection(title: String, content: String) {
    Spacer(Modifier.height(8.dp))
    Text(title, style = AIBabyType.BodyStrong)
    Spacer(Modifier.height(8.dp))
    Text(content, style = AIBabyType.Body, lineHeight = 1.6.sp)
    Spacer(Modifier.height(16.dp))
}
