package com.example.neurosense.ui.screens

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.expandVertically
import androidx.compose.animation.fadeIn
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.DarkMode
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material.icons.filled.LightMode
import androidx.compose.material.icons.filled.Logout
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Slider
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.material3.Icon
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.neurosense.data.UserProfile
import com.example.neurosense.ui.components.InfoCard

@Composable
fun ProfileScreen(
    profile: UserProfile,
    isDarkTheme: Boolean,
    gpsSharingEnabled: Boolean,
    threshold: Float,
    onSaveProfile: (UserProfile) -> Unit,
    onThemeToggle: () -> Unit,
    onGpsToggle: (Boolean) -> Unit,
    onApplyThreshold: (Float) -> Unit,
    onLoadLowStress: () -> Unit,
    onLoadHighStress: () -> Unit,
    onLogout: () -> Unit
) {
    var editMode by remember { mutableStateOf(false) }

    var name by remember(profile) { mutableStateOf(profile.name) }
    var dob by remember(profile) { mutableStateOf(profile.dateOfBirth) }
    var mobile by remember(profile) { mutableStateOf(profile.mobileNumber) }
    var emergency by remember(profile) { mutableStateOf(profile.emergencyContactNumber) }
    var pendingThreshold by remember(threshold) { mutableFloatStateOf(threshold) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .verticalScroll(rememberScrollState())
            .padding(20.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Text(
            text = "Profile & Settings",
            style = MaterialTheme.typography.headlineSmall
        )

        InfoCard(
            title = "User Profile",
            description = "Name: ${profile.name}\nAge: ${profile.age}\nDOB: ${profile.dateOfBirth}\nMobile: ${profile.mobileNumber}\nEmergency: ${profile.emergencyContactNumber}"
        )

        Button(
            onClick = { editMode = !editMode },
            modifier = Modifier.fillMaxWidth()
        ) {
            Icon(Icons.Default.Edit, contentDescription = null)
            Text(if (editMode) " Edit Panel Open" else " Edit Profile")
        }

        AnimatedVisibility(
            visible = editMode,
            enter = fadeIn() + expandVertically()
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(MaterialTheme.colorScheme.surface, RoundedCornerShape(24.dp))
                    .padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                OutlinedTextField(
                    value = name,
                    onValueChange = { name = it },
                    modifier = Modifier.fillMaxWidth(),
                    label = { Text("Name") }
                )
                OutlinedTextField(
                    value = dob,
                    onValueChange = { dob = it },
                    modifier = Modifier.fillMaxWidth(),
                    label = { Text("Date of Birth") },
                    placeholder = { Text("DD/MM/YYYY") }
                )
                OutlinedTextField(
                    value = mobile,
                    onValueChange = { mobile = it },
                    modifier = Modifier.fillMaxWidth(),
                    label = { Text("Mobile Number") }
                )
                OutlinedTextField(
                    value = emergency,
                    onValueChange = { emergency = it },
                    modifier = Modifier.fillMaxWidth(),
                    label = { Text("Emergency Contact") }
                )

                Button(
                    onClick = {
                        onSaveProfile(
                            UserProfile(
                                name = name,
                                dateOfBirth = dob,
                                mobileNumber = mobile,
                                emergencyContactNumber = emergency
                            )
                        )
                        editMode = false
                    },
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text("Save Profile")
                }
            }
        }

        Column(
            modifier = Modifier
                .fillMaxWidth()
                .background(MaterialTheme.colorScheme.surface, RoundedCornerShape(24.dp))
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Text("Stress Alert Threshold: ${pendingThreshold.toInt()}%")
            Slider(
                value = pendingThreshold,
                onValueChange = { pendingThreshold = it },
                valueRange = 0f..100f
            )
            Button(
                onClick = { onApplyThreshold(pendingThreshold) },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Apply Threshold")
            }
        }

        Column(
            modifier = Modifier
                .fillMaxWidth()
                .background(MaterialTheme.colorScheme.surface, RoundedCornerShape(24.dp))
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Text("Appearance & Safety")

            Button(
                onClick = onThemeToggle,
                modifier = Modifier.fillMaxWidth()
            ) {
                Icon(
                    if (isDarkTheme) Icons.Default.LightMode else Icons.Default.DarkMode,
                    contentDescription = null
                )
                Text(if (isDarkTheme) " Switch to Light Mode" else " Switch to Dark Mode")
            }

            androidx.compose.foundation.layout.Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text("Share GPS in SOS")
                Switch(
                    checked = gpsSharingEnabled,
                    onCheckedChange = onGpsToggle
                )
            }

            Text(
                text = "GPS sharing helps attach location in emergency SMS alerts.",
                style = MaterialTheme.typography.bodySmall
            )
        }

        Button(
            onClick = onLoadLowStress,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Load Low Stress Demo")
        }

        Button(
            onClick = onLoadHighStress,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Load High Stress Demo")
        }

        Spacer(modifier = Modifier.height(8.dp))

        Button(
            onClick = onLogout,
            modifier = Modifier.fillMaxWidth()
        ) {
            Icon(Icons.Default.Logout, contentDescription = null)
            Text(" Logout")
        }
    }
}