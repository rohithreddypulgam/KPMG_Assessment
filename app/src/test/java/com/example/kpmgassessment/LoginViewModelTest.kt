package com.example.kpmgassessment

import com.example.kpmgassessment.domain.model.Result
import com.example.kpmgassessment.domain.repository.SessionRepository
import com.example.kpmgassessment.ui.login.LoginViewModel
import com.example.kpmgassessment.util.MainDispatcherRule
import io.mockk.coEvery
import io.mockk.mockk
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Rule
import org.junit.Test

@OptIn(ExperimentalCoroutinesApi::class)
class LoginViewModelTest {

    @get:Rule
    val mainDispatcherRule = MainDispatcherRule()

    private lateinit var sessionRepository: SessionRepository
    private lateinit var viewModel: LoginViewModel

    @Before
    fun setUp() {
        sessionRepository = mockk(relaxed = true)
        viewModel = LoginViewModel(sessionRepository)
    }

    @Test
    fun `login with valid credentials updates state to success`() = runTest {
        coEvery { sessionRepository.login("testuser", "Password123") } returns Result.Success(true)

        viewModel.onUsernameChanged("testuser")
        viewModel.onPasswordChanged("Password123")
        viewModel.login()

        val state = viewModel.uiState.value
        assertTrue(state.isSuccess)
        assertFalse(state.isLoading)
        assertNull(state.errorMessage)
    }

    @Test
    fun `login with empty username produces validation error`() = runTest {
        viewModel.onUsernameChanged("")
        viewModel.onPasswordChanged("Password123")
        viewModel.login()

        val state = viewModel.uiState.value
        assertEquals("Username is required", state.usernameError)
        assertFalse(state.isSuccess)
    }

    @Test
    fun `login with empty password produces validation error`() = runTest {
        viewModel.onUsernameChanged("testuser")
        viewModel.onPasswordChanged("")
        viewModel.login()

        val state = viewModel.uiState.value
        assertEquals("Password is required", state.passwordError)
        assertFalse(state.isSuccess)
    }

    @Test
    fun `login with invalid credentials produces error message`() = runTest {
        coEvery {
            sessionRepository.login("wronguser", "wrongpass")
        } returns Result.Error(IllegalArgumentException("Invalid username or password"), "Invalid username or password")

        viewModel.onUsernameChanged("wronguser")
        viewModel.onPasswordChanged("wrongpass")
        viewModel.login()

        val state = viewModel.uiState.value
        assertEquals("Invalid username or password", state.errorMessage)
        assertFalse(state.isSuccess)
        assertFalse(state.isLoading)
    }
}
