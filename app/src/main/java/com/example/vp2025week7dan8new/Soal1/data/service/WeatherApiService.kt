package com.example.vp2025week7dan8new.Soal1.data.service

import com.example.vp2025week7dan8new.Soal1.data.dto.WeatherCity
import retrofit2.http.GET
import retrofit2.http.Query

interface WeatherApiService {
    @GET("weather")
    suspend fun getCurrentWeather(
        @Query("q") city: String,
        @Query("appid") apiKey: String,
        @Query("units") units: String = "metric"
    ): WeatherCity

}
