package com.jeevan.foodhub.data.model

data class OrderItem(
    val id: Long,
    val foodId: Long,
    val foodName: String,
    val quantity: Int,
    val price: Double,
    val subtotal: Double
)