package com.example.mysukitechnicalapp.domain.usecases

import com.example.mysukitechnicalapp.data.remote.model.UserSession
import com.example.mysukitechnicalapp.domain.repository.AuthRepository
import com.example.mysukitechnicalapp.domain.usecase.auth.LoginUseCase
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
class LoginUseCaseTest {

    private lateinit var useCase: LoginUseCase
    private val repository: AuthRepository = mockk()

    @Before
    fun setup() {
        useCase = LoginUseCase(repository)
    }

    @Test
    fun `given valid credentials when invoke is called then returns UserSession on success`() = runTest {
        val expectedSession = UserSession("access_token", "refresh_token")
        coEvery { repository.signIn("test@example.com", "password") } returns Result.success(expectedSession)

        val result = useCase("test@example.com", "password")

        assertTrue(result.isSuccess)
        assertEquals(expectedSession, result.getOrNull())
    }

    @Test
    fun `given invalid credentials when invoke is called then returns failure`() = runTest {
        coEvery { repository.signIn("test@example.com", "wrong") } returns Result.failure(Exception("Invalid credentials"))

        val result = useCase("test@example.com", "wrong")

        assertTrue(result.isFailure)
    }

    @Test
    fun `given repository throws exception when invoke is called then returns failure`() = runTest {
        coEvery { repository.signIn(any(), any()) } throws Exception("Network error")

        val result = useCase("test@example.com", "password")

        assertTrue(result.isFailure)
    }
}