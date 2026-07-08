package com.jeevan.foodhub.data.repository

import com.jeevan.foodhub.api.ApiService
import com.jeevan.foodhub.data.model.LoginRequest
import com.jeevan.foodhub.data.model.LoginResponse
import com.jeevan.foodhub.data.model.RegisterRequest
import com.jeevan.foodhub.preferences.TokenManager
import retrofit2.HttpException

class AuthRepository(
    private val api: ApiService,
    private val tokenManager: TokenManager
) {

    suspend fun login(
        email: String,
        password: String
    ): Result<LoginResponse> {
        return try {
            val response = api.login(
                LoginRequest(email, password)
            )
            tokenManager.saveToken(response.token)
            Result.success(response)
        }catch (e: HttpException) {

            Result.failure(
                Exception("Invalid email or password")
            )

        } catch (e: Exception) {

            Result.failure(
                Exception("Unable to connect to server")
            )

        }
    }
    suspend fun register(
        name: String,
        email: String,
        password: String
    ): Result<String> {

        return try {

            val response = api.register(
                RegisterRequest(
                    name,
                    email,
                    password
                )
            )

            Result.success(response.message)

        } catch (e: Exception) {

            Result.failure(e)

        }
    }

    suspend fun logout() {
        tokenManager.clearToken()
    }

    val token = tokenManager.token
}