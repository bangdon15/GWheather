package com.example.gweather.data.model

import kotlinx.serialization.Serializable

@Serializable
data class HistoryRecord(
    val cityName: String,
    val country: String,
    val temperature: String,
    val weatherMain: String,
    val weatherDescription: String,
    val isNight: Boolean,
    val timeLabel: String
)
