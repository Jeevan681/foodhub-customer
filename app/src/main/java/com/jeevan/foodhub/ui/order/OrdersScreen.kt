package com.jeevan.foodhub.ui.order

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.jeevan.foodhub.utils.AppContainer
import com.jeevan.foodhub.viewmodel.OrderViewModel
import com.jeevan.foodhub.viewmodel.OrderViewModelFactory

@Composable
fun OrdersScreen() {

    val context = LocalContext.current

    val viewModel: OrderViewModel = viewModel(
        factory = OrderViewModelFactory(
            AppContainer.provideOrderRepository(context)
        )
    )

    val orders by viewModel.orders.collectAsState()

    LaunchedEffect(Unit) {
        viewModel.loadOrders()
    }

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {

        item {

            Text(
                "My Orders",
                style = MaterialTheme.typography.headlineMedium
            )

            Spacer(modifier = Modifier.height(16.dp))
        }

        items(orders) { order ->

            OrderCard(order)

            Spacer(modifier = Modifier.height(12.dp))

        }

    }

}