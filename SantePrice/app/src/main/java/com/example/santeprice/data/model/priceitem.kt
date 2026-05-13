package com.example.santeprice.model

data class PriceItem(
    val name: String,
    val mandiPrice: Double,
    val trend: Trend
)

enum class Trend {
    UP, DOWN, STABLE
}