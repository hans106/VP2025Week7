// File: WeatherViewModel.kt

package com.example.vp2025week7dan8new.Soal1.viewmodel

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.vp2025week7dan8new.Soal1.data.repository.WeatherRepository
import com.example.vp2025week7dan8new.Soal1.model.UiWeatherModel
import com.example.vp2025week7dan8new.Soal1.model.WeatherInfoModel // 🔥 Import ini
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import java.text.SimpleDateFormat
import java.util.*
sealed class WeatherUiState {
    object Initial : WeatherUiState()
    object Loading : WeatherUiState()
    data class Success(
        val uiData: UiWeatherModel,
        val infoData: WeatherInfoModel
    ) : WeatherUiState()
    data class Error(val message: String) : WeatherUiState()
}


class WeatherViewModel(
    private val repository: WeatherRepository = WeatherRepository()
) : ViewModel() {
    private val _uiState = MutableStateFlow<WeatherUiState>(WeatherUiState.Initial)
    val uiState: StateFlow<WeatherUiState> = _uiState

    fun getWeather(city: String) {
        viewModelScope.launch {
            try {
                _uiState.value = WeatherUiState.Loading
                val dto = repository.getWeather(city)
                val apiTimeInMillis = dto.dt * 1000L
                val apiDate = Date(apiTimeInMillis)
                val dateFormat = SimpleDateFormat("MMMM dd", Locale.getDefault())
                val timeFormat = SimpleDateFormat("h:mm a", Locale.getDefault())

                val weatherInfo = dto.weather.firstOrNull()
                val status = weatherInfo?.main ?: "Unknown"
                val iconCode = weatherInfo?.icon ?: "01d"


                val mappedUi = UiWeatherModel(
                    city = dto.name,
                    weatherStatus = status,
                    temperature = dto.main.temp.toInt().toString(),
                    date = dateFormat.format(apiDate),
                    lastUpdate = timeFormat.format(apiDate),
                    pandaImageRes = UiWeatherModel.getPandaForWeather(status),
                    weatherIconRes = iconCode
                )

                val mappedInfo = WeatherInfoModel(
                    humidity = "${dto.main.humidity}%",
                    wind = "${dto.wind.speed} m/s",
                    feelsLike = "${dto.main.feels_like.toInt()}°C",
                    rainfall = "0 mm",
                    pressure = "${dto.main.pressure} hPa",
                    clouds = "${dto.clouds.all}%",
                    sunrise = SimpleDateFormat("hh:mm a", Locale.getDefault())
                        .format(Date(dto.sys.sunrise * 1000L)),
                    sunset = SimpleDateFormat("hh:mm a", Locale.getDefault())
                        .format(Date(dto.sys.sunset * 1000L))
                )

                _uiState.value = WeatherUiState.Success(
                    uiData = mappedUi,
                    infoData = mappedInfo
                )

            } catch (e: Exception) {
                Log.e("WeatherViewModel", "API Error: ${e.message}", e)
                _uiState.value = WeatherUiState.Error("City not found or network error")
            }
        }
    }
}