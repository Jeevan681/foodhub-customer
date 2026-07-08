package com.jeevan.foodhub.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.jeevan.foodhub.data.repository.AuthRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class AuthViewModel(
    private val repository: AuthRepository
) : ViewModel() {

    private val _loading = MutableStateFlow(false)
    val loading: StateFlow<Boolean> = _loading
    private val _message = MutableStateFlow("")
    val message: StateFlow<String> = _message
    private val _loginSuccess = MutableStateFlow(false)
    val loginSuccess: StateFlow<Boolean> = _loginSuccess
    private val _registerSuccess = MutableStateFlow(false)
    val registerSuccess: StateFlow<Boolean> = _registerSuccess

    fun login(
        email: String,
        password: String
    ) {
        if (_loading.value) return
        _message.value = ""
        if (email.isBlank()) {
            _message.value = "Email is required"
            return
        }

        if (password.isBlank()) {
            _message.value = "Password is required"
            return
        }
        viewModelScope.launch {
            _loading.value = true
            val result = repository.login(email, password)
            _loading.value = false
            result.onSuccess {
                _message.value = it.message
                _loginSuccess.value = true
            }.onFailure {
                _message.value = it.message ?: "Login Failed"

            }
        }
    }
    fun register(
        name: String,
        email: String,
        password: String
    ) {

        if (_loading.value) return

        _message.value = ""
        if (name.isBlank()) {
            _message.value = "Name is required"
            return
        }
        if (email.isBlank()) {
            _message.value = "Email is required"
            return
        }
        if (password.length < 6) {
            _message.value = "Password must be at least 6 characters"
            return
        }
        viewModelScope.launch {
            _loading.value = true
            val result = repository.register(
                name,
                email,
                password
            )
            _loading.value = false
            result.onSuccess {
                _message.value = it
                _registerSuccess.value = true
            }.onFailure {
                _message.value = it.message ?: "Registration Failed"
            }
        }
    }
    fun logout() {
        viewModelScope.launch {
            repository.logout()
            _loginSuccess.value = false
        }
    }
}