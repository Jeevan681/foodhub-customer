package com.jeevan.foodhub.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.jeevan.foodhub.ui.auth.LoginScreen
import com.jeevan.foodhub.ui.auth.RegisterScreen
import com.jeevan.foodhub.ui.auth.SplashScreen
import com.jeevan.foodhub.ui.cart.CartScreen
import com.jeevan.foodhub.ui.checkout.CheckoutScreen
import com.jeevan.foodhub.ui.home.HomeScreen
import com.jeevan.foodhub.ui.home.RestaurantDetailScreen
import com.jeevan.foodhub.ui.order.OrderSuccessScreen
import com.jeevan.foodhub.ui.order.OrdersScreen
import com.jeevan.foodhub.ui.profile.ProfileScreen

@Composable
fun NavGraph() {

    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = Screen.Splash.route
    ) {

        composable(Screen.Splash.route) {

            SplashScreen(navController)

        }

        composable(Screen.Login.route) {

            LoginScreen(navController)

        }

        composable(Screen.Register.route) {

            RegisterScreen(navController)

        }

        composable(Screen.Home.route) {

            HomeScreen(navController)

        }
        composable(
            route = Screen.RestaurantDetail.route
        ) { backStackEntry ->

            val restaurantId = backStackEntry.arguments
                ?.getString("restaurantId")
                ?.toLong() ?: 0L

            RestaurantDetailScreen(
                navController = navController,
                restaurantId = restaurantId
            )

        }
        composable(Screen.Cart.route) {
            CartScreen(
                navController = navController
            )
        }
        composable(Screen.Checkout.route) {
            CheckoutScreen(navController)
        }

        composable(Screen.OrderSuccess.route) {
            OrderSuccessScreen(navController)
        }
        composable(Screen.Orders.route) {
            OrdersScreen()
        }
        composable(Screen.Profile.route) {

            ProfileScreen(navController)

        }
    }

}