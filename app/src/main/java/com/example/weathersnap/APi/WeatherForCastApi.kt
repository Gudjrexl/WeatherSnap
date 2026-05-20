package com.example.weathersnap.APi


import com.example.weathersnap.Model.WeatherResponse
import retrofit2.http.GET
import retrofit2.http.Query

interface WeatherForecastApi {

    @GET("v1/forecast")
    suspend fun getWeather(

        @Query("latitude")
        latitude: Double,

        @Query("longitude")
        longitude: Double,

        @Query("current")
        current: String =
            "temperature_2m,relative_humidity_2m,wind_speed_10m,pressure_msl,weather_code"

    ): WeatherResponse
}