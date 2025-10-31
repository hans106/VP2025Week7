package com.example.vp2025week7dan8new.Soal1.data.container

import com.example.vp2025week7dan8new.Soal1.data.service.WeatherApiService
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

object PanPanApiContainer {
    private const val BASE_URL = "https://api.openweathermap.org/data/2.5/"
    const val weatherApiKey = "eaca870d2f182aaec681fdf2a7c3e1d5"

    val weatherApiService: WeatherApiService by lazy {
        Retrofit.Builder()
            .baseUrl(BASE_URL)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
            .create(WeatherApiService::class.java)
    }
}
