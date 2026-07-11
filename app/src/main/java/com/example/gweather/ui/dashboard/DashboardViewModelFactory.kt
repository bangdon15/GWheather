package com.example.gweather.ui.dashboard

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.example.gweather.data.local.UserDataStore
import com.example.gweather.data.repository.WeatherRepository

class DashboardViewModelFactory(
    private val repository: WeatherRepository,
    private val userDataStore: UserDataStore
) : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(DashboardViewModel::class.java)) {
            @Suppress("UNCHECKED_CAST")
            return DashboardViewModel(repository, userDataStore) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}
