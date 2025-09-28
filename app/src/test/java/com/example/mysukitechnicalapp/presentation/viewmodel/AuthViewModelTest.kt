package com.example.mysukitechnicalapp.presentation.viewmodel

import com.example.mysukitechnicalapp.data.remote.model.UserSession
import com.example.mysukitechnicalapp.domain.model.RegisterResult
import com.example.mysukitechnicalapp.domain.model.ValidationResult
import com.example.mysukitechnicalapp.domain.usecase.auth.LoginUseCase
import com.example.mysukitechnicalapp.domain.usecase.auth.SignUpUseCase
import com.example.mysukitechnicalapp.presentation.screen.auth.AuthViewModel
import io.mockk.coEvery
import io.mockk.coVerify
import io.mockk.mockk
import junit.framework.TestCase.assertEquals
import junit.framework.TestCase.assertFalse
import junit.framework.TestCase.assertNull
import junit.framework.TestCase.assertTrue
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.test.StandardTestDispatcher
import kotlinx.coroutines.test.advanceUntilIdle
import kotlinx.coroutines.test.resetMain
import kotlinx.coroutines.test.runTest
import kotlinx.coroutines.test.setMain
import org.junit.After
import org.junit.Before
import kotlin.test.Test

/**
 * Created by John Ralph Dela Rosa on 9/29/2025.
 */
@OptIn(ExperimentalCoroutinesApi::class)
class AuthViewModelTest {

    private lateinit var viewModel: AuthViewModel
    private val loginUseCase: LoginUseCase = mockk()
    private val signUpUseCase: SignUpUseCase = mockk()

    @Before
    fun setup() {
        Dispatchers.setMain(StandardTestDispatcher())
        viewModel = AuthViewModel(loginUseCase, signUpUseCase)
    }

    @After
    fun tearDown() {
        Dispatchers.resetMain()
    }

    // ---- LOGIN TESTS ----
    @Test
    fun `given valid credentials when login is called then updates loginState with success`() = runTest {
        val expectedSession = UserSession("access_token", "refresh_token")
        coEvery { loginUseCase("test@example.com", "password") } returns Result.success(expectedSession)

        viewModel.login("test@example.com", "password")
        advanceUntilIdle()

        assertTrue(viewModel.loginState?.isSuccess == true)
        assertEquals(expectedSession, viewModel.loginState?.getOrNull())
        assertFalse(viewModel.isLoading)
    }

    @Test
    fun `given invalid credentials when login is called then updates loginState with failure`() = runTest {
        coEvery { loginUseCase("test@example.com", "wrong") } returns Result.failure(Exception("Invalid credentials"))

        viewModel.login("test@example.com", "wrong")
        advanceUntilIdle()

        assertTrue(viewModel.loginState?.isFailure == true)
        assertFalse(viewModel.isLoading)
    }

    // ---- REGISTER TESTS ----
    @Test
    fun `given valid inputs when register is called then updates registerState with success`() = runTest {
        coEvery { signUpUseCase("new@example.com", "ValidPass1!") } returns RegisterResult.EmailConfirmationSent("Confirmation email sent")

        viewModel.register("new@example.com", "ValidPass1!", "ValidPass1!")
        advanceUntilIdle()

        assertTrue(viewModel.registerState is RegisterResult.EmailConfirmationSent)
        assertEquals("Confirmation email sent", (viewModel.registerState as RegisterResult.EmailConfirmationSent).message)

    }

    @Test
    fun `given mismatched passwords when register is called then does not call signUpUseCase`() = runTest {
        viewModel.register("new@example.com", "password123", "differentPassword")

        advanceUntilIdle()

        assertTrue(viewModel.confirmPasswordValidation is ValidationResult.Error)
        assertNull(viewModel.registerState)
        coVerify(exactly = 0) { signUpUseCase(any(), any()) }
    }

    @Test
    fun `given invalid email when register is called then sets emailValidation to error`() = runTest {
        viewModel.register("invalid-email", "Password1!", "Password1!")

        advanceUntilIdle()

        assertTrue(viewModel.emailValidation is ValidationResult.Error)
        assertNull(viewModel.registerState)
        coVerify(exactly = 0) { signUpUseCase(any(), any()) }
    }
}
