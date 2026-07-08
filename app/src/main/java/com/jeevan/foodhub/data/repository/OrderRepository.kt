package com.jeevan.foodhub.data.repository

import com.jeevan.foodhub.api.ApiService
import com.jeevan.foodhub.data.model.Order
import com.jeevan.foodhub.data.model.PlaceOrderRequest

class OrderRepository(
    private val api: ApiService
) {

    suspend fun placeOrder(
        address: String
    ): Result<Order> {

        return try {

            Result.success(

                api.placeOrder(
                    PlaceOrderRequest(address)
                )

            )

        } catch (e: Exception) {

            Result.failure(e)

        }

    }

    suspend fun getOrders(): Result<List<Order>> {

        return try {

            Result.success(
                api.getMyOrders()
            )

        } catch (e: Exception) {

            Result.failure(e)

        }

    }

}