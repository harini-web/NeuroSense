package com.example.neurosense.data

import android.content.Context

class PreferencesRepository(context: Context) {

    private val prefs = context.getSharedPreferences("neurosense_prefs", Context.MODE_PRIVATE)

    fun saveProfile(profile: UserProfile) {
        prefs.edit()
            .putBoolean("isLoggedIn", true)
            .putString("name", profile.name)
            .putString("dob", profile.dateOfBirth)
            .putInt("age", profile.age)
            .putString("mobile", profile.mobileNumber)
            .putString("emergency", profile.emergencyContactNumber)
            .apply()
    }

    fun getProfile(): UserProfile {
        return UserProfile(
            name = prefs.getString("name", "") ?: "",
            dateOfBirth = prefs.getString("dob", "") ?: "",
            age = prefs.getInt("age", 0),
            mobileNumber = prefs.getString("mobile", "") ?: "",
            emergencyContactNumber = prefs.getString("emergency", "") ?: ""
        )
    }

    fun isLoggedIn(): Boolean = prefs.getBoolean("isLoggedIn", false)

    fun saveDarkTheme(enabled: Boolean) {
        prefs.edit().putBoolean("darkTheme", enabled).apply()
    }

    fun getDarkTheme(): Boolean = prefs.getBoolean("darkTheme", false)

    fun saveThreshold(value: Float) {
        prefs.edit().putFloat("threshold", value).apply()
    }

    fun getThreshold(): Float = prefs.getFloat("threshold", 75f)

    fun saveGpsSharing(enabled: Boolean) {
        prefs.edit().putBoolean("gpsSharing", enabled).apply()
    }

    fun getGpsSharing(): Boolean = prefs.getBoolean("gpsSharing", true)

    fun logout() {
        prefs.edit()
            .remove("isLoggedIn")
            .remove("name")
            .remove("dob")
            .remove("age")
            .remove("mobile")
            .remove("emergency")
            .apply()
    }
}