package com.example.weathersnap.Model

import androidx.room.Entity
import androidx.room.PrimaryKey

data class SearchLocationResponse(
    val results: List<LocationResult>?
)

@Entity(tableName = "locations")
data class LocationResult(

    @PrimaryKey
    val id: Int,

    val name: String,

    val latitude: Double,

    val longitude: Double,

    val country: String,

    val admin1: String?

)