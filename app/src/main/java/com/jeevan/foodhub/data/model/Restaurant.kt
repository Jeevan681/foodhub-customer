package com.jeevan.foodhub.data.model

data class Restaurant(

    val id: Long,

    val name: String,

    val description: String?,

    val address: String?,

    val phone: String?,

    val imageUrl: String?,

    val isOpen: Boolean
)