package com.example.gweather.data.repository

import com.example.gweather.data.model.WeatherResponse
import com.example.gweather.data.remote.WeatherApi
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class WeatherRepository(private val api: WeatherApi) {
    private val apiKey = "YOUR_API_KEY_HERE" //Please input you personal OpenWeather API key

    suspend fun getWeatherByLocation(lat: Double, lon: Double): Result<WeatherResponse> = withContext(Dispatchers.IO) {
        try {
            val response = api.getWeatherByLocation(lat, lon, apiKey)
            Result.success(response)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}
