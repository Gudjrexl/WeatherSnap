package com.example.weathersnap.presentation


import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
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
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavHostController
import coil.compose.AsyncImage
import com.example.weathersnap.ViewModel.DraftViewModel
import com.example.weathersnap.ViewModel.ReportViewModel

@Composable
fun SavedReportScreen(
    navController: NavHostController
) {

    val viewModel: ReportViewModel =
        hiltViewModel()

    val draftViewModel: DraftViewModel =
        hiltViewModel()

    val reports by
    viewModel.reports
        .collectAsState(
            initial = emptyList()
        )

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
                .padding(16.dp),

            verticalArrangement =
                Arrangement.spacedBy(16.dp)
        ) {

            item {

                HeaderSection(

                    title = "Saved Reports",

                    subHeading =
                        "${reports.size} report stored locally",

                    buttonText = "Back",

                    onClick = {

                        navController.popBackStack()
                    }
                )
            }

            items(reports) { report ->

                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(20.dp),
                    colors = CardDefaults.cardColors(
                        containerColor =
                            Color(0xFF2A2A2A)
                    )
                ) {

                    Column(
                        modifier = Modifier.padding(12.dp)
                    ) {

                        AsyncImage(
                            model = report.imageUri,

                            contentDescription = null,

                            modifier = Modifier
                                .fillMaxWidth()
                                .height(200.dp)
                                .clip(
                                    RoundedCornerShape(16.dp)
                                ),

                            contentScale =
                                ContentScale.Crop
                        )

                        Spacer(
                            modifier = Modifier.height(12.dp)
                        )


                        Row() {

                            Column() {
                                Text(
                                    text =
                                        "${report.cityName}, ${report.country}",

                                    color = Color.White,

                                    fontWeight =
                                        FontWeight.Bold
                                )

                                Spacer(
                                    modifier = Modifier.height(4.dp)
                                )

                                Text(
                                    text =
                                        report.condition,

                                    color = Color.LightGray
                                )
                                Spacer(
                                    modifier = Modifier.height(4.dp)
                                )

                                Text(
                                    text =
                                        report.savedDate,

                                    color = Color.LightGray
                                )
                            }

                            Spacer(Modifier.weight(1f))
                            Column() {


                                Box(
                                    modifier = Modifier
                                        .clip(
                                            RoundedCornerShape(12.dp)
                                        )
                                        .background(
                                            Color(0xFF7B8500)
                                        )
                                        .padding(
                                            horizontal = 18.dp,
                                            vertical = 12.dp
                                        )
                                ) {

                                    Text(
                                        text =
                                            "${report.temperature}°C",




                                        color = Color.White,

                                        style =
                                            MaterialTheme.typography.headlineSmall
                                    )
                                }
                            }
                        }



                        Spacer(
                            modifier = Modifier.height(8.dp)
                        )



                        Row(
                            Modifier.padding(start = 6.dp, end = 6.dp)

                        ) {

                            Card(
                                Modifier.weight(1f),
                                colors =
                                    CardDefaults.cardColors(
                                        containerColor =
                                            Color(0xFF4A342E)
                                    ),

                                shape =
                                    RoundedCornerShape(12.dp)
                            ) {

                                Column(
                                    modifier =
                                        Modifier.padding(10.dp)
                                ) {

                                    Text(
                                        text = "Original",

                                        color = Color.White
                                    )

                                    Spacer(
                                        modifier =
                                            Modifier.height(4.dp)
                                    )

                                    Text(
                                        text =
                                            formatFileSize(
                                                report.originalImageSize
                                            ),

                                        color =
                                            Color(0xFFFF9800),

                                        fontWeight =
                                            FontWeight.Bold
                                    )
                                }

                            }

                            Spacer(Modifier.width(10.dp))

                            Card(
                                Modifier.weight(1f),

                                colors =
                                    CardDefaults.cardColors(
                                        containerColor =
                                            Color(0xFF254236)
                                    ),

                                shape =
                                    RoundedCornerShape(12.dp)
                            ) {

                                Column(
                                    modifier =
                                        Modifier.padding(10.dp)
                                ) {

                                    Text(
                                        text = "Compressed",

                                        color = Color.White
                                    )

                                    Spacer(
                                        modifier =
                                            Modifier.height(4.dp)
                                    )

                                    Text(
                                        text =
                                            formatFileSize(
                                                report.compressedImageSize
                                            ),

                                        color =
                                            Color(0xFF5EF38C),

                                        fontWeight =
                                            FontWeight.Bold
                                    )
                                }
                            }
                        }




                        Spacer(
                            modifier = Modifier.height(10.dp)
                        )

                        Text(
                            text =
                                report.notes,

                            color = Color.White
                        )
                    }
                }
            }
        }
    }
}


fun formatFileSize(
    size: Long
): String {

    return if (size >= 1024 * 1024) {

        String.format(
            "%.2f MB",
            size / (1024f * 1024f)
        )

    } else {

        String.format(
            "%.0f KB",
            size / 1024f
        )
    }
}