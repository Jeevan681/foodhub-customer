package com.jeevan.foodhub.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.jeevan.foodhub.data.model.Restaurant
import com.jeevan.foodhub.data.repository.RestaurantRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class RestaurantViewModel(
    private val repository: RestaurantRepository
) : ViewModel(){

    // Restaurant List
    private val _restaurants = MutableStateFlow<List<Restaurant>>(emptyList())
    val restaurants: StateFlow<List<Restaurant>> = _restaurants

    // Single Restaurant
    private val _restaurant = MutableStateFlow<Restaurant?>(null)
    val restaurant: StateFlow<Restaurant?> = _restaurant

    // Loading
    private val _loading = MutableStateFlow(false)
    val loading: StateFlow<Boolean> = _loading

    // Error Message
    private val _message = MutableStateFlow("")
    val message: StateFlow<String> = _message

    init {
        loadRestaurants()
    }

    fun loadRestaurants() {

        viewModelScope.launch {

            _loading.value = true

            val result = repository.getRestaurants()

            _loading.value = false

            result.onSuccess {
                _restaurants.value = it
            }.onFailure {
                _message.value = it.message ?: "Unable to load restaurants"
            }
        }
    }

    fun loadRestaurant(id: Long) {

        viewModelScope.launch {

            _loading.value = true

            val result = repository.getRestaurantById(id)

            _loading.value = false

            result.onSuccess {
                _restaurant.value = it
            }.onFailure {
                _message.value = it.message ?: "Unable to load restaurant"
            }
        }
    }
}