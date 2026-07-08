package com.jeevan.foodhub.api

import com.jeevan.foodhub.preferences.TokenManager
import okhttp3.OkHttpClient
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

class ApiProvider(
    tokenManager: TokenManager
) {

    private val client = OkHttpClient.Builder()
        .addInterceptor(
            AuthInterceptor(tokenManager)
        )
        .build()

    val api: ApiService = Retrofit.Builder()
        .baseUrl("http://10.0.2.2:8080/")
        .client(client)
        .addConverterFactory(GsonConverterFactory.create())
        .build()
        .create(ApiService::class.java)
}