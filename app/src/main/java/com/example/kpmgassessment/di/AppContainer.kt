package com.example.kpmgassessment.di

import com.example.kpmgassessment.data.remote.ApiService
import com.example.kpmgassessment.data.repository.SessionRepositoryImpl
import com.example.kpmgassessment.data.repository.UserRepositoryImpl
import com.example.kpmgassessment.domain.repository.SessionRepository
import com.example.kpmgassessment.domain.repository.UserRepository
import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import java.util.concurrent.TimeUnit

class AppContainer {

    private val baseUrl = "https://jsonplaceholder.typicode.com/"

    private val loggingInterceptor = HttpLoggingInterceptor().apply {
        level = HttpLoggingInterceptor.Level.BODY
    }

    private val okHttpClient = OkHttpClient.Builder()
        .addInterceptor(loggingInterceptor)
        .connectTimeout(15, TimeUnit.SECONDS)
        .readTimeout(15, TimeUnit.SECONDS)
        .build()

    private val retrofit: Retrofit = Retrofit.Builder()
        .baseUrl(baseUrl)
        .client(okHttpClient)
        .addConverterFactory(GsonConverterFactory.create())
        .build()

    val apiService: ApiService by lazy {
        retrofit.create(ApiService::class.java)
    }

    val userRepository: UserRepository by lazy {
        UserRepositoryImpl(apiService)
    }

    val sessionRepository: SessionRepository by lazy {
        SessionRepositoryImpl()
    }
}
