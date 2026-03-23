package com.example.neurosense

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.BarChart
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.History
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Warning
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.example.neurosense.data.UserProfile
import com.example.neurosense.navigation.Screen
import com.example.neurosense.ui.screens.DashboardScreen
import com.example.neurosense.ui.screens.HistoryScreen
import com.example.neurosense.ui.screens.InsightsScreen
import com.example.neurosense.ui.screens.LoginScreen
import com.example.neurosense.ui.screens.ProfileScreen
import com.example.neurosense.ui.screens.SosScreen
import com.example.neurosense.ui.theme.NeuroSenseTheme
import com.example.neurosense.viewmodel.HealthViewModel

data class BottomNavItem(
    val route: String,
    val title: String,
    val icon: ImageVector
)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            val healthViewModel: HealthViewModel = viewModel()
            val uiState by healthViewModel.uiState.collectAsStateWithLifecycle()

            NeuroSenseTheme(darkTheme = uiState.isDarkTheme) {
                if (!uiState.isLoggedIn) {
                    LoginScreen(
                        onSubmit = { profile: UserProfile ->
                            healthViewModel.loginOrSaveProfile(profile)
                        }
                    )
                } else {
                    val navController = rememberNavController()

                    val items = listOf(
                        BottomNavItem(Screen.Dashboard.route, "Home", Icons.Default.Home),
                        BottomNavItem(Screen.Insights.route, "Insights", Icons.Default.BarChart),
                        BottomNavItem(Screen.History.route, "History", Icons.Default.History),
                        BottomNavItem(Screen.Sos.route, "SOS", Icons.Default.Warning),
                        BottomNavItem(Screen.Profile.route, "Profile", Icons.Default.Person)
                    )

                    Scaffold(
                        bottomBar = {
                            NavigationBar {
                                val navBackStackEntry by navController.currentBackStackEntryAsState()
                                val currentRoute = navBackStackEntry?.destination?.route

                                items.forEach { item ->
                                    NavigationBarItem(
                                        selected = currentRoute == item.route,
                                        onClick = {
                                            navController.navigate(item.route) {
                                                launchSingleTop = true
                                                restoreState = true
                                                popUpTo(navController.graph.startDestinationId) {
                                                    saveState = true
                                                }
                                            }
                                        },
                                        icon = {
                                            Icon(
                                                imageVector = item.icon,
                                                contentDescription = item.title
                                            )
                                        },
                                        label = { Text(item.title) }
                                    )
                                }
                            }
                        }
                    ) { innerPadding ->
                        NavHost(
                            navController = navController,
                            startDestination = Screen.Dashboard.route,
                            modifier = Modifier.padding(innerPadding)
                        ) {
                            composable(Screen.Dashboard.route) {
                                DashboardScreen(uiState = uiState)
                            }
                            composable(Screen.Insights.route) {
                                InsightsScreen(uiState = uiState)
                            }
                            composable(Screen.History.route) {
                                HistoryScreen(
                                    recentLogs = uiState.recentLogs,
                                    onDeleteWeek = { healthViewModel.deleteLogsFromLastDays(7) },
                                    onDeleteMonth = { healthViewModel.deleteLogsFromLastDays(30) }
                                )
                            }
                            composable(Screen.Sos.route) {
                                SosScreen(
                                    profile = uiState.profile,
                                    threshold = uiState.threshold,
                                    gpsSharingEnabled = uiState.gpsSharingEnabled
                                )
                            }
                            composable(Screen.Profile.route) {
                                ProfileScreen(
                                    profile = uiState.profile,
                                    isDarkTheme = uiState.isDarkTheme,
                                    gpsSharingEnabled = uiState.gpsSharingEnabled,
                                    threshold = uiState.threshold,
                                    onSaveProfile = { healthViewModel.loginOrSaveProfile(it) },
                                    onThemeToggle = { healthViewModel.toggleTheme() },
                                    onGpsToggle = { healthViewModel.setGpsSharing(it) },
                                    onApplyThreshold = { healthViewModel.setThreshold(it) },
                                    onLoadLowStress = { healthViewModel.loadSampleStateLowStress() },
                                    onLoadHighStress = { healthViewModel.loadSampleStateHighStress() },
                                    onLogout = { healthViewModel.logout() }
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}