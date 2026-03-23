package com.example.neurosense.ui.screens

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.fadeIn
import androidx.compose.animation.expandVertically
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AutoGraph
import androidx.compose.material.icons.filled.Bedtime
import androidx.compose.material.icons.filled.Bolt
import androidx.compose.material.icons.filled.Psychology
import androidx.compose.material.icons.filled.TaskAlt
import androidx.compose.material.icons.filled.HealthAndSafety
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.neurosense.data.MentalHealthUiState
import com.example.neurosense.data.burnoutLabel
import com.example.neurosense.data.productivityLabel
import com.example.neurosense.ui.components.InfoCard
import com.example.neurosense.ui.components.MetricCard
import com.example.neurosense.ui.theme.BurnoutPink
import com.example.neurosense.ui.theme.FatigueOrange
import com.example.neurosense.ui.theme.FocusBlue
import com.example.neurosense.ui.theme.HealthGreen
import com.example.neurosense.ui.theme.ProductivityPurple
import com.example.neurosense.ui.theme.StressRed

@Composable
fun DashboardScreen(uiState: MentalHealthUiState) {
    val profile = uiState.profile

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .verticalScroll(rememberScrollState())
            .padding(20.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .background(MaterialTheme.colorScheme.surface, RoundedCornerShape(28.dp))
                .padding(18.dp)
        ) {
            Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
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
                            style = MaterialTheme.typography.titleLarge,
                            fontWeight = FontWeight.Bold
                        )
                        Text(
                            text = "A smarter approach to understanding stress in everyday life",
                            style = MaterialTheme.typography.bodySmall
                        )
                    }
                }

                Spacer(modifier = Modifier.height(4.dp))

                Text(
                    text = "Hello, ${profile.name}",
                    style = MaterialTheme.typography.headlineSmall,
                    fontWeight = FontWeight.Bold
                )
                Text(
                    text = "Age: ${profile.age}",
                    style = MaterialTheme.typography.bodyMedium
                )

                Text(
                    text = "Today’s Activity",
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.SemiBold
                )

                AnimatedVisibility(visible = true, enter = fadeIn() + expandVertically()) {
                    Text(
                        text = uiState.todayActivity,
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.80f)
                    )
                }

                Text(
                    text = "Current State: ${uiState.statusLabel}",
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.SemiBold,
                    color = FocusBlue
                )
            }
        }

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            MetricCard(
                title = "Stress",
                valueText = "${uiState.stressScore}%",
                icon = Icons.Default.Psychology,
                color = StressRed,
                modifier = Modifier.weight(1f)
            )
            MetricCard(
                title = "Focus",
                valueText = "${uiState.focusScore}%",
                icon = Icons.Default.AutoGraph,
                color = FocusBlue,
                modifier = Modifier.weight(1f)
            )
        }

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            MetricCard(
                title = "Fatigue",
                valueText = "${uiState.fatigueScore}%",
                icon = Icons.Default.Bedtime,
                color = FatigueOrange,
                modifier = Modifier.weight(1f)
            )
            MetricCard(
                title = "Productivity",
                valueText = productivityLabel(uiState.productivityScore),
                subtitle = "${uiState.productivityScore}%",
                icon = Icons.Default.TaskAlt,
                color = ProductivityPurple,
                modifier = Modifier.weight(1f)
            )
        }

        MetricCard(
            title = "Burnout Risk",
            valueText = burnoutLabel(uiState.burnoutRiskScore),
            subtitle = "${uiState.burnoutRiskScore}%",
            icon = Icons.Default.Bolt,
            color = BurnoutPink,
            modifier = Modifier.fillMaxWidth()
        )

        InfoCard(
            title = "Why this matters",
            description = "NeuroSense is built for repeated daily wear sessions. Each session is tracked independently and compiled into daily, weekly, and monthly insights for smarter mental wellness monitoring."
        )
    }
}