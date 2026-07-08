package com.jeevan.foodhub.data.repository

import com.jeevan.foodhub.api.ApiService
import com.jeevan.foodhub.data.model.AddToCartRequest
import com.jeevan.foodhub.data.model.CartResponse
import com.jeevan.foodhub.data.model.UpdateCartItemRequest

class CartRepository(
    private val api: ApiService
) {

    suspend fun addToCart(
        foodId: Long,
        quantity: Int
    ): Result<CartResponse> {

        return try {

            Result.success(
                api.addToCart(
                    AddToCartRequest(foodId, quantity)
                )
            )

        } catch (e: Exception) {

            Result.failure(e)

        }

    }

    suspend fun getCart(): Result<CartResponse> {

        return try {

            Result.success(api.getCart())

        } catch (e: Exception) {

            Result.failure(e)

        }

    }

    suspend fun updateQuantity(
        itemId: Long,
        quantity: Int
    ): Result<CartResponse> {

        return try {

            Result.success(
                api.updateCartItem(
                    itemId,
                    UpdateCartItemRequest(quantity)
                )
            )

        } catch (e: Exception) {

            Result.failure(e)

        }

    }

    suspend fun removeItem(
        itemId: Long
    ): Result<Unit> {

        return try {

            api.removeCartItem(itemId)

            Result.success(Unit)

        } catch (e: Exception) {

            Result.failure(e)

        }

    }

}