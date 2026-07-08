package com.jeevan.foodhub.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.jeevan.foodhub.data.repository.CartRepository

class CartViewModelFactory(
    private val repository: CartRepository
) : ViewModelProvider.Factory {

    @Suppress("UNCHECKED_CAST")
    override fun <T : ViewModel> create(
        modelClass: Class<T>
    ): T {

        if (modelClass.isAssignableFrom(CartViewModel::class.java)) {

            return CartViewModel(repository) as T

        }

        throw IllegalArgumentException("Unknown ViewModel")
    }
}