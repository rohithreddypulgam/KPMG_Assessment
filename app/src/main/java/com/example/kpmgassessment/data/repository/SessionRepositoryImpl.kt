package com.example.kpmgassessment.data.repository

import com.example.kpmgassessment.domain.model.Result
import com.example.kpmgassessment.domain.repository.SessionRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

class SessionRepositoryImpl : SessionRepository {

    private val _isLoggedIn = MutableStateFlow(false)
    override val isLoggedIn: StateFlow<Boolean> = _isLoggedIn.asStateFlow()

    override suspend fun login(username: String, password: String): Result<Boolean> {
        val trimmedUsername = username.trim()
        val trimmedPassword = password.trim()

        if (trimmedUsername.isEmpty()) {
            return Result.Error(IllegalArgumentException("Username is required"), "Username is required")
        }
        if (trimmedPassword.isEmpty()) {
            return Result.Error(IllegalArgumentException("Password is required"), "Password is required")
        }

        return if (trimmedUsername == "testuser" && trimmedPassword == "Password123") {
            _isLoggedIn.value = true
            Result.Success(true)
        } else {
            Result.Error(IllegalArgumentException("Invalid username or password"), "Invalid username or password")
        }
    }

    override suspend fun logout() {
        _isLoggedIn.value = false
    }
}
