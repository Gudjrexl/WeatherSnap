package com.example.weathersnap.Model


sealed class WeatherState {

    data object Idle : WeatherState()

    data object Loading : WeatherState()

    data class Success(

        val data: WeatherUiModel

    ) : WeatherState()

    data class Error(

        val message: String

    ) : WeatherState()
}