package com.jeevan.foodhub.data.model

data class Food(

    val id: Long,

    val name: String,

    val description: String?,

    val price: Double,

    val imageUrl: String?,

    val available: Boolean,

    val category: String,

    val restaurantId: Long,

    val restaurantName: String
)