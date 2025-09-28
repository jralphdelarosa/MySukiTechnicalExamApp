package com.example.mysukitechnicalapp.presentation.utils

import com.example.mysukitechnicalapp.domain.model.ValidationResult
import junit.framework.TestCase.assertEquals
import junit.framework.TestCase.assertTrue
import kotlin.test.Test
import kotlin.test.assertFalse

/**
 * Created by John Ralph Dela Rosa on 9/29/2025.
 */
class ValidationUtilsTest {

    // ---------------- validateEmail ----------------
    @Test
    fun `given valid email when validateEmail is called then returns Success`() {
        val result = ValidationUtils.validateEmail("test@example.com")

        assertTrue(result is ValidationResult.Success)
    }

    @Test
    fun `given blank email when validateEmail is called then returns Error`() {
        val result = ValidationUtils.validateEmail("")

        assertTrue(result is ValidationResult.Error)
        val error = result as ValidationResult.Error
        assertEquals("Email is required", error.message)
    }

    @Test
    fun `given whitespace email when validateEmail is called then returns Error`() {
        val result = ValidationUtils.validateEmail("   ")

        assertTrue(result is ValidationResult.Error)
        val error = result as ValidationResult.Error
        assertEquals("Email is required", error.message)
    }

    @Test
    fun `given invalid email format when validateEmail is called then returns Error`() {
        val result = ValidationUtils.validateEmail("invalid-email")

        assertTrue(result is ValidationResult.Error)
        val error = result as ValidationResult.Error
        assertEquals("Invalid email format", error.message)
    }

    @Test
    fun `given email without at symbol when validateEmail is called then returns Error`() {
        val result = ValidationUtils.validateEmail("testexample.com")

        assertTrue(result is ValidationResult.Error)
        val error = result as ValidationResult.Error
        assertEquals("Invalid email format", error.message)
    }

    @Test
    fun `given email with spaces when validateEmail is called then returns Success if format valid`() {
        val result = ValidationUtils.validateEmail("  test@example.com  ")

        // Should trim and validate
        assertTrue(result is ValidationResult.Success)
    }

    // ---------------- validatePassword ----------------
    @Test
    fun `given valid strong password when validatePassword is called then returns Success`() {
        val result = ValidationUtils.validatePassword("StrongPass123!")

        assertTrue(result is ValidationResult.Success)
    }

    @Test
    fun `given blank password when validatePassword is called then returns Error`() {
        val result = ValidationUtils.validatePassword("")

        assertTrue(result is ValidationResult.Error)
        val error = result as ValidationResult.Error
        assertEquals("Password is required", error.message)
    }

    @Test
    fun `given password less than 8 characters when validatePassword is called then returns Error`() {
        val result = ValidationUtils.validatePassword("Short1!")

        assertTrue(result is ValidationResult.Error)
        val error = result as ValidationResult.Error
        assertEquals("Password must be at least 8 characters", error.message)
    }

    @Test
    fun `given password without uppercase when validatePassword is called then returns Error`() {
        val result = ValidationUtils.validatePassword("lowercase123!")

        assertTrue(result is ValidationResult.Error)
        val error = result as ValidationResult.Error
        assertEquals("Password must contain uppercase, lowercase, number, and special character", error.message)
    }

    @Test
    fun `given password without lowercase when validatePassword is called then returns Error`() {
        val result = ValidationUtils.validatePassword("UPPERCASE123!")

        assertTrue(result is ValidationResult.Error)
        val error = result as ValidationResult.Error
        assertEquals("Password must contain uppercase, lowercase, number, and special character", error.message)
    }

    @Test
    fun `given password without number when validatePassword is called then returns Error`() {
        val result = ValidationUtils.validatePassword("Password!")

        assertTrue(result is ValidationResult.Error)
        val error = result as ValidationResult.Error
        assertEquals("Password must contain uppercase, lowercase, number, and special character", error.message)
    }

    @Test
    fun `given password without special character when validatePassword is called then returns Error`() {
        val result = ValidationUtils.validatePassword("Password123")

        assertTrue(result is ValidationResult.Error)
        val error = result as ValidationResult.Error
        assertEquals("Password must contain uppercase, lowercase, number, and special character", error.message)
    }

    // ---------------- validateConfirmPassword ----------------
    @Test
    fun `given matching passwords when validateConfirmPassword is called then returns Success`() {
        val result = ValidationUtils.validateConfirmPassword("password123", "password123")

        assertTrue(result is ValidationResult.Success)
    }

    @Test
    fun `given blank confirm password when validateConfirmPassword is called then returns Error`() {
        val result = ValidationUtils.validateConfirmPassword("password123", "")

        assertTrue(result is ValidationResult.Error)
        val error = result as ValidationResult.Error
        assertEquals("Please confirm your password", error.message)
    }

    @Test
    fun `given non-matching passwords when validateConfirmPassword is called then returns Error`() {
        val result = ValidationUtils.validateConfirmPassword("password123", "different123")

        assertTrue(result is ValidationResult.Error)
        val error = result as ValidationResult.Error
        assertEquals("Passwords do not match", error.message)
    }

    // ---------------- getPasswordRequirements ----------------
    @Test
    fun `given empty password when getPasswordRequirements is called then returns all false requirements`() {
        val requirements = ValidationUtils.getPasswordRequirements("")

        assertEquals(5, requirements.size)
        requirements.forEach { requirement ->
            assertFalse(requirement.met)
        }
    }

    @Test
    fun `given valid strong password when getPasswordRequirements is called then returns all true requirements`() {
        val requirements = ValidationUtils.getPasswordRequirements("StrongPass123!")

        assertEquals(5, requirements.size)
        requirements.forEach { requirement ->
            assertTrue(requirement.met)
        }
    }

    @Test
    fun `given password with only lowercase when getPasswordRequirements is called then returns mixed requirements`() {
        val requirements = ValidationUtils.getPasswordRequirements("onlylowercase")

        assertEquals(5, requirements.size)

        // At least 8 characters - satisfied
        assertTrue(requirements[0].met)
        assertEquals("At least 8 characters", requirements[0].text)

        // Uppercase - not satisfied
        assertFalse(requirements[1].met)
        assertEquals("One uppercase letter", requirements[1].text)

        // Lowercase - satisfied
        assertTrue(requirements[2].met)
        assertEquals("One lowercase letter", requirements[2].text)

        // Number - not satisfied
        assertFalse(requirements[3].met)
        assertEquals("One number", requirements[3].text)

        // Special character - not satisfied
        assertFalse(requirements[4].met)
        assertEquals("One special character", requirements[4].text)
    }

    @Test
    fun `given short password when getPasswordRequirements is called then returns length requirement false`() {
        val requirements = ValidationUtils.getPasswordRequirements("Aa1!")

        assertEquals(5, requirements.size)

        // At least 8 characters - not satisfied
        assertFalse(requirements[0].met)

        // All other requirements satisfied
        assertTrue(requirements[1].met) // uppercase
        assertTrue(requirements[2].met) // lowercase
        assertTrue(requirements[3].met) // number
        assertTrue(requirements[4].met) // special
    }
}