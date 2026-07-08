package com.jeevan.foodhub.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.jeevan.foodhub.data.repository.FoodRepository

class FoodViewModelFactory(
    private val repository: FoodRepository
) : ViewModelProvider.Factory {

    @Suppress("UNCHECKED_CAST")
    override fun <T : ViewModel> create(
        modelClass: Class<T>
    ): T {

        if (modelClass.isAssignableFrom(FoodViewModel::class.java)) {

            return FoodViewModel(repository) as T

        }

        throw IllegalArgumentException("Unknown ViewModel")

    }
}