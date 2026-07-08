package com.jeevan.foodhub.ui.home

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import coil.compose.AsyncImage
import com.jeevan.foodhub.navigation.Screen
import com.jeevan.foodhub.ui.components.PrimaryButton
import com.jeevan.foodhub.ui.food.FoodCard
import com.jeevan.foodhub.utils.AppContainer
import com.jeevan.foodhub.viewmodel.CartViewModel
import com.jeevan.foodhub.viewmodel.CartViewModelFactory
import com.jeevan.foodhub.viewmodel.FoodViewModel
import com.jeevan.foodhub.viewmodel.FoodViewModelFactory
import com.jeevan.foodhub.viewmodel.RestaurantViewModel
import com.jeevan.foodhub.viewmodel.RestaurantViewModelFactory

@Composable
fun RestaurantDetailScreen(
    navController: NavController,
    restaurantId: Long
) {

    val context = LocalContext.current

    val restaurantViewModel: RestaurantViewModel = viewModel(
        factory = RestaurantViewModelFactory(
            AppContainer.provideRestaurantRepository(context)
        )
    )

    val foodViewModel: FoodViewModel = viewModel(
        factory = FoodViewModelFactory(
            AppContainer.provideFoodRepository(context)
        )
    )

    val cartViewModel: CartViewModel = viewModel(
        factory = CartViewModelFactory(
            AppContainer.provideCartRepository(context)
        )
    )

    val restaurant by restaurantViewModel.restaurant.collectAsState()
    val foods by foodViewModel.foods.collectAsState()
    val cart by cartViewModel.cart.collectAsState()
    val loading by restaurantViewModel.loading.collectAsState()

    LaunchedEffect(restaurantId) {
        restaurantViewModel.loadRestaurant(restaurantId)
        foodViewModel.loadFoods(restaurantId)
        cartViewModel.loadCart()
    }

    if (loading) {
        CircularProgressIndicator()
        return
    }

    restaurant?.let { restaurant ->

        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {

            item {

                AsyncImage(
                    model = restaurant.imageUrl,
                    contentDescription = restaurant.name,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(240.dp),
                    contentScale = ContentScale.Crop
                )

                Spacer(modifier = Modifier.height(20.dp))

                Text(
                    text = restaurant.name,
                    style = MaterialTheme.typography.headlineLarge
                )

                Spacer(modifier = Modifier.height(8.dp))

                Text(
                    text = restaurant.description ?: "",
                    style = MaterialTheme.typography.bodyLarge
                )

                Spacer(modifier = Modifier.height(16.dp))

                Card(
                    modifier = Modifier.fillMaxWidth(),
                    elevation = CardDefaults.cardElevation(4.dp)
                ) {

                    Column(
                        modifier = Modifier.padding(16.dp)
                    ) {

                        Row(
                            verticalAlignment = Alignment.CenterVertically
                        ) {

                            Text(
                                if (restaurant.isOpen)
                                    "🟢 Open Now"
                                else
                                    "🔴 Closed",
                                style = MaterialTheme.typography.titleMedium
                            )

                        }

                        Spacer(modifier = Modifier.height(12.dp))

                        Text(
                            text = "📍 ${restaurant.address}",
                            style = MaterialTheme.typography.bodyLarge
                        )

                        Spacer(modifier = Modifier.height(8.dp))

                        Text(
                            text = "📞 ${restaurant.phone}",
                            style = MaterialTheme.typography.bodyLarge
                        )

                    }

                }

                Spacer(modifier = Modifier.height(24.dp))

                Text(
                    text = "Menu",
                    style = MaterialTheme.typography.headlineSmall
                )

                Spacer(modifier = Modifier.height(12.dp))
            }

            items(foods) { food ->

                val cartItem = cart?.items?.find {
                    it.foodId == food.id
                }

                val quantity = cartItem?.quantity ?: 0

                FoodCard(
                    food = food,
                    quantity = quantity,

                    onAdd = {
                        cartViewModel.addToCart(food.id)
                    },

                    onIncrease = {
                        cartItem?.let {
                            cartViewModel.increaseQuantity(
                                it.id,
                                it.quantity
                            )
                        }
                    },

                    onDecrease = {
                        cartItem?.let {
                            cartViewModel.decreaseQuantity(
                                it.id,
                                it.quantity
                            )
                        }
                    }
                )
            }

            if (cart != null && cart!!.items.isNotEmpty()) {

                item {

                    Spacer(modifier = Modifier.height(24.dp))

                    PrimaryButton(
                        text = "🛒 View Cart (${cart!!.items.size})",
                        onClick = {
                            navController.navigate(Screen.Cart.route)
                        }
                    )

                    Spacer(modifier = Modifier.height(24.dp))
                }
            }
        }
    }
}