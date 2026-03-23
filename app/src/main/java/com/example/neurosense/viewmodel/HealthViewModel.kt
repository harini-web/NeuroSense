package com.example.neurosense.viewmodel

import androidx.lifecycle.ViewModel
import com.example.neurosense.data.MentalHealthUiState
import com.example.neurosense.data.SessionLog
import com.example.neurosense.data.UserProfile
import com.example.neurosense.data.calculateAgeFromDob
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import java.time.LocalDateTime
import java.util.UUID

class HealthViewModel : ViewModel() {

    private val initialLogs = listOf(
        SessionLog(
            id = UUID.randomUUID().toString(),
            startTime = LocalDateTime.now().minusHours(2),
            durationMinutes = 38,
            stressScore = 44,
            focusScore = 70,
            fatigueScore = 28,
            productivityScore = 72,
            burnoutRiskScore = 22,
            statusLabel = "Focused"
        ),
        SessionLog(
            id = UUID.randomUUID().toString(),
            startTime = LocalDateTime.now().minusHours(6),
            durationMinutes = 25,
            stressScore = 58,
            focusScore = 52,
            fatigueScore = 36,
            productivityScore = 55,
            burnoutRiskScore = 41,
            statusLabel = "Moderate"
        )
    )

    private val _uiState = MutableStateFlow(
        MentalHealthUiState(
            isLoggedIn = false,
            profile = UserProfile(),
            isDarkTheme = false,
            gpsSharingEnabled = true,
            threshold = 75f,
            recentLogs = initialLogs
        )
    )
    val uiState: StateFlow<MentalHealthUiState> = _uiState.asStateFlow()

    init {
        refreshDashboardFromLogs()
    }

    fun loginOrSaveProfile(profile: UserProfile) {
        val finalProfile = profile.copy(age = calculateAgeFromDob(profile.dateOfBirth))
        _uiState.value = _uiState.value.copy(
            isLoggedIn = true,
            profile = finalProfile
        )
    }

    fun logout() {
        _uiState.value = _uiState.value.copy(
            isLoggedIn = false,
            profile = UserProfile()
        )
    }

    fun toggleTheme() {
        _uiState.value = _uiState.value.copy(
            isDarkTheme = !_uiState.value.isDarkTheme
        )
    }

    fun setThreshold(value: Float) {
        _uiState.value = _uiState.value.copy(threshold = value)
    }

    fun setGpsSharing(enabled: Boolean) {
        _uiState.value = _uiState.value.copy(gpsSharingEnabled = enabled)
    }

    fun loadSampleStateLowStress() {
        addSessionLog(
            stress = 22,
            focus = 76,
            fatigue = 20,
            productivity = 82,
            burnoutRisk = 18,
            label = "Healthy"
        )
    }

    fun loadSampleStateHighStress() {
        addSessionLog(
            stress = 84,
            focus = 39,
            fatigue = 63,
            productivity = 32,
            burnoutRisk = 80,
            label = "High Stress"
        )
    }

    fun addSessionLog(
        stress: Int,
        focus: Int,
        fatigue: Int,
        productivity: Int,
        burnoutRisk: Int,
        label: String
    ) {
        val newLog = SessionLog(
            id = UUID.randomUUID().toString(),
            startTime = LocalDateTime.now(),
            durationMinutes = 30,
            stressScore = stress,
            focusScore = focus,
            fatigueScore = fatigue,
            productivityScore = productivity,
            burnoutRiskScore = burnoutRisk,
            statusLabel = label
        )

        _uiState.value = _uiState.value.copy(
            recentLogs = listOf(newLog) + _uiState.value.recentLogs
        )
        refreshDashboardFromLogs()
    }

    fun deleteLogsFromLastDays(days: Long) {
        val cutoff = LocalDateTime.now().minusDays(days)
        _uiState.value = _uiState.value.copy(
            recentLogs = _uiState.value.recentLogs.filter { it.startTime.isBefore(cutoff) }
        )
        refreshDashboardFromLogs()
    }

    private fun refreshDashboardFromLogs() {
        val latest = _uiState.value.recentLogs.firstOrNull()

        val chart = _uiState.value.recentLogs
            .sortedBy { it.startTime }
            .takeLast(10)
            .map { it.stressScore.toFloat() }

        val todayCount = _uiState.value.recentLogs.count {
            it.startTime.toLocalDate() == LocalDateTime.now().toLocalDate()
        }

        _uiState.value = _uiState.value.copy(
            stressScore = latest?.stressScore ?: 42,
            focusScore = latest?.focusScore ?: 68,
            fatigueScore = latest?.fatigueScore ?: 36,
            productivityScore = latest?.productivityScore ?: 62,
            burnoutRiskScore = latest?.burnoutRiskScore ?: 28,
            statusLabel = latest?.statusLabel ?: "Stable",
            chartPoints = if (chart.isEmpty()) listOf(35f, 42f, 48f, 39f) else chart,
            todayActivity = "$todayCount session(s) recorded today. Latest state: ${latest?.statusLabel ?: "Stable"}."
        )
    }
}