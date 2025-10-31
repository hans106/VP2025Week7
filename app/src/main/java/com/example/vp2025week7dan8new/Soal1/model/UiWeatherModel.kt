package com.example.vp2025week7dan8new.Soal1.model

import androidx.annotation.DrawableRes
import com.example.vp2025week7dan8new.R

data class UiWeatherModel(
    val city: String,
    val weatherStatus: String,
    val temperature: String,
    val date: String,
    val lastUpdate: String,
    @DrawableRes val pandaImageRes: Int,
    val weatherIconRes: String
) {
    companion object {
        fun getPandaForWeather(status: String): Int {
            return when (status.lowercase()) {
                "rain" -> R.drawable.rain
                "clouds" -> R.drawable.cloudy
                "clear" -> R.drawable.sunny
                else -> R.drawable.sunny
            }
        }
    }
}
