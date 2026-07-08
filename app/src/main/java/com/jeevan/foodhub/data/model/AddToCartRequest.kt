package com.jeevan.foodhub.data.model

data class AddToCartRequest(
    val foodId: Long,
    val quantity: Int
)