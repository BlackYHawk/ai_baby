package com.aibaby.components

import androidx.compose.runtime.Composable
import com.tencent.kuikly.compose.foundation.clickable
import com.tencent.kuikly.compose.foundation.layout.*
import com.tencent.kuikly.compose.material3.Text
import com.tencent.kuikly.compose.ui.Modifier
import com.tencent.kuikly.compose.ui.unit.dp
import com.aibaby.theme.AIBabyColors
import com.aibaby.theme.AIBabyType

@Composable
fun SectionHeader(title: String, action: String? = null, onAction: (() -> Unit)? = null) {
    Row(
        modifier = Modifier.fillMaxWidth().padding(bottom = 10.dp),
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Text(text = title, style = AIBabyType.Subtitle, color = AIBabyColors.TextPrimary)
        if (action != null) {
            Text(
                text = action,
                style = AIBabyType.Meta,
                color = AIBabyColors.Primary,
                modifier = Modifier.clickable { onAction?.invoke() }
            )
        }
    }
}
