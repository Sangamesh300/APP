package com.example.santeprice.ui.components

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.santeprice.model.PriceItem

@Composable
fun PriceCard(item: PriceItem) {
    Card(modifier = Modifier.fillMaxWidth().padding(vertical = 6.dp)) {
        Row(
            modifier = Modifier.fillMaxWidth().padding(16.dp),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Column {
                Text(item.name, style = MaterialTheme.typography.titleLarge)
                Text("Mandi Price: ₹${item.mandiPrice}")
            }
            TrendBadge(item.trend)
        }
    }
}
