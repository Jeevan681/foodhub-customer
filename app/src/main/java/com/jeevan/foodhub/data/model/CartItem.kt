package com.jeevan.foodhub.data.model

data class CartItem(

    val id: Long,

    val foodId: Long,

    val foodName: String,

    val price: Double,

    val quantity: Int,

    val subtotal: Double

)