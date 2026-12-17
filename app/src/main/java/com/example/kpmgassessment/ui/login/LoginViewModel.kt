package com.example.kpmgassessment.ui.login

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.example.kpmgassessment.domain.model.Result
import com.example.kpmgassessment.domain.repository.SessionRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class LoginViewModel(
    private val sessionRepository: SessionRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow(LoginUiState())
    val uiState: StateFlow<LoginUiState> = _uiState.asStateFlow()

    fun onUsernameChanged(username: String) {
        _uiState.update {
            it.copy(
                usernameInput = username,
                usernameError = null,
                errorMessage = null
            )
        }
    }

    fun onPasswordChanged(password: String) {
        _uiState.update {
            it.copy(
                passwordInput = password,
                passwordError = null,
                errorMessage = null
            )
        }
    }

    fun login() {
        val current = _uiState.value
        var hasError = false
        var usernameErr: String? = null
        var passwordErr: String? = null

        if (current.usernameInput.trim().isEmpty()) {
            usernameErr = "Username is required"
            hasError = true
        }

        if (current.passwordInput.trim().isEmpty()) {
            passwordErr = "Password is required"
            hasError = true
        }

        if (hasError) {
            _uiState.update {
                it.copy(
                    usernameError = usernameErr,
                    passwordError = passwordErr
                )
            }
            return
        }

        _uiState.update { it.copy(isLoading = true, errorMessage = null) }

        viewModelScope.launch {
            when (val result = sessionRepository.login(current.usernameInput, current.passwordInput)) {
                is Result.Success -> {
                    _uiState.update { it.copy(isLoading = false, isSuccess = true) }
                }
                is Result.Error -> {
                    _uiState.update {
                        it.copy(
                            isLoading = false,
                            errorMessage = result.message ?: "Invalid login credentials"
                        )
                    }
                }
                is Result.Loading -> {
                    _uiState.update { it.copy(isLoading = true) }
                }
            }
        }
    }

    fun resetState() {
        _uiState.value = LoginUiState()
    }

    class Factory(private val sessionRepository: SessionRepository) : ViewModelProvider.Factory {
        @Suppress("UNCHECKED_CAST")
        override fun <T : ViewModel> create(modelClass: Class<T>): T {
            return LoginViewModel(sessionRepository) as T
        }
    }
}
