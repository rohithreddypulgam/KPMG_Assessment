package com.example.kpmgassessment

import com.example.kpmgassessment.data.remote.ApiService
import com.example.kpmgassessment.data.remote.dto.AddressDto
import com.example.kpmgassessment.data.remote.dto.CompanyDto
import com.example.kpmgassessment.data.remote.dto.UserDto
import com.example.kpmgassessment.data.repository.UserRepositoryImpl
import com.example.kpmgassessment.domain.model.Result
import io.mockk.coEvery
import io.mockk.mockk
import kotlinx.coroutines.flow.toList
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Test

class UserRepositoryTest {

    private lateinit var apiService: ApiService
    private lateinit var repository: UserRepositoryImpl

    @Before
    fun setUp() {
        apiService = mockk()
        repository = UserRepositoryImpl(apiService)
    }

    @Test
    fun `getUserProfile maps API UserDto response correctly`() = runTest {
        val userDto = UserDto(
            id = 1,
            name = "Rohith",
            username = "canna",
            email = "kpmg@mail.com",
            phone = "9876543210",
            website = "kpmg.org",
            company = CompanyDto("kpmg", "Test...", "test.."),
            address = AddressDto("adress", "123", "Hyderabad", "500085", null)
        )

        coEvery { apiService.getUsers() } returns listOf(userDto)

        val results = repository.getUserProfile().toList()

        assertEquals(2, results.size)
        assertTrue(results[0] is Result.Loading)
        assertTrue(results[1] is Result.Success)

        val successResult = results[1] as Result.Success
        assertEquals("Rohith", successResult.data.name)
        assertEquals("canna", successResult.data.username)
        assertEquals("kpmg@mail.com", successResult.data.email)
        assertEquals("Hyderabad", successResult.data.city)
    }

    @Test
    fun `getUserProfile handles empty user list error`() = runTest {
        coEvery { apiService.getUsers() } returns emptyList()

        val results = repository.getUserProfile().toList()

        assertTrue(results[1] is Result.Error)
        val errorResult = results[1] as Result.Error
        assertEquals("No customer record found", errorResult.message)
    }
}
