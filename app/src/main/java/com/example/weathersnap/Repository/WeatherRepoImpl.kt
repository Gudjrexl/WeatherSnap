package com.example.weathersnap.Repository


import com.example.weathersnap.APi.WeatherApi
import com.example.weathersnap.APi.WeatherForecastApi
import com.example.weathersnap.Model.LocationResult
import com.example.weathersnap.Model.ReportEntity
import com.example.weathersnap.Model.WeatherUiModel
import com.example.weathersnap.Room.LocationDao
import com.example.weathersnap.Room.ReportDao
import javax.inject.Inject

class WeatherRepositoryImpl @Inject constructor(

    private val api: WeatherApi,
    private val forecastApi: WeatherForecastApi,
    private val dao: LocationDao,
    private val daoR: ReportDao


) : WeatherRepository {

    override suspend fun searchLocation(
        query: String
    ): List<LocationResult> {

        val localData =
            dao.searchLocation(query)

        if (localData.isNotEmpty()) {

            return localData
        }

        return api.searchLocation(query)
            .results ?: emptyList()
    }






    override suspend fun getWeather(
        location: LocationResult
    ): WeatherUiModel {

        val response =
            forecastApi.getWeather(
                latitude = location.latitude,
                longitude = location.longitude
            )

        val current = response.current

        return WeatherUiModel(

            cityName = location.name,

            country = location.country,

            temperature =
                current.temperature_2m,

            humidity =
                current.relative_humidity_2m,

            windSpeed =
                current.wind_speed_10m,

            pressure =
                current.pressure_msl,

            condition =
                getWeatherCondition(
                    current.weather_code
                )
        )
    }

    private fun getWeatherCondition(
        code: Int
    ): String {

        return when (code) {

            0 -> "Clear Sky"

            1, 2, 3 ->
                "Partly Cloudy"

            45, 48 ->
                "Fog"

            51, 53, 55 ->
                "Drizzle"

            61, 63, 65 ->
                "Rain"

            71, 73, 75 ->
                "Snow"

            95 ->
                "Thunderstorm"

            else ->
                "Unknown"
        }
    }





    override suspend fun saveLocation(
        location: LocationResult
    ) {

        dao.insertLocation(location)
    }



}