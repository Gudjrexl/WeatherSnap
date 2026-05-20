package com.example.weathersnap.Model


import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "draft_reports")
data class DraftReportEntity(

    @PrimaryKey
    val id: Int = 1,

    val cityName: String,

    val country: String,

    val temperature: Double,

    val condition: String,

    val humidity: Int,

    val windSpeed: Double,

    val pressure: Double,

    val imageUri: String,

    val originalImageSize: Long,

    val compressedImageSize: Long,

    val savedDate: String,

    val notes: String
)