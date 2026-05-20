package com.example.weathersnap.Model

import android.os.Parcelable
import kotlinx.parcelize.Parcelize

data class WeatherResponse(

    val current: CurrentWeather,
)


data class CurrentWeather(

    val temperature_2m: Double,

    val relative_humidity_2m: Int,

    val wind_speed_10m: Double,

    val pressure_msl: Double,

    val weather_code: Int
)


@Parcelize
data class WeatherUiModel(

    val cityName: String,

    val country: String,

    val temperature: Double,

    val humidity: Int,

    val windSpeed: Double,

    val pressure: Double,

    val condition: String
) : Parcelable