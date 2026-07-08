package com.jeevan.foodhub.data.model

data class CartResponse(

    val cartId: Long,

    val userId: Long,

    val items: List<CartItem>,

    val totalAmount: Double

)