package com.example.santeprice.ui.components

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import com.example.santeprice.model.PriceItem

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ProfitCalculator(prices: List<PriceItem>) {
    var selectedItem by remember { mutableStateOf<PriceItem?>(null) }
    var expanded by remember { mutableStateOf(false) }
    
    var transportCost by remember { mutableStateOf("5.0") }
    var wastePercent by remember { mutableStateOf("10.0") }
    var profitMargin by remember { mutableStateOf("10.0") }
    
    val mandiPrice = selectedItem?.mandiPrice ?: 0.0
    val transport = transportCost.toDoubleOrNull() ?: 0.0
    val waste = wastePercent.toDoubleOrNull() ?: 0.0
    val profit = profitMargin.toDoubleOrNull() ?: 0.0
    
    // Cost-plus algorithm with waste factor
    val wasteAmount = mandiPrice * (waste / 100.0)
    val totalCost = mandiPrice + transport + wasteAmount
    val rrp = totalCost + profit

    Column(verticalArrangement = Arrangement.spacedBy(16.dp)) {
        Text("Calculate Recommended Retail Price", style = MaterialTheme.typography.titleMedium)

        ExposedDropdownMenuBox(
            expanded = expanded,
            onExpandedChange = { expanded = !expanded }
        ) {
            OutlinedTextField(
                value = selectedItem?.name ?: "Select Commodity",
                onValueChange = {},
                readOnly = true,
                label = { Text("Commodity") },
                trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded = expanded) },
                modifier = Modifier.menuAnchor(type = ExposedDropdownMenuAnchorType.PrimaryNotEditable, enabled = true).fillMaxWidth()
            )
            ExposedDropdownMenu(
                expanded = expanded,
                onDismissRequest = { expanded = false }
            ) {
                prices.forEach { item ->
                    DropdownMenuItem(
                        text = { Text(item.name) },
                        onClick = {
                            selectedItem = item
                            expanded = false
                        }
                    )
                }
            }
        }

        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            OutlinedTextField(
                value = transportCost,
                onValueChange = { transportCost = it },
                label = { Text("Transport/kg") },
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal),
                modifier = Modifier.weight(1f)
            )
            OutlinedTextField(
                value = wastePercent,
                onValueChange = { wastePercent = it },
                label = { Text("Waste %") },
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal),
                modifier = Modifier.weight(1f)
            )
        }

        OutlinedTextField(
            value = profitMargin,
            onValueChange = { profitMargin = it },
            label = { Text("Desired Net Profit/kg") },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal),
            modifier = Modifier.fillMaxWidth()
        )

        if (selectedItem != null) {
            Card(
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.primaryContainer),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text("Financial Literacy Breakdown", style = MaterialTheme.typography.labelLarge)
                    Spacer(modifier = Modifier.height(8.dp))
                    Text("Mandi Price (Cost): ₹${mandiPrice}")
                    Text("Transport: +₹${transport}")
                    Text("Waste/Loss (at ${waste}%): +₹${"%.2f".format(wasteAmount)}")
                    HorizontalDivider(modifier = Modifier.padding(vertical = 4.dp))
                    Text("Total Cost Price: ₹${"%.2f".format(totalCost)}", style = MaterialTheme.typography.bodyMedium.copy(fontWeight = FontWeight.Bold))
                    Text("Your Net Profit: +₹${profit}", color = MaterialTheme.colorScheme.primary)
                    HorizontalDivider(modifier = Modifier.padding(vertical = 8.dp))
                    Text(
                        "Suggested RRP: ₹${"%.2f".format(rrp)}",
                        style = MaterialTheme.typography.headlineSmall,
                        color = MaterialTheme.colorScheme.primary,
                        fontWeight = FontWeight.ExtraBold
                    )
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(
                        "Gross Sale Value: ₹${"%.2f".format(rrp)} per kg",
                        style = MaterialTheme.typography.labelSmall
                    )
                }
            }
        }
    }
}
