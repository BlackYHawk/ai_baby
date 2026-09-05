package com.aibaby.components

import androidx.compose.runtime.Composable
import com.tencent.kuikly.compose.foundation.background
import com.tencent.kuikly.compose.foundation.border
import com.tencent.kuikly.compose.foundation.layout.*
import com.tencent.kuikly.compose.foundation.shape.RoundedCornerShape
import com.tencent.kuikly.compose.material3.Text
import com.tencent.kuikly.compose.ui.Alignment
import com.tencent.kuikly.compose.ui.Modifier
import com.tencent.kuikly.compose.ui.unit.dp
import com.aibaby.theme.AIBabyColors
import com.aibaby.theme.AIBabyType

/**
 * Simple text field replacement since Kuikly Compose doesn't have OutlinedTextField.
 * Displays a label and current value in a bordered box.
 */
@Composable
fun SimpleTextField(
    label: String,
    value: String,
    modifier: Modifier = Modifier
) {
    Column(modifier = modifier) {
        Text(label, style = AIBabyType.Meta, color = AIBabyColors.TextSecondary)
        Spacer(modifier = Modifier.height(5.dp))
        Box(
            modifier = Modifier.fillMaxWidth()
                .background(AIBabyColors.Surface, RoundedCornerShape(12.dp))
                .border(1.5.dp, AIBabyColors.Border, RoundedCornerShape(12.dp))
                .padding(horizontal = 14.dp, vertical = 12.dp)
        ) {
            Text(
                text = value.ifEmpty { "请输入$label" },
                style = AIBabyType.Body,
                color = if (value.isEmpty()) AIBabyColors.TextSecondary else AIBabyColors.TextPrimary
            )
        }
    }
}
