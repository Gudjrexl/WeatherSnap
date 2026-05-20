package com.example.weathersnap.presentation

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavHostController
import com.example.weathersnap.Model.LocationResult
import com.example.weathersnap.Model.SearchUiState
import com.example.weathersnap.Model.WeatherState
import com.example.weathersnap.Model.WeatherUiModel
import com.example.weathersnap.ViewModel.WeatherViewModel
import com.example.weathersnap.navigation.Screen


@Composable
fun HomeScreen(navController: NavHostController) {

    val viewModel: WeatherViewModel = hiltViewModel()

    val searchState by viewModel.uiState.collectAsState()

    val weatherState by viewModel.weatherState.collectAsState()

    val searchText = remember {
        mutableStateOf("")
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(
                Brush.verticalGradient(
                    listOf(
                        Color(0xFF202A12),
                        Color(0xFF071109)
                    )
                )
            )
    ) {

        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .statusBarsPadding()
                .padding(
                    start = 16.dp,
                    end = 16.dp,
                    bottom = 16.dp
                )
        ) {

            item {

                HeaderSection(){
                    navController.navigate(
                        Screen.ReportList.route
                    )
                }

                Spacer(modifier = Modifier.height(16.dp))

                SearchSection(
                    value = searchText.value,

                    onValueChange = {

                        searchText.value = it

                        if (it.length > 2) {

                            viewModel.searchLocation(it)
                        }
                    }
                )

                Spacer(modifier = Modifier.height(16.dp))
            }

            // SEARCH STATES

            when (searchState) {

                is SearchUiState.Success -> {

                    val data =
                        searchState as SearchUiState.Success

                    items(data.locations) { location ->

                        SuggestionItem(

                            location = location,

                            onClick = {

                                searchText.value =
                                    "${location.name}, ${location.country}"

                                viewModel.getWeather(location)
                            }
                        )

                        Spacer(
                            modifier = Modifier.height(8.dp)
                        )
                    }
                }

                is SearchUiState.Loading -> {

                    item {

                        LoadingView()
                    }
                }

                is SearchUiState.Error -> {

                    val error =
                        searchState as SearchUiState.Error

                    item {

                        ErrorView(error.message)
                    }
                }

                else -> Unit
            }

            // WEATHER STATES

            when (weatherState) {

                is WeatherState.Loading -> {

                    item {

                        Spacer(
                            modifier = Modifier.height(20.dp)
                        )

                        LoadingView()
                    }
                }

                is WeatherState.Success -> {

                    val weather =
                        (weatherState as WeatherState.Success)

                    item {

                        Spacer(
                            modifier = Modifier.height(20.dp)
                        )

                        WeatherCard(

                            weather = weather.data,
                            buttonShow = true,

                            onCreateReport = {

                                navController.currentBackStackEntry
                                    ?.savedStateHandle
                                    ?.set(
                                        "weather",
                                        weather.data
                                    )

                                navController.navigate(
                                    Screen.Reports.route
                                )
                            }
                        )
                    }
                }

                is WeatherState.Error -> {

                    val error =
                        weatherState as WeatherState.Error

                    item {

                        ErrorView(error.message)
                    }
                }

                else -> Unit
            }
        }
    }
}

@Composable
fun HeaderSection(
    title: String = "WeatherSnap",
    buttonText: String = "Report",
    subHeading : String = "Live weather reports with camera evidence",
    onClick: () -> Unit

) {

    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(20.dp),

    ) {

        Box(
            modifier = Modifier
                .background(
                    brush = Brush.horizontalGradient(
                        colors = listOf(
                            Color(0xFFC0CC7D),
                            Color(0xFFA3CFBF)
                        )
                    )
                )
        ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(20.dp),
            horizontalArrangement =
                Arrangement.SpaceBetween,
            verticalAlignment =
                Alignment.CenterVertically
        ) {

            Column {

                Text(
                    text = title,
                    style =
                        MaterialTheme.typography.headlineSmall,
                    fontWeight = FontWeight.Bold,
                    fontSize = 16.sp
                )

                Spacer(modifier = Modifier.height(4.dp))

                Text(
                    text =
                        subHeading,
                    fontSize = 9.sp
                )
            }

            TextButton(
                onClick = {
                    onClick()
                },
                colors = ButtonDefaults.textButtonColors(
                    containerColor = Color.Black,
                    contentColor = Color(0xFF737C3B)
                ),
                shape = RoundedCornerShape(12.dp)
            ) {

                Text(
                    text = buttonText,
                    fontSize = 14.sp
                )
            }
        }
    }}
}

@Composable
fun SearchSection(
    value: String,
    onValueChange: (String) -> Unit
) {

    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(
            containerColor = Color.Black
        )
    ) {

        Column(
            modifier = Modifier.padding(16.dp)
        ) {

            Row(
                verticalAlignment =
                    Alignment.CenterVertically
            ) {

                OutlinedTextField(

                    value = value,

                    onValueChange = onValueChange,

                    modifier = Modifier
                        .weight(1f)
                        .height(58.dp),

                    label = {

                        Text(
                            text = "City",
                            color = Color.White
                        )
                    },

                    singleLine = true,

                    shape = RoundedCornerShape(14.dp),

                    colors =
                        OutlinedTextFieldDefaults.colors(

                            focusedTextColor =
                                Color.White,

                            unfocusedTextColor =
                                Color.White,

                            focusedLabelColor =
                                Color.White,

                            unfocusedLabelColor =
                                Color.White,

                            cursorColor =
                                Color.White,

                            focusedBorderColor =
                                Color(0xFFD6E685),

                            unfocusedBorderColor =
                                Color.Gray
                        )
                )

                Spacer(
                    modifier = Modifier.width(10.dp)
                )

                Button(
                    onClick = { onValueChange(value) },

                    modifier = Modifier
                        .height(42.dp)
                        .width(90.dp),

                    shape = RoundedCornerShape(14.dp),

                    colors =
                        ButtonDefaults.buttonColors(
                            containerColor =
                                Color(0xFFD6E685),

                            contentColor =
                                Color.Black
                        )
                ) {

                    Text(
                        text = "Search",
                        fontSize = 12.sp
                    )
                }
            }

            Spacer(
                modifier = Modifier.height(8.dp)
            )

            Text(
                text =
                    "Enter more than 2 letters to start city suggestions.",

                fontSize = 10.sp,

                color = Color.LightGray
            )
        }
    }
}

@Composable
fun SuggestionItem(
    location: LocationResult,
    onClick: () -> Unit
) {

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable {

                onClick()
            },
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(
            containerColor = Color.Black
        )
    ) {

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalAlignment =
                Alignment.CenterVertically
        ) {

            Icon(
                imageVector =
                    Icons.Default.LocationOn,
                contentDescription = null,
                tint = Color(0xFFD6E685)
            )

            Spacer(modifier = Modifier.size(12.dp))

            Column {

                Text(
                    text =
                        "${location.name}, ${location.country}",
                    color = Color.White,
                    fontWeight = FontWeight.Bold
                )

                Text(
                    text =
                        location.admin1 ?: "",
                    color = Color.LightGray
                )
            }
        }
    }
}

@Composable
fun WeatherCard(
    weather: WeatherUiModel,
    buttonShow : Boolean = false,
    onCreateReport: () -> Unit = {}
) {

    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(
            containerColor = Color(0xFF2A2A2A)
        )
    ) {

        Column(
            modifier = Modifier.padding(18.dp)
        ) {

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement =
                    Arrangement.SpaceBetween
            ) {

                Column(Modifier.weight(1f)) {

                    FlowRow() {
                        Text(
                            text =
                                "${weather.cityName}, ${weather.country}",

                            color = Color.White,

                            style =
                                MaterialTheme.typography.headlineSmall,

                            fontWeight = FontWeight.Bold
                        )
                    }



                    Text(
                        text = weather.condition,
                        color = Color.LightGray
                    )
                }

                Box(
                    modifier = Modifier.width(110.dp)
                        .clip(
                            RoundedCornerShape(12.dp)
                        )
                        .background(
                            Color(0xFF7B8500)
                        )
                        .padding(
                            horizontal = 10.dp,
                            vertical = 8.dp
                        )
                ) {

                    Text(
                        text =
                            "${weather.temperature}°C",

                        color = Color.White,

                        style =
                            MaterialTheme.typography.headlineSmall
                    )
                }
            }

            Spacer(modifier = Modifier.height(18.dp))

            Row(
                horizontalArrangement =
                    Arrangement.spacedBy(12.dp)
            ) {

                InfoCard(
                    title = "Humidity",
                    value =
                        "${weather.humidity}%"
                )
                Spacer(Modifier.weight(1f))

                InfoCard(
                    title = "Wind",
                    value =
                        "${weather.windSpeed} m/s"
                )
                Spacer(Modifier.weight(1f))


                InfoCard(
                    title = "Pressure",
                    value =
                        weather.pressure.toInt().toString()
                )
            }

            Spacer(modifier = Modifier.height(20.dp))

            if (buttonShow){
                Button(
                    onClick = {
                        onCreateReport()
                    },

                    modifier = Modifier
                        .fillMaxWidth()
                        .height(56.dp),

                    shape = RoundedCornerShape(50.dp),

                    colors =
                        ButtonDefaults.buttonColors(
                            containerColor =
                                Color(0xFFD6E685),

                            contentColor =
                                Color.Black
                        )
                ) {

                    Text(
                        text = "Create Report"
                    )
                }
            }

        }
    }
}

@Composable
fun InfoCard(
    title: String,
    value: String
) {

    Card(
        modifier = Modifier.width(80.dp),
        colors = CardDefaults.cardColors(
            containerColor = Color(0xFF3D3D3D)
        )
    ) {

        Column(
            modifier = Modifier.padding(8.dp)
        ) {

            Text(
                text = title,
                fontSize = 13.sp,
                color = Color.LightGray
            )

            Spacer(
                modifier = Modifier.height(6.dp)
            )

            Text(
                text = value,
                color = Color.Cyan,
                fontWeight = FontWeight.Bold
            )
        }
    }
}


@Composable
fun LoadingView() {

    Box(
        modifier = Modifier
            .fillMaxWidth()
            .padding(20.dp),
        contentAlignment = Alignment.Center
    ) {

        Text(
            text = "Loading...",
            color = Color.White
        )
    }
}

@Composable
fun ErrorView(
    message: String
) {

    Text(
        text = message,
        color = Color.Red
    )
}