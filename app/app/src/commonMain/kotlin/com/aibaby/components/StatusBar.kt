package com.aibaby.components

import androidx.compose.runtime.Composable
import com.tencent.kuikly.compose.foundation.layout.*
import com.tencent.kuikly.compose.material3.Text
import com.tencent.kuikly.compose.ui.Modifier
import com.tencent.kuikly.compose.ui.unit.dp
import com.tencent.kuikly.compose.ui.unit.sp
import com.aibaby.theme.AIBabyColors
import com.aibaby.theme.AIBabyType

@Composable
fun StatusBar() {
    Row(
        modifier = Modifier.fillMaxWidth().padding(top = 18.dp, start = 26.dp, end = 26.dp).height(29.dp),
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Text(text = "9:41", style = AIBabyType.MetaStrong)
        // Battery/signal icons omitted in Kuikly (no SVG support)
    }
}
