package com.example.vp2025week7dan8new.Soal1.data.repository

import com.example.vp2025week7dan8new.Soal1.data.container.PanPanApiContainer
import com.example.vp2025week7dan8new.Soal1.data.dto.WeatherCity
import com.example.vp2025week7dan8new.Soal1.data.service.WeatherApiService

class WeatherRepository(
    private val apiService: WeatherApiService = PanPanApiContainer.weatherApiService,
    private val apiKey: String = PanPanApiContainer.weatherApiKey
) {
    suspend fun getWeather(city: String): WeatherCity {
        return apiService.getCurrentWeather(
            city = city,
            apiKey = apiKey
        )
    }
}
