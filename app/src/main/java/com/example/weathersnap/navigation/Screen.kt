package com.example.weathersnap.navigation


sealed class Screen(

    val route: String
) {

    data object Home : Screen(
        route = "home"
    )

    data object Reports : Screen(
        route = "reports"
    )

    data object Camera : Screen(
        route = "camera"
    )


    data object ReportList : Screen(
        route = "report_list"
    )
}