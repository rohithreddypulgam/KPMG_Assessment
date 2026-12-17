package com.example.kpmgassessment.ui.login

data class LoginUiState(
    val usernameInput: String = "",
    val passwordInput: String = "",
    val usernameError: String? = null,
    val passwordError: String? = null,
    val errorMessage: String? = null,
    val isLoading: Boolean = false,
    val isSuccess: Boolean = false
)
