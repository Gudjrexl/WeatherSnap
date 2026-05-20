package com.example.weathersnap.presentation

import android.Manifest
import android.content.pm.PackageManager
import android.net.Uri
import android.widget.Toast
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavHostController
import androidx.core.content.ContextCompat
import coil.compose.AsyncImage
import com.example.weathersnap.Model.DraftReportEntity
import com.example.weathersnap.Model.ReportEntity
import com.example.weathersnap.Model.WeatherUiModel
import com.example.weathersnap.ViewModel.DraftViewModel
import com.example.weathersnap.ViewModel.ReportViewModel
import com.example.weathersnap.navigation.Screen
import com.example.weathersnap.utils.ImageCompressor
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

@Composable
fun CreateReportScreen(
    navController: NavHostController
) {

    val context = LocalContext.current

    val reportViewModel: ReportViewModel =
        hiltViewModel()

    val draftViewModel: DraftViewModel =
        hiltViewModel()

    val saveSuccess by
    reportViewModel.saveSuccess
        .collectAsState()

    val draft by
    draftViewModel.draft
        .collectAsState()

    val weather =
        navController.previousBackStackEntry
            ?.savedStateHandle
            ?.get<WeatherUiModel>(
                "weather"
            )

    val finalWeather =

        weather ?: draft?.let {

            WeatherUiModel(

                cityName =
                    it.cityName,

                country =
                    it.country,

                temperature =
                    it.temperature,

                condition =
                    it.condition,

                humidity =
                    it.humidity,

                windSpeed =
                    it.windSpeed,

                pressure =
                    it.pressure
            )
        }

    LaunchedEffect(saveSuccess) {

        if (saveSuccess) {

            Toast.makeText(
                context,
                "Report Saved Successfully",
                Toast.LENGTH_SHORT
            ).show()

            draftViewModel.clearDraft()

            navController.popBackStack()
        }
    }

    val cameraPermissionLauncher =

        rememberLauncherForActivityResult(

            contract =
                ActivityResultContracts
                    .RequestPermission()

        ) { isGranted ->

            if (isGranted) {

                navController.navigate(
                    Screen.Camera.route
                )
            }
        }

    LaunchedEffect(Unit) {

        navController.currentBackStackEntry
            ?.savedStateHandle
            ?.getStateFlow<String?>(
                "captured_image",
                null
            )
            ?.collect {

                if (it != null) {

                    draftViewModel.updateImage(
                        Uri.parse(it)
                    )
                }
            }
    }

    LaunchedEffect(

        draftViewModel.notes,

        draftViewModel.imageUri

    ) {

        finalWeather?.let {

            draftViewModel.saveDraft(

                DraftReportEntity(

                    cityName =
                        it.cityName,

                    country =
                        it.country,

                    temperature =
                        it.temperature,

                    condition =
                        it.condition,

                    humidity =
                        it.humidity,

                    windSpeed =
                        it.windSpeed,

                    pressure =
                        it.pressure,

                    imageUri =
                        draftViewModel.imageUri
                            ?.toString()
                            ?: "",

                    originalImageSize = 0L,

                    compressedImageSize = 0L,

                    savedDate = "",

                    notes =
                        draftViewModel.notes
                )
            )
        }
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

        Column(
            modifier = Modifier
                .fillMaxSize()
                .statusBarsPadding()
                .verticalScroll(
                    rememberScrollState()
                )
                .padding(
                    start = 16.dp,
                    end = 16.dp,
                    bottom = 16.dp
                ),

            verticalArrangement =
                Arrangement.spacedBy(16.dp)
        ) {

            HeaderSection(

                title = "Create Report",

                subHeading =
                    "Capture, compress, annotate",

                buttonText = "Back",

                onClick = {

                    navController.popBackStack()
                }
            )

            finalWeather?.let {

                WeatherCard(
                    weather = it
                )
            }

            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(20.dp),
                colors = CardDefaults.cardColors(
                    containerColor = Color(0xFF2A2A2A)
                )
            ) {

                Column(
                    modifier = Modifier.padding(16.dp)
                ) {

                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(240.dp)
                            .background(
                                Brush.horizontalGradient(
                                    listOf(
                                        Color.DarkGray,
                                        Color(0xFF5F6500)
                                    )
                                ),
                                RoundedCornerShape(16.dp)
                            ),

                        contentAlignment = Alignment.Center
                    ) {

                        if (
                            draftViewModel.imageUri
                            != null
                        ) {

                            AsyncImage(
                                model =
                                    draftViewModel.imageUri,

                                contentDescription = null,

                                modifier =
                                    Modifier.fillMaxSize()
                            )
                        }

                        else {

                            Text(
                                text = "Image Preview",
                                color = Color.White
                            )
                        }
                    }

                    Spacer(
                        modifier = Modifier.height(16.dp)
                    )

                    Button(

                        onClick = {

                            val permissionCheck =

                                ContextCompat
                                    .checkSelfPermission(

                                        context,

                                        Manifest.permission.CAMERA
                                    )

                            if (
                                permissionCheck ==
                                PackageManager.PERMISSION_GRANTED
                            ) {

                                navController.navigate(
                                    Screen.Camera.route
                                )
                            }

                            else {

                                cameraPermissionLauncher
                                    .launch(
                                        Manifest.permission.CAMERA
                                    )
                            }
                        },

                        modifier = Modifier
                            .fillMaxWidth()
                            .height(50.dp),

                        shape =
                            RoundedCornerShape(50.dp),

                        colors =
                            ButtonDefaults.buttonColors(
                                containerColor =
                                    Color(0xFFD6E685),

                                contentColor =
                                    Color.Black
                            )
                    ) {

                        Text(
                            text = "Capture Photo"
                        )
                    }
                }
            }

            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(20.dp),
                colors = CardDefaults.cardColors(
                    containerColor = Color(0xFF2A2A2A)
                )
            ) {

                Column(
                    modifier = Modifier.padding(16.dp)
                ) {

                    Text(
                        text = "Field Notes",
                        color = Color.White
                    )

                    Spacer(
                        modifier = Modifier.height(12.dp)
                    )

                    OutlinedTextField(

                        value =
                            draftViewModel.notes,

                        onValueChange = {

                            draftViewModel
                                .updateNotes(it)
                        },

                        modifier = Modifier
                            .fillMaxWidth()
                            .height(140.dp),

                        placeholder = {

                            Text("Notes")
                        },

                        colors =
                            OutlinedTextFieldDefaults
                                .colors(

                                    focusedTextColor =
                                        Color.White,

                                    unfocusedTextColor =
                                        Color.White
                                )
                    )
                }
            }

            Button(

                onClick = {

                    finalWeather?.let {

                        val compressedData =

                            draftViewModel.imageUri
                                ?.let { uri ->

                                    ImageCompressor
                                        .compressImage(
                                            context,
                                            uri
                                        )
                                }

                        val compressedImageUri =
                            compressedData?.first ?: ""

                        val originalSize =
                            compressedData?.second ?: 0L

                        val compressedSize =
                            compressedData?.third ?: 0L

                        val currentDate =

                            SimpleDateFormat(

                                "dd MMM yyyy, hh:mm a",

                                Locale.getDefault()

                            ).format(Date())

                        reportViewModel.saveReport(

                            ReportEntity(

                                cityName =
                                    it.cityName,

                                country =
                                    it.country,

                                temperature =
                                    it.temperature,

                                condition =
                                    it.condition,

                                humidity =
                                    it.humidity,

                                windSpeed =
                                    it.windSpeed,

                                pressure =
                                    it.pressure,

                                imageUri =
                                    compressedImageUri,

                                originalImageSize =
                                    originalSize,

                                compressedImageSize =
                                    compressedSize,

                                savedDate =
                                    currentDate,

                                notes =
                                    draftViewModel.notes
                            )
                        )
                    }
                },

                modifier = Modifier
                    .fillMaxWidth()
                    .height(56.dp),

                shape =
                    RoundedCornerShape(50.dp),

                colors =
                    ButtonDefaults.buttonColors(
                        containerColor =
                            Color(0xFFD6E685),

                        contentColor =
                            Color.Black
                    )
            ) {

                Text(
                    text = "Save Report"
                )
            }

            Spacer(
                modifier = Modifier.height(40.dp)
            )
        }
    }
}