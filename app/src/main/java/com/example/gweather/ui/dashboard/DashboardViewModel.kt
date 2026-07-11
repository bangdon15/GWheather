package com.example.gweather.ui.dashboard

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.gweather.data.local.UserDataStore
import com.example.gweather.data.model.HistoryRecord
import com.example.gweather.data.repository.WeatherRepository
import com.example.gweather.util.DefaultTimeProvider
import com.example.gweather.util.TimeProvider
import kotlinx.coroutines.Job
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import java.text.SimpleDateFormat
import java.util.*

data class DashboardUiState(
    val selectedTabIndex: Int = 0,
    val historyItems: List<HistoryRecord> = emptyList(),
    val userName: String = "",
    val greeting: String = "Welcome,",
    val userEmail: String = "",
    val isNight: Boolean = false,
    val currentCity: String = "Detecting...",
    val country: String = "",
    val temperature: String = "--",
    val weatherDescription: String = "",
    val weatherMain: String = "",
    val sunrise: String = "--:--",
    val sunset: String = "--:--",
    val isLoading: Boolean = false,
    val error: String? = null,
    val currentRecord: HistoryRecord? = null
)

class DashboardViewModel(
    private val repository: WeatherRepository,
    private val userDataStore: UserDataStore,
    private val timeProvider: TimeProvider = DefaultTimeProvider()
) : ViewModel() {
    private val _uiState = MutableStateFlow(DashboardUiState())
    val uiState: StateFlow<DashboardUiState> = _uiState.asStateFlow()

    private var historyJob: Job? = null

    init {
        updateGreeting()
        loadUserData()
    }

    fun onTabSelected(index: Int) {
        _uiState.update { it.copy(selectedTabIndex = index) }
    }

    private fun updateGreeting() {
        val hour = timeProvider.getCurrentHour()
        val greeting = when {
            hour in 6..11 -> "Good Morning,"
            hour in 12..17 -> "Good Afternoon,"
            else -> "Good Evening,"
        }
        val isNight = hour >= 18 || hour < 6
        _uiState.update { it.copy(greeting = greeting, isNight = isNight) }
    }

    fun fetchWeatherByLocation(lat: Double, lon: Double) {
        viewModelScope.launch {
            _uiState.update { it.copy(isLoading = true, error = null) }
            repository.getWeatherByLocation(lat, lon).fold(
                onSuccess = { response ->
                    val timeFormat = SimpleDateFormat("hh:mm a", Locale.getDefault())
                    val currentTime = timeFormat.format(Date(timeProvider.getCurrentTimeMillis()))
                    val sunriseTime = timeFormat.format(Date(response.sys.sunrise * 1000))
                    val sunsetTime = timeFormat.format(Date(response.sys.sunset * 1000))
                    val weatherDesc = response.weather.firstOrNull()?.description ?: ""
                    val weatherMain = response.weather.firstOrNull()?.main ?: ""
                    
                    val isNight = timeProvider.getCurrentHour() >= 18 ||
                            timeProvider.getCurrentHour() < 6

                    val historyRecord = HistoryRecord(
                        cityName = response.name,
                        country = response.sys.country,
                        temperature = "${response.main.temp.toInt()}°C",
                        weatherMain = weatherMain,
                        weatherDescription = weatherDesc.replaceFirstChar { it.uppercase() },
                        isNight = isNight,
                        timeLabel = currentTime
                    )

                    val currentEmail = _uiState.value.userEmail
                    val updatedHistory = if (currentEmail.isNotEmpty()) {
                        val lastFetchedTime = _uiState.value.historyItems.firstOrNull()?.timeLabel
                        if (lastFetchedTime != currentTime) {
                            val newHistory = (listOf(historyRecord) +
                                    _uiState.value.historyItems).take(50)
                            userDataStore.saveHistory(currentEmail, newHistory)
                            newHistory
                        } else {
                            _uiState.value.historyItems
                        }
                    } else {
                        _uiState.value.historyItems
                    }
                    
                    _uiState.update { 
                        it.copy(
                            currentCity = response.name,
                            country = response.sys.country,
                            temperature = "${response.main.temp.toInt()}°C",
                            weatherDescription = weatherDesc.replaceFirstChar { it.uppercase() },
                            weatherMain = weatherMain,
                            sunrise = sunriseTime,
                            sunset = sunsetTime,
                            historyItems = updatedHistory,
                            isNight = isNight,
                            isLoading = false,
                            currentRecord = historyRecord
                        ) 
                    }
                },
                onFailure = { e ->
                    _uiState.update { it.copy(error = e.message, isLoading = false) }
                }
            )
        }
    }

    private fun loadHistory(email: String) {
        historyJob?.cancel()
        historyJob = viewModelScope.launch {
            userDataStore.getHistoryForUser(email).collect { savedHistory ->
                _uiState.update { state ->
                    var finalHistory = savedHistory

                    state.currentRecord?.let { record ->
                        if (finalHistory.none { it.timeLabel == record.timeLabel &&
                                    it.cityName == record.cityName }) {
                            finalHistory = (listOf(record) + finalHistory).take(50)
                            userDataStore.saveHistory(email, finalHistory)
                        }
                    }
                    
                    state.copy(historyItems = finalHistory)
                }
            }
        }
    }

    private fun loadUserData() {
        viewModelScope.launch {
            launch {
                userDataStore.userName.collect { name ->
                    _uiState.update { it.copy(userName = name ?: "User") }
                }
            }
            
            // Collect email changes and reload history accordingly
            launch {
                userDataStore.userEmail.collect { email ->
                    val currentEmail = email ?: ""
                    _uiState.update { it.copy(userEmail = currentEmail) }
                    if (currentEmail.isNotEmpty()) {
                        loadHistory(currentEmail)
                    } else {
                        _uiState.update { it.copy(historyItems = emptyList()) }
                    }
                }
            }
        }
    }
}
