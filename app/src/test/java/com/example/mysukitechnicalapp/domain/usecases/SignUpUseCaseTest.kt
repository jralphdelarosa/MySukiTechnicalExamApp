package com.example.mysukitechnicalapp.domain.usecases

import com.example.mysukitechnicalapp.domain.model.RegisterResult
import com.example.mysukitechnicalapp.domain.repository.AuthRepository
import com.example.mysukitechnicalapp.domain.usecase.auth.SignUpUseCase
import io.mockk.coEvery
import io.mockk.mockk
import junit.framework.TestCase.assertEquals
import junit.framework.TestCase.assertTrue
import kotlinx.coroutines.test.runTest
import org.junit.Before
import kotlin.test.Test

/**
 * Created by John Ralph Dela Rosa on 9/29/2025.
 */
class SignUpUseCaseTest {

    private lateinit var useCase: SignUpUseCase
    private val repository: AuthRepository = mockk()

    @Before
    fun setup() {
        useCase = SignUpUseCase(repository)
    }

    @Test
    fun `given valid credentials when invoke is called then returns EmailConfirmationSent on success`() = runTest {
        coEvery { repository.signUp("test@example.com", "password") } returns Result.success(Unit)

        val result = useCase("test@example.com", "password")

        assertTrue(result is RegisterResult.EmailConfirmationSent)
        val confirmationResult = result as RegisterResult.EmailConfirmationSent
        assertTrue(confirmationResult.message.contains("test@example.com"))
    }

    @Test
    fun `given repository failure when invoke is called then returns Error`() = runTest {
        val exception = Exception("Email already exists")
        coEvery { repository.signUp("test@example.com", "password") } returns Result.failure(exception)

        val result = useCase("test@example.com", "password")

        assertTrue(result is RegisterResult.Error)
        val errorResult = result as RegisterResult.Error
        assertEquals(exception, errorResult.error)
    }

    @Test
    fun `given repository throws exception when invoke is called then returns Error`() = runTest {
        val exception = Exception("Network error")
        coEvery { repository.signUp(any(), any()) } throws exception

        val result = useCase("test@example.com", "password")

        assertTrue(result is RegisterResult.Error)
        val errorResult = result as RegisterResult.Error
        assertEquals(exception, errorResult.error)
    }
}