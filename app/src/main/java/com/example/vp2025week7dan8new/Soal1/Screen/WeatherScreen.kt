package com.example.vp2025week7dan8new.screen

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.vp2025week7dan8new.R
import com.example.vp2025week7dan8new.Soal1.Screen.ClearScreen
import com.example.vp2025week7dan8new.Soal1.Screen.StartScreen
import com.example.vp2025week7dan8new.Soal1.model.UiWeatherModel
import com.example.vp2025week7dan8new.Soal1.model.WeatherInfoModel
import com.example.vp2025week7dan8new.Soal1.viewmodel.WeatherUiState
import com.example.vp2025week7dan8new.Soal1.viewmodel.WeatherViewModel

@Composable
fun WeatherScreen(viewModel: WeatherViewModel = viewModel()) {
    val uiState by viewModel.uiState.collectAsState()
    when (uiState) {
        is WeatherUiState.Initial -> StartScreen(
            isError = false,
            onSearchClick = { query -> viewModel.getWeather(query) }
        )
        is WeatherUiState.Loading -> LoadingScreen()
        is WeatherUiState.Success -> {
            val uiModel = (uiState as WeatherUiState.Success).uiData
            val infoModel = (uiState as WeatherUiState.Success).infoData
            ClearScreen(
                ui = uiModel,
                info = infoModel,
                onSearch = { query -> viewModel.getWeather(query) }
            )
        }
        is WeatherUiState.Error -> StartScreen(
            isError = true,
            onSearchClick = { query -> viewModel.getWeather(query) }
        )
    }
}
@Composable
@Preview(showBackground = true, showSystemUi = true)
fun WeatherScreenPreview() {
    val sampleUi = UiWeatherModel(
        city = "Jakarta",
        weatherStatus = "Clear",
        temperature = "30",
        date = "October 27",
        lastUpdate = "10:00 AM",
        pandaImageRes = R.drawable.sunny,
        weatherIconRes = "https://openweathermap.org/img/wn/11d@2x.png"
    )

    val sampleInfo = WeatherInfoModel(
        humidity = "70%",
        wind = "5 m/s",
        feelsLike = "32°C",
        rainfall = "0 mm",
        pressure = "1010 hPa",
        clouds = "Few",
        sunrise = "05:30 AM",
        sunset = "05:45 PM"
    )

    ClearScreen(ui = sampleUi, info = sampleInfo)
}

@Composable
fun LoadingScreen() {
    Box(
        modifier = Modifier.fillMaxSize(),
        contentAlignment = Alignment.Center
    ) {
        CircularProgressIndicator(color = Color.White)
    }
}
