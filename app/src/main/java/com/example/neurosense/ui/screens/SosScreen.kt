package com.example.neurosense.ui.screens

import android.content.Intent
import android.net.Uri
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.expandVertically
import androidx.compose.animation.fadeIn
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Call
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material.icons.filled.Warning
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import com.example.neurosense.data.UserProfile
import com.example.neurosense.ui.components.InfoCard
import com.example.neurosense.ui.theme.StressRed

@Composable
fun SosScreen(
    profile: UserProfile,
    threshold: Float,
    gpsSharingEnabled: Boolean
) {
    val context = LocalContext.current
    var autoAlert by remember { mutableStateOf(true) }

    val locationText = if (gpsSharingEnabled) {
        "GPS sharing enabled. Live location integration can be added next."
    } else {
        "GPS sharing disabled."
    }

    fun sendSmsAlert() {
        val message = buildString {
            append("NeuroSense SOS Alert.\n")
            append("User: ${profile.name}\n")
            append("Stress threshold exceeded.\n")
            append(locationText)
        }

        val intent = Intent(Intent.ACTION_SENDTO).apply {
            data = Uri.parse("smsto:${profile.emergencyContactNumber}")
            putExtra("sms_body", message)
        }
        context.startActivity(intent)
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .verticalScroll(rememberScrollState())
            .padding(20.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Text(
            text = "Emergency & Alerting",
            style = MaterialTheme.typography.headlineSmall
        )

        InfoCard(
            title = "Primary Alert Contact",
            description = "Emergency SOS will be sent to: ${profile.emergencyContactNumber.ifBlank { "Not added yet" }}"
        )

        InfoCard(
            title = "Threshold Trigger",
            description = "Automatic local alert is recommended when stress crosses ${threshold.toInt()}%."
        )

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Text("Enable automatic SOS")
            Switch(
                checked = autoAlert,
                onCheckedChange = { autoAlert = it }
            )
        }

        AnimatedVisibility(
            visible = autoAlert,
            enter = fadeIn() + expandVertically()
        ) {
            InfoCard(
                title = "How this works",
                description = "When the threshold is crossed, the app can show a notification and allow immediate SOS sharing."
            )
        }

        InfoCard(
            title = "GPS Sharing",
            description = locationText
        )

        Button(
            onClick = { },
            modifier = Modifier.fillMaxWidth()
        ) {
            Icon(Icons.Default.LocationOn, contentDescription = null)
            Text(" GPS Ready")
        }

        Button(
            onClick = { sendSmsAlert() },
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(20.dp),
            colors = ButtonDefaults.buttonColors(containerColor = StressRed)
        ) {
            Icon(Icons.Default.Warning, contentDescription = null)
            Text(" Send SOS Alert")
        }

        Button(
            onClick = {
                val intent = Intent(Intent.ACTION_DIAL).apply {
                    data = Uri.parse("tel:${profile.emergencyContactNumber}")
                }
                context.startActivity(intent)
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Icon(Icons.Default.Call, contentDescription = null)
            Text(" Call Emergency Contact")
        }

        androidx.compose.foundation.layout.Spacer(
            modifier = Modifier.height(24.dp)
        )
    }
}