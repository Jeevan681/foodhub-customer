package com.jeevan.foodhub.data.model

data class OrderResponse(
    val orderId: Long,
    val userId: Long,
    val deliveryAddress: String,
    val totalAmount: Double,
    val status: String,
    val createdAt: String,
    val items: List<OrderItem>
)