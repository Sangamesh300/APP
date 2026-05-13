package com.example.santeprice.ui.components

import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import com.example.santeprice.model.Trend

@Composable
fun TrendBadge(trend: Trend) {
    val text = when (trend) {
        Trend.UP -> "Rising"
        Trend.DOWN -> "Falling"
        Trend.STABLE -> "Stable"
    }

    val color = when (trend) {
        Trend.UP -> MaterialTheme.colorScheme.primary
        Trend.DOWN -> MaterialTheme.colorScheme.error
        Trend.STABLE -> MaterialTheme.colorScheme.tertiary
    }

    AssistChip(
        onClick = {},
        label = { Text(text) },
        colors = AssistChipDefaults.assistChipColors(containerColor = color)
    )
}
