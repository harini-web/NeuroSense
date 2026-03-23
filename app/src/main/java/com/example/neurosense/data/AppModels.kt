package com.example.neurosense.data

import java.time.LocalDate
import java.time.LocalDateTime

data class UserProfile(
    val name: String = "",
    val dateOfBirth: String = "",
    val age: Int = 0,
    val mobileNumber: String = "",
    val emergencyContactNumber: String = ""
)

data class SessionLog(
    val id: String,
    val startTime: LocalDateTime,
    val durationMinutes: Int,
    val stressScore: Int,
    val focusScore: Int,
    val fatigueScore: Int,
    val productivityScore: Int,
    val burnoutRiskScore: Int,
    val statusLabel: String
)

data class MentalHealthUiState(
    val isLoggedIn: Boolean = false,
    val profile: UserProfile = UserProfile(),
    val isDarkTheme: Boolean = false,
    val gpsSharingEnabled: Boolean = true,
    val threshold: Float = 75f,
    val stressScore: Int = 42,
    val focusScore: Int = 68,
    val fatigueScore: Int = 36,
    val productivityScore: Int = 62,
    val burnoutRiskScore: Int = 28,
    val statusLabel: String = "Stable",
    val todayActivity: String = "No sessions recorded today yet.",
    val chartPoints: List<Float> = listOf(35f, 42f, 48f, 39f, 50f, 44f),
    val recentLogs: List<SessionLog> = emptyList()
)

fun productivityLabel(score: Int): String {
    return when {
        score >= 75 -> "High"
        score >= 50 -> "Moderate"
        else -> "Low"
    }
}

fun burnoutLabel(score: Int): String {
    return when {
        score >= 75 -> "High Risk"
        score >= 50 -> "Moderate Risk"
        else -> "Low Risk"
    }
}

fun parseDob(dob: String): LocalDate? {
    return try {
        val parts = dob.split("/")
        if (parts.size != 3) return null
        LocalDate.of(parts[2].toInt(), parts[1].toInt(), parts[0].toInt())
    } catch (_: Exception) {
        null
    }
}

fun calculateAgeFromDob(dob: String): Int {
    val date = parseDob(dob) ?: return 0
    val today = LocalDate.now()
    var age = today.year - date.year
    if (
        today.monthValue < date.monthValue ||
        (today.monthValue == date.monthValue && today.dayOfMonth < date.dayOfMonth)
    ) {
        age--
    }
    return age.coerceAtLeast(0)
}