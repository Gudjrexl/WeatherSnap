package com.example.weathersnap.Model


sealed class SearchUiState {

    data object Idle : SearchUiState()

    data object Loading : SearchUiState()

    data class Success(

        val locations: List<LocationResult>

    ) : SearchUiState()

    data class Error(

        val message: String

    ) : SearchUiState()
}