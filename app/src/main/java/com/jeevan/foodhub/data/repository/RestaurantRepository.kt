package com.jeevan.foodhub.data.repository

import com.jeevan.foodhub.api.ApiService
import com.jeevan.foodhub.data.model.Restaurant

class RestaurantRepository(
    private val api: ApiService
) {

    suspend fun getRestaurants(): Result<List<Restaurant>> {

        return try {

            Result.success(
                api.getRestaurants()
            )

        } catch (e: Exception) {

            Result.failure(e)

        }

    }

    suspend fun getRestaurantById(
        id: Long
    ): Result<Restaurant> {

        return try {

            Result.success(
                api.getRestaurantById(id)
            )

        } catch (e: Exception) {

            Result.failure(e)

        }

    }

}