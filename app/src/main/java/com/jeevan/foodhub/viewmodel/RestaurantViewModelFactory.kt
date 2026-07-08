package com.jeevan.foodhub.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.jeevan.foodhub.data.repository.RestaurantRepository

class RestaurantViewModelFactory(
    private val repository: RestaurantRepository
) : ViewModelProvider.Factory {

    @Suppress("UNCHECKED_CAST")
    override fun <T : ViewModel> create(
        modelClass: Class<T>
    ): T {

        if (modelClass.isAssignableFrom(RestaurantViewModel::class.java)) {

            return RestaurantViewModel(repository) as T

        }

        throw IllegalArgumentException("Unknown ViewModel")

    }
}