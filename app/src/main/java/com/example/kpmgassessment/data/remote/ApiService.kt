package com.example.kpmgassessment.data.remote

import com.example.kpmgassessment.data.remote.dto.UserDto
import retrofit2.http.GET

interface ApiService {
    @GET("users")
    suspend fun getUsers(): List<UserDto>
}
