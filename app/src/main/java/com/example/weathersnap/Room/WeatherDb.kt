package com.example.weathersnap.Room


import androidx.room.Database
import androidx.room.RoomDatabase
import com.example.weathersnap.Model.DraftReportEntity
import com.example.weathersnap.Model.LocationResult
import com.example.weathersnap.Model.ReportEntity

@Database(
    entities = [LocationResult::class,
        ReportEntity::class,
        DraftReportEntity::class
    ],
    version = 6
)
abstract class WeatherDatabase :
    RoomDatabase() {

    abstract fun locationDao():
            LocationDao

    abstract fun reportDao():
            ReportDao

    abstract fun draftReportDao():
            DraftReportDao
}