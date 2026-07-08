package com.jeevan.foodhub.ui.order

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material3.Button
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.jeevan.foodhub.navigation.Screen

@Composable
fun OrderSuccessScreen(
    navController: NavController
) {

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),

        verticalArrangement = Arrangement.Center,

        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        Icon(
            imageVector = Icons.Default.CheckCircle,
            contentDescription = null,
            tint = Color(0xFF4CAF50)
        )

        Text(
            text = "Order Placed!",
            style = MaterialTheme.typography.headlineMedium
        )

        Text(
            text = "Your order has been placed successfully."
        )

        Button(
            onClick = {

                navController.navigate(Screen.Home.route) {

                    popUpTo(Screen.Home.route) {
                        inclusive = true
                    }

                }

            }
        ) {

            Text("Back to Home")

        }

    }

}