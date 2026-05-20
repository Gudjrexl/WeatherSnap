package com.example.weathersnap.di


import com.example.weathersnap.Repository.ReportRepository
import com.example.weathersnap.Repository.ReportRepositoryImpl
import com.example.weathersnap.Repository.WeatherRepository
import com.example.weathersnap.Repository.WeatherRepositoryImpl
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
abstract class RepositoryModule {

    @Binds
    @Singleton
    abstract fun bindWeatherRepository(

        impl: WeatherRepositoryImpl

    ): WeatherRepository


    @Binds
    abstract fun bindReportRepository(
        impl: ReportRepositoryImpl
    ): ReportRepository



}