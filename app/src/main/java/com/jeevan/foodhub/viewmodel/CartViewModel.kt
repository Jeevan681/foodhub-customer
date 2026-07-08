package com.jeevan.foodhub.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.jeevan.foodhub.data.model.CartResponse
import com.jeevan.foodhub.data.repository.CartRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class CartViewModel(
    private val repository: CartRepository
) : ViewModel() {

    private val _cart = MutableStateFlow<CartResponse?>(null)
    val cart: StateFlow<CartResponse?> = _cart

    private val _loading = MutableStateFlow(false)
    val loading: StateFlow<Boolean> = _loading

    private val _message = MutableStateFlow("")
    val message: StateFlow<String> = _message

    fun loadCart() {

        viewModelScope.launch {

            _loading.value = true

            val result = repository.getCart()

            _loading.value = false

            result.onSuccess {
                _cart.value = it
            }.onFailure {
                _message.value =
                    it.message ?: "Unable to load cart"
            }

        }

    }

    fun addToCart(
        foodId: Long,
        quantity: Int = 1
    ) {

        viewModelScope.launch {

            _loading.value = true

            val result = repository.addToCart(
                foodId,
                quantity
            )

            _loading.value = false

            result.onSuccess {

                _cart.value = it

                _message.value = "Added to cart"

                loadCart()

            }.onFailure {

                _message.value =
                    it.message ?: "Unable to add item"

            }

        }

    }

    fun increaseQuantity(
        itemId: Long,
        quantity: Int
    ) {

        viewModelScope.launch {

            val result = repository.updateQuantity(
                itemId,
                quantity + 1
            )

            result.onSuccess {

                _cart.value = it

            }.onFailure {

                _message.value =
                    it.message ?: "Unable to update cart"

            }

        }

    }

    fun decreaseQuantity(
        itemId: Long,
        quantity: Int
    ) {

        viewModelScope.launch {

            if (quantity > 1) {

                val result = repository.updateQuantity(
                    itemId,
                    quantity - 1
                )

                result.onSuccess {

                    _cart.value = it

                }.onFailure {

                    _message.value =
                        it.message ?: "Unable to update cart"

                }

            } else {

                val result = repository.removeItem(itemId)

                result.onSuccess {

                    loadCart()

                }.onFailure {

                    _message.value =
                        it.message ?: "Unable to remove item"

                }

            }

        }

    }

}