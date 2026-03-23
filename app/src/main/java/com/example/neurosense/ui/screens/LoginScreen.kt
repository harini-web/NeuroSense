package com.example.neurosense.ui.screens

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.fadeIn
import androidx.compose.animation.expandVertically
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.HealthAndSafety
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.text.font.FontWeight
import com.example.neurosense.data.UserProfile
import com.example.neurosense.ui.theme.HealthGreen

@Composable
fun LoginScreen(
    onSubmit: (UserProfile) -> Unit
) {
    var name by remember { mutableStateOf("") }
    var dob by remember { mutableStateOf("") }
    var mobile by remember { mutableStateOf("") }
    var emergency by remember { mutableStateOf("") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .padding(24.dp),
        verticalArrangement = Arrangement.Center
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Icon(
                imageVector = Icons.Default.HealthAndSafety,
                contentDescription = "Health",
                tint = HealthGreen,
                modifier = Modifier
                    .background(HealthGreen.copy(alpha = 0.12f), CircleShape)
                    .padding(12.dp)
            )

            Column {
                Text(
                    text = "NeuroSense",
                    style = MaterialTheme.typography.headlineLarge,
                    fontWeight = FontWeight.Bold
                )
                Text(
                    text = "A smarter approach to understanding stress in everyday life",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.80f)
                )
            }
        }

        Spacer(modifier = Modifier.height(22.dp))

        AnimatedVisibility(visible = true, enter = fadeIn() + expandVertically()) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(MaterialTheme.colorScheme.surface, RoundedCornerShape(28.dp))
                    .padding(18.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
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
                    label = { Text("Emergency Contact Number") }
                )

                Text(
                    text = "Age will be calculated automatically from date of birth.",
                    style = MaterialTheme.typography.bodySmall
                )

                Button(
                    onClick = {
                        onSubmit(
                            UserProfile(
                                name = name.trim(),
                                dateOfBirth = dob.trim(),
                                mobileNumber = mobile.trim(),
                                emergencyContactNumber = emergency.trim()
                            )
                        )
                    },
                    modifier = Modifier.fillMaxWidth(),
                    enabled = name.isNotBlank() &&
                            dob.isNotBlank() &&
                            mobile.isNotBlank() &&
                            emergency.isNotBlank()
                ) {
                    Text("Continue")
                }
            }
        }
    }
}