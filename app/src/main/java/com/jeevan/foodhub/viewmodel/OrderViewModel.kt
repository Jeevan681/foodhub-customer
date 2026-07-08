package com.jeevan.foodhub.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.jeevan.foodhub.data.model.Order
import com.jeevan.foodhub.data.repository.OrderRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class OrderViewModel(
    private val repository: OrderRepository
) : ViewModel() {

    private val _orders =
        MutableStateFlow<List<Order>>(emptyList())
    val orders: StateFlow<List<Order>> = _orders

    private val _loading =
        MutableStateFlow(false)
    val loading: StateFlow<Boolean> = _loading

    private val _message =
        MutableStateFlow("")
    val message: StateFlow<String> = _message

    private val _orderPlaced =
        MutableStateFlow(false)
    val orderPlaced: StateFlow<Boolean> = _orderPlaced

    fun placeOrder(
        address: String
    ) {

        viewModelScope.launch {

            _loading.value = true

            val result =
                repository.placeOrder(address)

            _loading.value = false

            result.onSuccess {

                _message.value =
                    "Order placed successfully"

                _orderPlaced.value = true

            }.onFailure {

                _message.value =
                    it.message ?: "Unable to place order"

            }

        }

    }

    fun loadOrders() {

        viewModelScope.launch {

            _loading.value = true

            val result =
                repository.getOrders()

            _loading.value = false

            result.onSuccess {

                _orders.value = it

            }.onFailure {

                _message.value =
                    it.message ?: "Unable to load orders"

            }

        }

    }

}