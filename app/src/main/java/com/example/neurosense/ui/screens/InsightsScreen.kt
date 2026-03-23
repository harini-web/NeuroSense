package com.example.neurosense.ui.screens

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.fadeIn
import androidx.compose.animation.expandVertically
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.BarChart
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.Icon
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.neurosense.data.MentalHealthUiState
import com.example.neurosense.ui.components.InfoCard
import com.example.neurosense.ui.components.SimpleLineChart
import com.example.neurosense.ui.theme.FocusBlue

@Composable
fun InsightsScreen(uiState: MentalHealthUiState) {
    var showInterpretation by remember { mutableStateOf(true) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .verticalScroll(rememberScrollState())
            .padding(20.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Text(
            text = "Insights & Analytics",
            style = MaterialTheme.typography.headlineSmall,
            fontWeight = FontWeight.Bold
        )

        Column(
            modifier = Modifier
                .fillMaxWidth()
                .background(MaterialTheme.colorScheme.surface, RoundedCornerShape(24.dp))
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            Icon(
                imageVector = Icons.Default.BarChart,
                contentDescription = "Chart",
                tint = FocusBlue
            )
            Text(
                text = "Stress Trend Graph",
                style = MaterialTheme.typography.titleLarge,
                fontWeight = FontWeight.SemiBold
            )
            Text(
                text = "Y-Axis: Stress Level (%)",
                style = MaterialTheme.typography.bodyMedium
            )
            Text(
                text = "X-Axis: Session Timeline",
                style = MaterialTheme.typography.bodyMedium
            )
        }

        SimpleLineChart(points = uiState.chartPoints)

        AnimatedVisibility(
            visible = showInterpretation,
            enter = fadeIn() + expandVertically()
        ) {
            InfoCard(
                title = "Interpretation",
                description = "The graph tracks how stress changes across sessions. Higher peaks suggest heavier cognitive load, while lower points reflect better recovery, regulation, and sustained stability."
            )
        }

        InfoCard(
            title = "NeuroSense",
            description = "This design supports multiple daily wear sessions, trend analytics, profile personalization, threshold alerts, and emergency action—making it stronger for real-world mental health monitoring."
        )
    }
}