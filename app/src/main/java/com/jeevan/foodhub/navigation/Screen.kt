package com.jeevan.foodhub.navigation

sealed class Screen(val route: String) {

    object Splash : Screen("splash")
    object Login : Screen("login")
    object Register : Screen("register")
    object Home : Screen("home")
    object RestaurantDetail : Screen("restaurant_detail/{restaurantId}") {

        fun createRoute(id: Long) =
            "restaurant_detail/$id"

    }
    object Cart : Screen("cart")
    object Checkout : Screen("checkout")

    object OrderSuccess : Screen("order_success")
    object Orders : Screen("orders")
    object Profile : Screen("profile")
}