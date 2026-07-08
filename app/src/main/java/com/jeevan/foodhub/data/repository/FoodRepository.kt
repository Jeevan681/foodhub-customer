package com.jeevan.foodhub.data.repository

import com.jeevan.foodhub.api.ApiService
import com.jeevan.foodhub.data.model.Food

class FoodRepository(
    private val api: ApiService
) {

    suspend fun getFoodsByRestaurant(
        restaurantId: Long
    ): Result<List<Food>> {

        return try {

            Result.success(
                api.getFoodsByRestaurant(restaurantId)
            )

        } catch (e: Exception) {

            Result.failure(e)

        }

    }
}