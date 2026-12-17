package com.example.kpmgassessment.domain.repository

import com.example.kpmgassessment.domain.model.Result
import kotlinx.coroutines.flow.StateFlow

interface SessionRepository {
    val isLoggedIn: StateFlow<Boolean>
    suspend fun login(username: String, password: String): Result<Boolean>
    suspend fun logout()
}
