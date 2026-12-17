package com.example.kpmgassessment

import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onNodeWithTag
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import com.example.kpmgassessment.data.repository.SessionRepositoryImpl
import com.example.kpmgassessment.ui.login.LoginScreen
import com.example.kpmgassessment.ui.login.LoginViewModel
import org.junit.Before
import org.junit.Rule
import org.junit.Test

class LoginScreenTest {

    @get:Rule
    val composeTestRule = createComposeRule()

    private lateinit var sessionRepository: SessionRepositoryImpl
    private lateinit var viewModel: LoginViewModel

    @Before
    fun setUp() {
        sessionRepository = SessionRepositoryImpl()
        viewModel = LoginViewModel(sessionRepository)
    }

    @Test
    fun loginScreen_displaysTitleAndInputFields() {
        composeTestRule.setContent {
            LoginScreen(viewModel = viewModel, onLoginSuccess = {})
        }

        composeTestRule.onNodeWithText("Welcome to KPMG Bank").assertIsDisplayed()
        composeTestRule.onNodeWithTag("UsernameTextField").assertIsDisplayed()
        composeTestRule.onNodeWithTag("PasswordTextField").assertIsDisplayed()
        composeTestRule.onNodeWithTag("LoginButton").assertIsDisplayed()
    }

    @Test
    fun loginScreen_emptyFields_showsValidationErrorsOnSubmit() {
        composeTestRule.setContent {
            LoginScreen(viewModel = viewModel, onLoginSuccess = {})
        }

        composeTestRule.onNodeWithTag("LoginButton").performClick()

        composeTestRule.onNodeWithTag("UsernameError").assertIsDisplayed()
        composeTestRule.onNodeWithTag("PasswordError").assertIsDisplayed()
    }
}
