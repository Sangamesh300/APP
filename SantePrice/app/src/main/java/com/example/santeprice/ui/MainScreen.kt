package com.example.santeprice.ui

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.List
import androidx.compose.material.icons.filled.Calculate
import androidx.compose.material.icons.filled.Monitor
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.santeprice.data.repository.PriceRepository
import com.example.santeprice.model.PriceItem
import com.example.santeprice.ui.components.PriceBoard
import com.example.santeprice.ui.components.PriceCard
import com.example.santeprice.ui.components.ProfitCalculator

@Composable
fun MainScreen() {
    var selectedTab by remember { mutableIntStateOf(0) }
    val prices = PriceRepository.getTodayPrices()

    Scaffold(
        bottomBar = {
            NavigationBar(
                containerColor = MaterialTheme.colorScheme.surfaceVariant
            ) {
                NavigationBarItem(
                    selected = selectedTab == 0,
                    onClick = { selectedTab = 0 },
                    icon = { Icon(Icons.AutoMirrored.Filled.List, contentDescription = "Price Watch") },
                    label = { Text("Price Watch") }
                )
                NavigationBarItem(
                    selected = selectedTab == 1,
                    onClick = { selectedTab = 1 },
                    icon = { Icon(Icons.Default.Calculate, contentDescription = "Profit Calc") },
                    label = { Text("Profit Calc") }
                )
                NavigationBarItem(
                    selected = selectedTab == 2,
                    onClick = { selectedTab = 2 },
                    icon = { Icon(Icons.Default.Monitor, contentDescription = "Price Board") },
                    label = { Text("Price Board") }
                )
            }
        }
    ) { innerPadding ->
        Surface(
            modifier = Modifier
                .padding(innerPadding)
                .fillMaxSize(),
            color = MaterialTheme.colorScheme.background
        ) {
            when (selectedTab) {
                0 -> PriceWatchView(prices)
                1 -> ProfitCalculatorView(prices)
                2 -> PriceBoard(prices = prices)
            }
        }
    }
}

@Composable
fun PriceWatchView(prices: List<PriceItem>) {
    LazyColumn(modifier = Modifier.fillMaxSize().padding(16.dp)) {
        item {
            Text(
                "Market Price Watch",
                style = MaterialTheme.typography.headlineMedium,
                modifier = Modifier.padding(bottom = 16.dp)
            )
        }
        items(prices) { item ->
            PriceCard(item = item)
        }
    }
}

@Composable
fun ProfitCalculatorView(prices: List<PriceItem>) {
    Column(modifier = Modifier.fillMaxSize().padding(16.dp)) {
        Text(
            "Profit & RRP Calculator",
            style = MaterialTheme.typography.headlineMedium,
            modifier = Modifier.padding(bottom = 16.dp)
        )
        ProfitCalculator(prices = prices)
    }
}
