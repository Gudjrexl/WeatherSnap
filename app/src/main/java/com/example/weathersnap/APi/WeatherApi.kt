package com.example.weathersnap.APi

import com.example.weathersnap.Model.LocationResult
import com.example.weathersnap.Model.SearchLocationResponse
import com.example.weathersnap.Model.WeatherResponse
import retrofit2.http.GET
import retrofit2.http.Query

interface WeatherApi {

    @GET("v1/search")
    suspend fun searchLocation(

        @Query("name")
        name: String,

        @Query("count")
        count: Int = 10,

        @Query("language")
        language: String = "en",

        @Query("format")
        format: String = "json"

    ): SearchLocationResponse




}