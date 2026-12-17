package com.example.kpmgassessment.data.repository

import com.example.kpmgassessment.data.mock.MockAccountData
import com.example.kpmgassessment.data.remote.ApiService
import com.example.kpmgassessment.domain.model.Account
import com.example.kpmgassessment.domain.model.Result
import com.example.kpmgassessment.domain.model.User
import com.example.kpmgassessment.domain.repository.UserRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow

class UserRepositoryImpl(
    private val apiService: ApiService
) : UserRepository {

    override fun getUserProfile(): Flow<Result<User>> = flow {
        emit(Result.Loading)
        try {
            val users = apiService.getUsers()
            if (users.isNotEmpty()) {
                val dto = users.first()
                val user = User(
                    id = dto.id,
                    name = dto.name,
                    username = dto.username,
                    email = dto.email,
                    phone = dto.phone ?: "N/A",
                    companyName = dto.company?.name ?: "N/A",
                    city = dto.address?.city ?: "N/A"
                )
                emit(Result.Success(user))
            } else {
                emit(Result.Error(IllegalStateException("No customer record found")))
            }
        } catch (e: Exception) {
            emit(Result.Error(e, e.localizedMessage ?: "Failed to connect to retail server"))
        }
    }

    override fun getAccounts(): Flow<Result<List<Account>>> = flow {
        emit(Result.Loading)
        try {
            val accounts = MockAccountData.getAccounts()
            emit(Result.Success(accounts))
        } catch (e: Exception) {
            emit(Result.Error(e, "Failed to retrieve account summary"))
        }
    }
}
