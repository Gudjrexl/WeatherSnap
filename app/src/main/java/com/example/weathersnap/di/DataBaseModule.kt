package com.example.weathersnap.di


import android.content.Context
import androidx.room.Room
import com.example.weathersnap.Room.DraftReportDao
import com.example.weathersnap.Room.LocationDao
import com.example.weathersnap.Room.ReportDao
import com.example.weathersnap.Room.WeatherDatabase
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object DatabaseModule {

    @Provides
    @Singleton
    fun provideDatabase(

        @ApplicationContext
        context: Context

    ): WeatherDatabase {

        return Room.databaseBuilder(
            context,
            WeatherDatabase::class.java,
            "weather_db"
        )
            .fallbackToDestructiveMigration()
            .build()
    }

    @Provides
    @Singleton
    fun provideLocationDao(
        database: WeatherDatabase
    ): LocationDao {

        return database.locationDao()
    }



    @Provides
    @Singleton
    fun provideReportDao(
        database: WeatherDatabase
    ): ReportDao {

        return database.reportDao()
    }


    @Provides
    @Singleton
    fun provideDraftDao(
        database: WeatherDatabase
    ): DraftReportDao {

        return database.draftReportDao()
    }
}