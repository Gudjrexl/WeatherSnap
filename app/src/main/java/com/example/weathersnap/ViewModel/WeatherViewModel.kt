package com.example.weathersnap.ViewModel


import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.weathersnap.Model.LocationResult
import com.example.weathersnap.Model.SearchUiState
import com.example.weathersnap.Model.WeatherState
import com.example.weathersnap.Repository.WeatherRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class WeatherViewModel @Inject constructor(

    private val repository: WeatherRepository

) : ViewModel() {

    private val _uiState =
        MutableStateFlow<SearchUiState>(
            SearchUiState.Idle
        )

    val uiState: StateFlow<SearchUiState> =
        _uiState.asStateFlow()

    fun searchLocation(
        query: String
    ) {

        if (query.length < 3) {

            _uiState.value =
                SearchUiState.Idle

            return
        }

        viewModelScope.launch {

            _uiState.value =
                SearchUiState.Loading

            try {

                val locations =
                    repository.searchLocation(query)

                _uiState.value =
                    SearchUiState.Success(
                        locations
                    )

            } catch (e: Exception) {

                _uiState.value =
                    SearchUiState.Error(
                        e.message ?: "Unknown Error"
                    )
            }
        }
    }





    private val _weatherState =
        MutableStateFlow<WeatherState>(
            WeatherState.Idle
        )

    val weatherState: StateFlow<WeatherState> =
        _weatherState.asStateFlow()

    fun getWeather(
        location: LocationResult
    ) {

        viewModelScope.launch {
            saveLocation(location)

            // Hide suggestion list
            _uiState.value =
                SearchUiState.Idle

            // Show loading
            _weatherState.value =
                WeatherState.Loading

            try {

                val weather =
                    repository.getWeather(location)

                _weatherState.value =
                    WeatherState.Success(
                        weather
                    )

            } catch (e: Exception) {

                _weatherState.value =
                    WeatherState.Error(
                        e.message ?: "Error"
                    )
            }
        }
    }





    fun saveLocation(
        location: LocationResult
    ) {

        viewModelScope.launch {

            repository.saveLocation(location)
        }
    }
}