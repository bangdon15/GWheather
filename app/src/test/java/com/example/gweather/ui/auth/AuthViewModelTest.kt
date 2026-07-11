package com.example.gweather.ui.auth

import com.example.gweather.data.local.UserDataStore
import io.mockk.coEvery
import io.mockk.coVerify
import io.mockk.every
import io.mockk.mockk
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.flowOf
import kotlinx.coroutines.test.StandardTestDispatcher
import kotlinx.coroutines.test.resetMain
import kotlinx.coroutines.test.runTest
import kotlinx.coroutines.test.setMain
import org.junit.After
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Test

@OptIn(ExperimentalCoroutinesApi::class)
class AuthViewModelTest {

    private val userDataStore: UserDataStore = mockk(relaxed = true)
    private lateinit var viewModel: AuthViewModel
    private val testDispatcher = StandardTestDispatcher()

    @Before
    fun setup() {
        Dispatchers.setMain(testDispatcher)
        viewModel = AuthViewModel(userDataStore)
    }

    @After
    fun tearDown() {
        Dispatchers.resetMain()
    }

    @Test
    fun `register with valid data calls dataStore and updates state`() = runTest {
        // Given
        val name = "Brandon"
        val email = "brandon@example.com"
        val pass = "password123"
        coEvery { userDataStore.saveUser(name, email, pass) } returns Unit

        // When
        viewModel.register(name, email, pass)
        testDispatcher.scheduler.advanceUntilIdle()

        // Then
        coVerify { userDataStore.saveUser(name, email, pass) }
        assertTrue(viewModel.uiState.value.registrationSuccess)
        assertEquals(null, viewModel.uiState.value.error)
    }

    @Test
    fun `register with empty fields sets error`() = runTest {
        // When
        viewModel.register("", "", "")
        
        // Then
        assertEquals("Please fill in all fields", viewModel.uiState.value.error)
        assertEquals(false, viewModel.uiState.value.registrationSuccess)
    }

    @Test
    fun `login with matching credentials updates state to success`() = runTest {
        // Given
        val email = "brandon@example.com"
        val pass = "password123"
        every { userDataStore.userEmail } returns flowOf(email)
        every { userDataStore.userPassword } returns flowOf(pass)

        // When
        viewModel.login(email, pass)
        testDispatcher.scheduler.advanceUntilIdle()

        // Then
        assertTrue(viewModel.uiState.value.loginSuccess)
        assertEquals(null, viewModel.uiState.value.error)
    }

    @Test
    fun `login with wrong credentials sets error`() = runTest {
        // Given
        every { userDataStore.userEmail } returns flowOf("brandon@example.com")
        every { userDataStore.userPassword } returns flowOf("correct_password")

        // When
        viewModel.login("brandon@example.com", "wrong_password")
        testDispatcher.scheduler.advanceUntilIdle()

        // Then
        assertEquals("Invalid email or password", viewModel.uiState.value.error)
        assertEquals(false, viewModel.uiState.value.loginSuccess)
    }
}
