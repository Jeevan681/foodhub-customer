package com.jeevan.foodhub.ui.home

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AccountCircle
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import com.jeevan.foodhub.navigation.Screen
import com.jeevan.foodhub.ui.components.SearchBar
import com.jeevan.foodhub.utils.AppContainer
import com.jeevan.foodhub.viewmodel.RestaurantViewModel
import com.jeevan.foodhub.viewmodel.RestaurantViewModelFactory

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeScreen(
    navController: NavController
) {

    val context = LocalContext.current

    val viewModel: RestaurantViewModel = viewModel(
        factory = RestaurantViewModelFactory(
            AppContainer.provideRestaurantRepository(context)
        )
    )
    val restaurants by viewModel.restaurants.collectAsState()
    val loading by viewModel.loading.collectAsState()
    val message by viewModel.message.collectAsState()

    Scaffold(

        topBar = {

            TopAppBar(

                title = {
                    Text("🍔 FoodHub")
                },

                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primary
                ),
                actions = {

                    IconButton(
                        onClick = {

                            navController.navigate(
                                Screen.Profile.route
                            )

                        }
                    ) {

                        Icon(
                            Icons.Default.AccountCircle,
                            contentDescription = null
                        )

                    }

                }

            )


        }

    ) { padding ->
        when {
            loading -> {
                Box(
                    modifier = Modifier.fillMaxSize(),
                    contentAlignment = Alignment.Center
                ) {
                    CircularProgressIndicator()
                }

            }
            message.isNotEmpty() -> {
                Box(
                    modifier = Modifier.fillMaxSize(),
                    contentAlignment = Alignment.Center
                ) {
                    Text(message)
                }
            }
            else -> {
                var search by remember { mutableStateOf("") }

                LazyColumn(
                    modifier = Modifier
                        .padding(padding)
                        .padding(horizontal = 16.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {

                    item {
                        SearchBar(
                            value = search,
                            onValueChange = {
                                search = it
                            }
                        )
                    }

                    item {
                        Spacer(modifier = Modifier.height(20.dp))
                    }

                    item {
                        Text(
                            text = "Categories",
                            style = MaterialTheme.typography.titleMedium
                        )
                    }

                    item {
                        Spacer(modifier = Modifier.height(8.dp))
                    }

                    item {
                        CategoriesRow()
                    }

                    item {
                        Spacer(modifier = Modifier.height(20.dp))
                    }

                    item {
                        Text(
                            text = "Popular Restaurants",
                            style = MaterialTheme.typography.titleLarge
                        )
                    }

                    item {
                        Spacer(modifier = Modifier.height(12.dp))
                    }

                    items(restaurants) { restaurant ->
                        RestaurantCard(
                            restaurant = restaurant,
                            onClick = {
                                navController.navigate(
                                    Screen.RestaurantDetail.createRoute(
                                        restaurant.id
                                    )
                                )
                            }
                        )
                    }
                }
                }

            }

        }

    }