package com.proje.tripplanner.network

data class WeatherResponse(
    val main: MainData,
    val weather: List<Weather>
)

data class MainData(
    val temp: Double
)

data class Weather(
    val description: String
)