package com.jeevan.foodhub.ui.checkout

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import com.jeevan.foodhub.navigation.Screen
import com.jeevan.foodhub.ui.components.PrimaryButton
import com.jeevan.foodhub.ui.components.PrimaryTextField
import com.jeevan.foodhub.utils.AppContainer
import com.jeevan.foodhub.viewmodel.CartViewModel
import com.jeevan.foodhub.viewmodel.CartViewModelFactory
import com.jeevan.foodhub.viewmodel.OrderViewModel
import com.jeevan.foodhub.viewmodel.OrderViewModelFactory

@Composable
fun CheckoutScreen(
    navController: NavController
) {

    val context = LocalContext.current

    val cartViewModel: CartViewModel = viewModel(
        factory = CartViewModelFactory(
            AppContainer.provideCartRepository(context)
        )
    )

    val orderViewModel: OrderViewModel = viewModel(
        factory = OrderViewModelFactory(
            AppContainer.provideOrderRepository(context)
        )
    )

    val cart by cartViewModel.cart.collectAsState()
    val loading by orderViewModel.loading.collectAsState()
    val orderPlaced by orderViewModel.orderPlaced.collectAsState()

    var address by remember {
        mutableStateOf("")
    }

    LaunchedEffect(Unit) {
        cartViewModel.loadCart()
    }

    LaunchedEffect(orderPlaced) {

        if (orderPlaced) {

            navController.navigate(
                Screen.OrderSuccess.route
            ) {
                popUpTo(Screen.Cart.route) {
                    inclusive = true
                }
            }

        }

    }
    val message by orderViewModel.message.collectAsState()
    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),

        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {

        item {

            Text(
                text = "Checkout",
                style = MaterialTheme.typography.headlineMedium
            )

        }

        items(cart?.items ?: emptyList()) { item ->

            Column {

                Text(item.foodName)

                Text(
                    "₹${item.price} × ${item.quantity}"
                )

            }

        }

        item {

            Spacer(
                modifier = Modifier.height(12.dp)
            )

            Text(
                "Total: ₹${cart?.totalAmount ?: 0}"
            )

        }

        item {

            Spacer(
                modifier = Modifier.height(24.dp)
            )

            PrimaryTextField(
                value = address,
                onValueChange = {
                    address = it
                },
                label = "Delivery Address"
            )

        }
        item {

            if (message.isNotEmpty()) {

                Text(
                    text = message,
                    color = MaterialTheme.colorScheme.error
                )

            }

        }
        item {

            Spacer(
                modifier = Modifier.height(24.dp)
            )

            PrimaryButton(

                text = "Place Order",

                loading = loading,

                onClick = {

                    orderViewModel.placeOrder(
                        address
                    )

                }

            )

        }

    }

}