package com.jeevan.foodhub.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.jeevan.foodhub.data.model.Food
import com.jeevan.foodhub.data.repository.FoodRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class FoodViewModel(
    private val repository: FoodRepository
) : ViewModel() {

    private val _foods = MutableStateFlow<List<Food>>(emptyList())
    val foods: StateFlow<List<Food>> = _foods

    private val _loading = MutableStateFlow(false)
    val loading: StateFlow<Boolean> = _loading

    private val _message = MutableStateFlow("")
    val message: StateFlow<String> = _message

    fun loadFoods(
        restaurantId: Long
    ) {

        viewModelScope.launch {

            _loading.value = true

            val result = repository.getFoodsByRestaurant(
                restaurantId
            )

            _loading.value = false

            result.onSuccess {
                _foods.value = it
            }.onFailure {
                _message.value =
                    it.message ?: "Unable to load foods"
            }

        }

    }
}