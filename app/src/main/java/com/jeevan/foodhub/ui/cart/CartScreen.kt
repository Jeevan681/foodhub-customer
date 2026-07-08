package com.jeevan.foodhub.ui.cart

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import com.jeevan.foodhub.navigation.Screen
import com.jeevan.foodhub.utils.AppContainer
import com.jeevan.foodhub.viewmodel.CartViewModel
import com.jeevan.foodhub.viewmodel.CartViewModelFactory

@Composable
fun CartScreen(navController: NavController) {

    val context = LocalContext.current

    val viewModel: CartViewModel = viewModel(
        factory = CartViewModelFactory(
            AppContainer.provideCartRepository(context)
        )
    )

    val cart by viewModel.cart.collectAsState()

    LaunchedEffect(Unit) {
        viewModel.loadCart()
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {

        Text(
            "My Cart",
            style = MaterialTheme.typography.headlineMedium
        )

        Spacer(modifier = Modifier.height(16.dp))

        LazyColumn(
            modifier = Modifier.weight(1f)
        ) {

            items(cart?.items ?: emptyList()) {

                CartItemCard(it)

                Spacer(modifier = Modifier.height(12.dp))

            }

        }

        Text(
            "Total : ₹${cart?.totalAmount?.toInt() ?: 0}",
            style = MaterialTheme.typography.titleLarge
        )

        Spacer(modifier = Modifier.height(16.dp))

        Button(
            onClick = {
                navController.navigate(
                    Screen.Checkout.route
                )
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Proceed To Checkout")
        }

    }

}