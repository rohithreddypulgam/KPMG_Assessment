package com.example.kpmgassessment.ui.home

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.example.kpmgassessment.domain.model.Result
import com.example.kpmgassessment.domain.repository.UserRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class HomeViewModel(
    private val userRepository: UserRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow(HomeUiState())
    val uiState: StateFlow<HomeUiState> = _uiState.asStateFlow()

    init {
        loadData()
    }

    fun loadData(isRefresh: Boolean = false) {
        if (isRefresh) {
            _uiState.update { it.copy(isRefreshing = true, errorMessage = null) }
        } else {
            _uiState.update { it.copy(isLoading = true, errorMessage = null) }
        }

        viewModelScope.launch {
            combine(
                userRepository.getUserProfile(),
                userRepository.getAccounts()
            ) { userResult, accountsResult ->
                Pair(userResult, accountsResult)
            }.collect { (userRes, accRes) ->
                when {
                    userRes is Result.Loading || accRes is Result.Loading -> {
                        if (!isRefresh) {
                            _uiState.update { it.copy(isLoading = true) }
                        }
                    }
                    userRes is Result.Error -> {
                        _uiState.update {
                            it.copy(
                                isLoading = false,
                                isRefreshing = false,
                                errorMessage = userRes.message ?: "Failed to fetch customer profile"
                            )
                        }
                    }
                    accRes is Result.Error -> {
                        _uiState.update {
                            it.copy(
                                isLoading = false,
                                isRefreshing = false,
                                errorMessage = accRes.message ?: "Failed to fetch accounts summary"
                            )
                        }
                    }
                    userRes is Result.Success && accRes is Result.Success -> {
                        _uiState.update {
                            it.copy(
                                isLoading = false,
                                isRefreshing = false,
                                user = userRes.data,
                                accounts = accRes.data,
                                errorMessage = null
                            )
                        }
                    }
                }
            }
        }
    }

    class Factory(private val userRepository: UserRepository) : ViewModelProvider.Factory {
        @Suppress("UNCHECKED_CAST")
        override fun <T : ViewModel> create(modelClass: Class<T>): T {
            return HomeViewModel(userRepository) as T
        }
    }
}
