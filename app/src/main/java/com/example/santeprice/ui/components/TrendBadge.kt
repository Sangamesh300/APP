package com.example.santeprice.ui.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.TrendingDown
import androidx.compose.material.icons.automirrored.filled.TrendingFlat
import androidx.compose.material.icons.automirrored.filled.TrendingUp
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.santeprice.model.Trend

@Composable
fun TrendBadge(trend: Trend) {
    val (text, icon, colors) = when (trend) {
        Trend.UP -> Triple("Rising", Icons.AutoMirrored.Filled.TrendingUp, Color(0xFFE8F5E9) to Color(0xFF2E7D32))
        Trend.DOWN -> Triple("Falling", Icons.AutoMirrored.Filled.TrendingDown, Color(0xFFFFEBEE) to Color(0xFFC62828))
        Trend.STABLE -> Triple("Stable", Icons.AutoMirrored.Filled.TrendingFlat, Color(0xFFF5F5F5) to Color(0xFF616161))
    }

    Surface(
        color = colors.first,
        shape = MaterialTheme.shapes.small,
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(4.dp)
        ) {
            Icon(
                imageVector = icon,
                contentDescription = null,
                tint = colors.second,
                modifier = Modifier.size(16.dp)
            )
            Text(
                text = text,
                style = MaterialTheme.typography.labelMedium,
                color = colors.second,
                fontWeight = FontWeight.Bold
            )
        }
    }
}
