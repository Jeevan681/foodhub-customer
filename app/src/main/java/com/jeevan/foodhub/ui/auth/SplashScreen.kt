package com.jeevan.foodhub.ui.auth

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.jeevan.foodhub.navigation.Screen
import com.jeevan.foodhub.preferences.TokenManager
import kotlinx.coroutines.delay

@Composable
fun SplashScreen(
    navController: NavController
) {

    val context = LocalContext.current
    val tokenManager = TokenManager(context)

    LaunchedEffect(Unit) {

        delay(1500)

        val token = tokenManager.getToken()

        if (token.isNullOrEmpty()) {

            navController.navigate(Screen.Login.route) {
                popUpTo(Screen.Splash.route) {
                    inclusive = true
                }
            }

        } else {

            navController.navigate(Screen.Home.route) {
                popUpTo(Screen.Splash.route) {
                    inclusive = true
                }
            }

        }
    }

    Box(
        modifier = Modifier.fillMaxSize(),
        contentAlignment = Alignment.Center
    ) {

        Text(
            text = "🍔 FoodHub",
            fontSize = 34.sp,
            fontWeight = FontWeight.Bold,
            color = MaterialTheme.colorScheme.primary
        )

    }
}