package com.example.gweather.util

import java.util.Calendar

interface TimeProvider {
    fun getCurrentHour(): Int
    fun getCurrentTimeMillis(): Long
}

class DefaultTimeProvider : TimeProvider {
    override fun getCurrentHour(): Int = Calendar.getInstance().get(Calendar.HOUR_OF_DAY)
    override fun getCurrentTimeMillis(): Long = System.currentTimeMillis()
}
