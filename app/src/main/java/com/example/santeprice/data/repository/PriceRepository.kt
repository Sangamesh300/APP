package com.example.santeprice.data.repository

import com.example.santeprice.model.PriceItem
import com.example.santeprice.model.Trend
import kotlin.random.Random

object PriceRepository {
    private val commodities = listOf(
        "Onion", "Tomato", "Potato", "Brinjal", 
        "Chilli", "Cabbage", "Cauliflower", "Ginger", 
        "Garlic", "Lemon"
    )

    fun getTodayPrices(): List<PriceItem> {
        return commodities.map { name ->
            val basePrice = when(name) {
                "Onion" -> 28.0
                "Tomato" -> 35.0
                "Potato" -> 22.0
                "Chilli" -> 45.0
                "Ginger" -> 120.0
                "Garlic" -> 150.0
                else -> 25.0
            }
            
            // Simulate slight variation from base price
            val variation = Random.nextDouble(-2.0, 5.0)
            val finalPrice = basePrice + variation
            
            val trend = when {
                variation > 1.5 -> Trend.UP
                variation < -0.5 -> Trend.DOWN
                else -> Trend.STABLE
            }

            PriceItem(name, Math.round(finalPrice * 100) / 100.0, trend)
        }
    }
}
