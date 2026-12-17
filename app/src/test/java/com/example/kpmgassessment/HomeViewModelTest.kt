package com.example.kpmgassessment

import com.example.kpmgassessment.data.mock.MockAccountData
import com.example.kpmgassessment.domain.model.Result
import com.example.kpmgassessment.domain.model.User
import com.example.kpmgassessment.domain.repository.UserRepository
import com.example.kpmgassessment.ui.home.HomeViewModel
import com.example.kpmgassessment.util.MainDispatcherRule
import io.mockk.every
import io.mockk.mockk
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.flowOf
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertNull
import org.junit.Before
import org.junit.Rule
import org.junit.Test

@OptIn(ExperimentalCoroutinesApi::class)
class HomeViewModelTest {

    @get:Rule
    val mainDispatcherRule = MainDispatcherRule()

    private lateinit var userRepository: UserRepository
    private lateinit var viewModel: HomeViewModel

    private val fakeUser = User(
        id = 1,
        name = "Rohith",
        username = "canna",
        email = "kpmg@mail.com",
        phone = "1-770-736-8031",
        companyName = "kpmg",
        city = "Hyderabad"
    )

    private val fakeAccounts = MockAccountData.getAccounts()

    @Before
    fun setUp() {
        userRepository = mockk()
    }

    @Test
    fun `init loads user profile and accounts successfully`() = runTest {
        every { userRepository.getUserProfile() } returns flowOf(Result.Success(fakeUser))
        every { userRepository.getAccounts() } returns flowOf(Result.Success(fakeAccounts))

        viewModel = HomeViewModel(userRepository)

        val state = viewModel.uiState.value
        assertFalse(state.isLoading)
        assertNull(state.errorMessage)
        assertNotNull(state.user)
        assertEquals("Rohith", state.user?.name)
        assertEquals(3, state.accounts.size)
    }

    @Test
    fun `init handles user profile API failure gracefully`() = runTest {
        every { userRepository.getUserProfile() } returns flowOf(Result.Error(RuntimeException("API Server Down"), "Network connection failed"))
        every { userRepository.getAccounts() } returns flowOf(Result.Success(fakeAccounts))

        viewModel = HomeViewModel(userRepository)

        val state = viewModel.uiState.value
        assertFalse(state.isLoading)
        assertEquals("Network connection failed", state.errorMessage)
    }
}
