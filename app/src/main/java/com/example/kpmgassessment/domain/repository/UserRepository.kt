package com.example.kpmgassessment.domain.repository

import com.example.kpmgassessment.domain.model.Account
import com.example.kpmgassessment.domain.model.Result
import com.example.kpmgassessment.domain.model.User
import kotlinx.coroutines.flow.Flow

interface UserRepository {
    fun getUserProfile(): Flow<Result<User>>
    fun getAccounts(): Flow<Result<List<Account>>>
}
