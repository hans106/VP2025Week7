package com.example.vp2025week7dan8new.Soal1.Screen

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.vp2025week7dan8new.R
import com.example.vp2025week7dan8new.Soal1.model.WeatherInfoModel
import com.example.vp2025week7dan8new.ui.theme.Poppins

@Composable
fun CardInfoWeather(info: WeatherInfoModel) {

    val weatherCards = listOf(
        Triple("HUMIDITY", info.humidity, R.drawable.icon_humidity),
        Triple("WIND", info.wind, R.drawable.icon_wind),
        Triple("FEELS LIKE", info.feelsLike, R.drawable.temperatur),
        Triple("RAIN FALL", info.rainfall, R.drawable.vector_2),
        Triple("PRESSURE", info.pressure, R.drawable.devices),
        Triple("CLOUDS", info.clouds, R.drawable.cloud)
    )

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 20.dp, vertical = 10.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        // 🔹 3 card atas
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(10.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            weatherCards.take(3).forEach { (title, value, icon) ->
                WeatherMiniCard(title, value, icon, Poppins)
            }
        }

        Spacer(modifier = Modifier.height(10.dp))

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(10.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            weatherCards.drop(3).forEach { (title, value, icon) ->
                WeatherMiniCard(title, value, icon, Poppins)
            }
        }

        Spacer(modifier = Modifier.height(25.dp))

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.Center,
            verticalAlignment = Alignment.CenterVertically
        ) {
            SunriseSunsetItem("SUNRISE", info.sunrise, R.drawable.vector, Poppins)
            Spacer(modifier = Modifier.width(50.dp))
            SunriseSunsetItem("SUNSET", info.sunset, R.drawable.vector_21png, Poppins)
        }
    }
}

@Composable
fun WeatherMiniCard(title: String, value: String, iconRes: Int, fontFamily: FontFamily) {
    Card(
        modifier = Modifier
            .width(105.dp)
            .height(110.dp),
        shape = RoundedCornerShape(18.dp),
        colors = CardDefaults.cardColors(
            containerColor = Color(0xFF0D47A1).copy(alpha = 0.7f)
        ),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize(),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Image(
                painter = painterResource(id = iconRes),
                contentDescription = title,
                modifier = Modifier.size(28.dp),
                contentScale = ContentScale.Fit
            )
            Spacer(modifier = Modifier.height(5.dp))
            Text(
                text = title,
                color = Color.White.copy(alpha = 0.9f),
                fontFamily = fontFamily,
                fontWeight = FontWeight.Light,
                fontSize = 12.sp
            )
            Text(
                text = value,
                color = Color.White,
                fontFamily = fontFamily,
                fontWeight = FontWeight.Bold,
                fontSize = 14.sp
            )
        }
    }
}

@Composable
fun SunriseSunsetItem(title: String, time: String, iconRes: Int, fontFamily: FontFamily) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Image(
            painter = painterResource(id = iconRes),
            contentDescription = title,
            modifier = Modifier.size(30.dp)
        )
        Spacer(modifier = Modifier.height(5.dp))
        Text(
            text = title,
            fontFamily = fontFamily,
            color = Color.White.copy(alpha = 0.5f),
            fontWeight = FontWeight.SemiBold,
            fontSize = 13.sp
        )
        Spacer(modifier = Modifier.height(5.dp))
        Text(
            text = time,
            fontFamily = fontFamily,
            color = Color.White,
            fontWeight = FontWeight.Bold,
            fontSize = 16.sp
        )
    }
}

@Preview(showSystemUi = true, showBackground = true)
@Composable
fun CardInfoWeatherPreview() {
    val sample = WeatherInfoModel(
        humidity = "78%",
        wind = "5.2 m/s",
        feelsLike = "27°C",
        rainfall = "2.1 mm",
        pressure = "1012 hPa",
        clouds = "Partly Cloudy",
        sunrise = "06:05 AM",
        sunset = "06:01 PM"
    )
    CardInfoWeather(info = sample)
}
