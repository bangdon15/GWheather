package com.example.gweather.ui.dashboard

import com.example.gweather.data.local.UserDataStore
import com.example.gweather.data.repository.WeatherRepository
import com.example.gweather.util.TimeProvider
import io.mockk.*
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.flowOf
import kotlinx.coroutines.test.StandardTestDispatcher
import kotlinx.coroutines.test.resetMain
import kotlinx.coroutines.test.runTest
import kotlinx.coroutines.test.setMain
import org.junit.After
import org.junit.Assert.assertEquals
import org.junit.Before
import org.junit.Test
import java.util.*

@OptIn(ExperimentalCoroutinesApi::class)
class DashboardViewModelTest {

    private val repository: WeatherRepository = mockk(relaxed = true)
    private val userDataStore: UserDataStore = mockk(relaxed = true)
    private val timeProvider: TimeProvider = mockk(relaxed = true)
    private lateinit var viewModel: DashboardViewModel
    private val testDispatcher = StandardTestDispatcher()

    @Before
    fun setup() {
        Dispatchers.setMain(testDispatcher)
        
        // Default mocks to allow initialization
        every { userDataStore.userName } returns flowOf("Test User")
        every { userDataStore.userEmail } returns flowOf("test@example.com")
        every { userDataStore.getHistoryForUser(any()) } returns flowOf(emptyList())
    }

    @After
    fun tearDown() {
        Dispatchers.resetMain()
    }

    @Test
    fun `when time is 8AM greeting should be Good Morning`() = runTest {
        // Given
        every { timeProvider.getCurrentHour() } returns 8

        // When
        viewModel = DashboardViewModel(repository, userDataStore, timeProvider)
        testDispatcher.scheduler.advanceUntilIdle()

        // Then
        assertEquals("Good Morning,", viewModel.uiState.value.greeting)
        assertEquals(false, viewModel.uiState.value.isNight)
    }

    @Test
    fun `when time is 8PM greeting should be Good Evening and isNight true`() = runTest {
        // Given
        every { timeProvider.getCurrentHour() } returns 20

        // When
        viewModel = DashboardViewModel(repository, userDataStore, timeProvider)
        testDispatcher.scheduler.advanceUntilIdle()

        // Then
        assertEquals("Good Evening,", viewModel.uiState.value.greeting)
        assertEquals(true, viewModel.uiState.value.isNight)
    }

    @Test
    fun `onTabSelected updates selectedTabIndex`() = runTest {
        // Given
        viewModel = DashboardViewModel(repository, userDataStore, timeProvider)
        
        // When
        viewModel.onTabSelected(1)
        
        // Then
        assertEquals(1, viewModel.uiState.value.selectedTabIndex)
    }
}
