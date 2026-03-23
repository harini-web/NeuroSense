package com.example.neurosense.navigation

sealed class Screen(val route: String) {
    data object Dashboard : Screen("dashboard")
    data object Insights : Screen("insights")
    data object History : Screen("history")
    data object Sos : Screen("sos")
    data object Profile : Screen("profile")
}