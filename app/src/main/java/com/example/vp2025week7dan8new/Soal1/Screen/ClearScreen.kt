package com.example.vp2025week7dan8new.Soal1.Screen

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import coil.request.ImageRequest
import com.example.vp2025week7dan8new.R
import com.example.vp2025week7dan8new.Soal1.model.UiWeatherModel
import com.example.vp2025week7dan8new.Soal1.model.WeatherInfoModel
import com.example.vp2025week7dan8new.ui.theme.Poppins

@Composable
fun ClearScreen(
    ui: UiWeatherModel,
    info: WeatherInfoModel,
    onSearch: (String) -> Unit = {}
) {
    var textValue by remember { mutableStateOf("") }

    Box(modifier = Modifier.fillMaxSize()) {
        Image(
            painter = painterResource(id = R.drawable.weather___home_2),
            contentDescription = "Background",
            modifier = Modifier.fillMaxSize(),
            contentScale = ContentScale.FillBounds
        )

        Column(
            modifier = Modifier.fillMaxSize(),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {

            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(100.dp)
                    .padding(top = 35.dp, start = 10.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                TextField(
                    value = textValue,
                    onValueChange = { textValue = it },
                    placeholder = {
                        Text(
                            "Search City name...",
                            color = Color.White.copy(alpha = 0.7f),
                            fontFamily = Poppins,
                            fontSize = 12.sp
                        )
                    },
                    leadingIcon = {
                        Icon(
                            imageVector = Icons.Default.Search,
                            contentDescription = "Search",
                            tint = Color.White
                        )
                    },
                    modifier = Modifier.width(230.dp),
                    shape = RoundedCornerShape(15.dp),
                    colors = TextFieldDefaults.colors(
                        unfocusedContainerColor = Color.White.copy(alpha = 0.3f),
                        focusedContainerColor = Color.White.copy(alpha = 0.5f),
                        unfocusedIndicatorColor = Color.Transparent,
                        focusedIndicatorColor = Color.Transparent,
                        unfocusedTextColor = Color.White,
                        focusedTextColor = Color.White
                    )
                )
                Spacer(modifier = Modifier.width(10.dp))
                TextButton(
                    onClick = { onSearch(textValue) },
                    modifier = Modifier
                        .height(60.dp)
                        .background(
                            color = Color.White.copy(alpha = 0.3f),
                            shape = RoundedCornerShape(15.dp)
                        )
                ) {
                    Icon(
                        imageVector = Icons.Default.Search,
                        contentDescription = "Search",
                        tint = Color.White
                    )
                    Spacer(modifier = Modifier.width(5.dp))
                    Text("Search", color = Color.White, fontFamily = Poppins)
                }
            }

            Spacer(modifier = Modifier.height(20.dp))

            LazyColumn(
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(1f)
                    .padding(horizontal = 10.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center
            ) {
                item {
                    // Kota
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(
                            imageVector = Icons.Default.LocationOn,
                            contentDescription = "Location",
                            tint = Color.White
                        )
                        Text(
                            text = "Kota ${ui.city}",
                            color = Color.White,
                            fontFamily = Poppins,
                            fontSize = 18.sp,
                            fontWeight = FontWeight.Light
                        )
                    }
                    Spacer(modifier = Modifier.height(20.dp))
                }

                item{
                    Text(
                        text = ui.date,
                        color = Color.White,
                        fontFamily = Poppins,
                        fontSize = 28.sp,
                        fontWeight = FontWeight.Bold
                    )
                    Text(
                        text = "Updated as of ${ui.lastUpdate}",
                        color = Color.White.copy(alpha = 0.8f),
                        fontFamily = Poppins,
                        fontSize = 14.sp,
                        fontWeight = FontWeight.Thin
                    )
                }

                item { Spacer(modifier = Modifier.height(80.dp)) }

                item {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.Center,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Column(
                            horizontalAlignment = Alignment.CenterHorizontally,
                            verticalArrangement = Arrangement.Center

                        ) {
                            val iconUrl = "https://openweathermap.org/img/wn/${ui.weatherIconRes}@2x.png"

                            AsyncImage(
                                model = ImageRequest.Builder(LocalContext.current)
                                    .data(iconUrl)
                                    .crossfade(true)
                                    .build(),
                                contentDescription = ui.weatherStatus,
                                contentScale = ContentScale.Crop,
                                modifier = Modifier.size(120.dp)
                            )
                            Text(
                                text = ui.weatherStatus,
                                color = Color.White,
                                fontFamily = Poppins,
                                fontWeight = FontWeight.SemiBold,
                                fontSize = 20.sp
                            )
                            Text(
                                text = "${ui.temperature}°C",
                                color = Color.White,
                                fontFamily = Poppins,
                                fontWeight = FontWeight.Bold,
                                fontSize = 45.sp
                            )
                        }
                        Image(
                            painter = painterResource(id = ui.pandaImageRes),
                            contentDescription = "Panda",
                            modifier = Modifier.size(150.dp)
                        )
                    }

                }

                item { Spacer(modifier = Modifier.height(30.dp)) }

                // Card Info
                item {
                    CardInfoWeather(info = info)
                }
                item { Spacer(modifier = Modifier.height(25.dp)) }
            }
        }
    }
}
@Preview(showSystemUi = true, showBackground = true)
@Composable
fun ClearScreenPreview() {
    val dummyUi = UiWeatherModel(
        city = "Tokyo",
        weatherStatus = "Clear",
        temperature = "27",
        date = "October 27",
        lastUpdate = "10:00 AM",
        pandaImageRes = R.drawable.sunny,
        weatherIconRes = "https://openweathermap.org/img/wn/11d@2x.png"
    )

    val dummyInfo = WeatherInfoModel(
        humidity = "60%",
        wind = "5 m/s",
        feelsLike = "29°",
        rainfall = "0 mm",
        pressure = "1012 hPa",
        clouds = "20%",
        sunrise = "05:45 AM",
        sunset = "05:30 PM"
    )

    ClearScreen(
        ui = dummyUi,
        info = dummyInfo
    )
}

