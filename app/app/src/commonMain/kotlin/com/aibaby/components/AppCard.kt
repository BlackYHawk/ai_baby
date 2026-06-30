package com.aibaby.components

import androidx.compose.runtime.Composable
import com.tencent.kuikly.compose.foundation.layout.Column
import com.tencent.kuikly.compose.foundation.layout.padding
import com.tencent.kuikly.compose.material3.Card
import com.tencent.kuikly.compose.material3.CardDefaults
import com.tencent.kuikly.compose.ui.Modifier
import com.tencent.kuikly.compose.ui.unit.dp
import com.aibaby.theme.AIBabyColors
import com.aibaby.theme.AIBabyShape

/**
 * Thin wrapper around Material3 [Card] that applies the app's surface
 * colour, card shape, and inner padding.
 */
@Composable
fun AppCard(content: @Composable () -> Unit) {
    Card(
        modifier = Modifier.padding(vertical = 4.dp),
        shape = AIBabyShape.Card,
        colors = CardDefaults.cardColors(containerColor = AIBabyColors.Surface),
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            content()
        }
    }
}
