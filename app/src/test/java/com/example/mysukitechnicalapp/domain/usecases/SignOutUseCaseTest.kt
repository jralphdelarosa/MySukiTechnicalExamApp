package com.example.mysukitechnicalapp.domain.usecases

import android.util.Log
import com.example.mysukitechnicalapp.domain.repository.AuthRepository
import com.example.mysukitechnicalapp.domain.usecase.auth.SignOutUseCase
import io.mockk.coEvery
import io.mockk.coVerify
import io.mockk.every
import io.mockk.mockk
import io.mockk.mockkStatic
import junit.framework.TestCase.assertEquals
import junit.framework.TestCase.assertTrue
import kotlinx.coroutines.test.runTest
import org.junit.Before
import kotlin.test.Test

/**
 * Created by John Ralph Dela Rosa on 9/29/2025.
 */
class SignOutUseCaseTest {

    private lateinit var useCase: SignOutUseCase
    private val repository: AuthRepository = mockk()

    @Before
    fun setup() {
        useCase = SignOutUseCase(repository)

        // Mock Android Log
        mockkStatic(Log::class)
        every { Log.d(any(), any()) } returns 0
        every { Log.e(any(), any()) } returns 0
    }

    @Test
    fun `given valid session when invoke is called then returns success`() = runTest {
        coEvery { repository.signOut() } returns Result.success(Unit)

        val result = useCase()

        assertTrue(result.isSuccess)
        coVerify { repository.signOut() }
    }

    @Test
    fun `given repository failure when invoke is called then returns failure`() = runTest {
        coEvery { repository.signOut() } returns Result.failure(Exception("Sign out failed"))

        val result = useCase()

        assertTrue(result.isFailure)
    }

    @Test
    fun `given repository throws exception when invoke is called then returns failure`() = runTest {
        coEvery { repository.signOut() } throws Exception("Network error")

        val result = useCase()

        assertTrue(result.isFailure)
        assertEquals("Network error", result.exceptionOrNull()?.message)
    }
}