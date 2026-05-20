package com.example.weathersnap.Repository

import com.example.weathersnap.Model.LocationResult
import com.example.weathersnap.Model.ReportEntity
import com.example.weathersnap.Model.WeatherUiModel


interface WeatherRepository {

    suspend fun searchLocation(
        query: String
    ): List<LocationResult>

    suspend fun getWeather(
        location: LocationResult
    ): WeatherUiModel

    suspend fun saveLocation(
        location: LocationResult
    )


}