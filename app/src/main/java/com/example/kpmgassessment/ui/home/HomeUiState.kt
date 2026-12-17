package com.example.kpmgassessment.ui.home

import com.example.kpmgassessment.domain.model.Account
import com.example.kpmgassessment.domain.model.User

data class HomeUiState(
    val isLoading: Boolean = true,
    val isRefreshing: Boolean = false,
    val user: User? = null,
    val accounts: List<Account> = emptyList(),
    val errorMessage: String? = null
)
