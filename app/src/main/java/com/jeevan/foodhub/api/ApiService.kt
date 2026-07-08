package com.jeevan.foodhub.api

import com.jeevan.foodhub.data.model.AddToCartRequest
import com.jeevan.foodhub.data.model.CartResponse
import com.jeevan.foodhub.data.model.Food
import com.jeevan.foodhub.data.model.LoginRequest
import com.jeevan.foodhub.data.model.LoginResponse
import com.jeevan.foodhub.data.model.Order
import com.jeevan.foodhub.data.model.PlaceOrderRequest
import com.jeevan.foodhub.data.model.RegisterRequest
import com.jeevan.foodhub.data.model.RegisterResponse
import com.jeevan.foodhub.data.model.Restaurant
import com.jeevan.foodhub.data.model.UpdateCartItemRequest
import retrofit2.http.Body
import retrofit2.http.DELETE
import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.PUT
import retrofit2.http.Path

interface ApiService {

    @POST("api/auth/login")
    suspend fun login(
        @Body request: LoginRequest
    ): LoginResponse


    @POST("api/users/register")
    suspend fun register(
        @Body request: RegisterRequest
    ): RegisterResponse
    @GET("api/restaurants")
    suspend fun getRestaurants(): List<Restaurant>
    @GET("api/restaurants/{id}")
    suspend fun getRestaurantById(
        @Path("id") id: Long
    ): Restaurant
    @GET("api/restaurants/{restaurantId}/foods")
    suspend fun getFoodsByRestaurant(
        @Path("restaurantId") restaurantId: Long
    ): List<Food>
    @POST("api/cart/items")
    suspend fun addToCart(
        @Body request: AddToCartRequest
    ): CartResponse
    @GET("api/cart")
    suspend fun getCart(): CartResponse
    @PUT("api/cart/items/{itemId}")
    suspend fun updateCartItem(
        @Path("itemId") itemId: Long,
        @Body request: UpdateCartItemRequest
    ): CartResponse

    @DELETE("api/cart/items/{itemId}")
    suspend fun removeCartItem(
        @Path("itemId") itemId: Long
    )

    @DELETE("api/cart")
    suspend fun clearCart()
    @POST("api/orders")
    suspend fun placeOrder(
        @Body request: PlaceOrderRequest
    ): Order

    @GET("api/orders")
    suspend fun getMyOrders(): List<Order>

    @GET("api/orders/{orderId}")
    suspend fun getOrderById(
        @Path("orderId") orderId: Long
    ): Order

    @DELETE("api/orders/{orderId}")
    suspend fun cancelOrder(
        @Path("orderId") orderId: Long
    )

}