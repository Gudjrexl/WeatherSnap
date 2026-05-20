package com.example.weathersnap.navigation


import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.weathersnap.presentation.CameraScreen
import com.example.weathersnap.presentation.CreateReportScreen
import com.example.weathersnap.presentation.HomeScreen
import com.example.weathersnap.presentation.SavedReportScreen

@Composable
fun AppNavigation() {

    val navController =
        rememberNavController()

    NavHost(
        navController = navController,
        startDestination =
            Screen.Home.route
    ) {

        composable(
            route = Screen.Home.route
        ) {

            HomeScreen(
                navController = navController
            )
        }

        composable(
            route = Screen.Reports.route
        ) {
            CreateReportScreen(navController)

        }
        composable(
            route = Screen.ReportList.route
        ) {

            SavedReportScreen(
                navController = navController
            )
        }

        composable(
            route = Screen.Camera.route
        ) {

            CameraScreen(

                onImageCaptured = { uri ->

                    navController.previousBackStackEntry
                        ?.savedStateHandle
                        ?.set(
                            "captured_image",
                            uri.toString()
                        )

                    navController.popBackStack()
                },

                onClose = {

                    navController.popBackStack()
                }
            )
        }
    }





}

