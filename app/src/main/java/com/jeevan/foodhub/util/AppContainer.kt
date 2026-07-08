package com.jeevan.foodhub.utils

import android.content.Context
import com.jeevan.foodhub.api.ApiService
import com.jeevan.foodhub.api.RetrofitClient
import com.jeevan.foodhub.data.repository.AuthRepository
import com.jeevan.foodhub.data.repository.CartRepository
import com.jeevan.foodhub.data.repository.FoodRepository
import com.jeevan.foodhub.data.repository.OrderRepository
import com.jeevan.foodhub.data.repository.RestaurantRepository
import com.jeevan.foodhub.preferences.TokenManager

object AppContainer {

    private fun provideTokenManager(
        context: Context
    ): TokenManager {
        return TokenManager(context)
    }

    fun provideApi(
        context: Context
    ): ApiService {

        return RetrofitClient(
            provideTokenManager(context)
        ).api

    }

    fun provideAuthRepository(
        context: Context
    ): AuthRepository {

        return AuthRepository(
            provideApi(context),
            provideTokenManager(context)
        )

    }

    fun provideRestaurantRepository(
        context: Context
    ): RestaurantRepository {

        return RestaurantRepository(
            provideApi(context)
        )

    }

    fun provideFoodRepository(
        context: Context
    ): FoodRepository {

        return FoodRepository(
            provideApi(context)
        )

    }

    fun provideCartRepository(
        context: Context
    ): CartRepository {

        return CartRepository(
            provideApi(context)
        )

    }
    fun provideOrderRepository(
        context: Context
    ): OrderRepository {

        return OrderRepository(
            provideApi(context)
        )

    }

}