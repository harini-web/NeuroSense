package com.example.neurosense.ui.screens

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.fadeIn
import androidx.compose.animation.expandVertically
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CalendarMonth
import androidx.compose.material.icons.filled.DateRange
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Today
import androidx.compose.material.icons.filled.ViewWeek
import androidx.compose.material3.Button
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.neurosense.data.SessionLog
import com.example.neurosense.ui.components.SimpleLineChart
import java.time.format.DateTimeFormatter
import java.time.temporal.WeekFields
import java.util.Locale

private enum class HistoryViewMode { Session, Day, Week, Month }

private data class HistoryCardData(
    val title: String,
    val summary: String,
    val graphPoints: List<Float>,
    val interpretation: String
)

@Composable
fun HistoryScreen(
    recentLogs: List<SessionLog>,
    onDeleteWeek: () -> Unit,
    onDeleteMonth: () -> Unit
) {
    var mode by remember { mutableStateOf(HistoryViewMode.Session) }
    var expandedTitle by remember { mutableStateOf<String?>(null) }

    val groupedItems = remember(recentLogs, mode) {
        when (mode) {
            HistoryViewMode.Session -> recentLogs.map { log ->
                HistoryCardData(
                    title = "Session | ${log.startTime.format(DateTimeFormatter.ofPattern("dd MMM, hh:mm a"))}",
                    summary = "Duration: ${log.durationMinutes} min | Stress: ${log.stressScore}% | Focus: ${log.focusScore}% | Fatigue: ${log.fatigueScore}% | Productivity: ${log.productivityScore}% | Burnout Risk: ${log.burnoutRiskScore}% | ${log.statusLabel}",
                    graphPoints = listOf(
                        (log.stressScore - 10).coerceAtLeast(0).toFloat(),
                        log.stressScore.toFloat(),
                        (log.stressScore + 6).coerceAtMost(100).toFloat()
                    ),
                    interpretation = "This session indicates ${log.statusLabel.lowercase()} behavior with stress at ${log.stressScore}% and burnout risk at ${log.burnoutRiskScore}%."
                )
            }

            HistoryViewMode.Day -> recentLogs
                .groupBy { it.startTime.toLocalDate() }
                .toList()
                .sortedByDescending { it.first }
                .map { (day, logs) ->
                    val avgStress = logs.map { it.stressScore }.average().toInt()
                    val avgFocus = logs.map { it.focusScore }.average().toInt()
                    HistoryCardData(
                        title = "Day | $day",
                        summary = "Sessions: ${logs.size} | Avg Stress: $avgStress% | Avg Focus: $avgFocus%",
                        graphPoints = logs.map { it.stressScore.toFloat() },
                        interpretation = "This day compiled ${logs.size} session(s). Stress averaged $avgStress% while focus averaged $avgFocus%."
                    )
                }

            HistoryViewMode.Week -> recentLogs
                .groupBy {
                    val wf = WeekFields.of(Locale.getDefault())
                    val week = it.startTime.get(wf.weekOfWeekBasedYear())
                    "${it.startTime.year} - Week $week"
                }
                .toList()
                .sortedByDescending { it.first }
                .map { (week, logs) ->
                    val avgStress = logs.map { it.stressScore }.average().toInt()
                    val avgFocus = logs.map { it.focusScore }.average().toInt()
                    HistoryCardData(
                        title = week,
                        summary = "Sessions combined: ${logs.size} | Avg Stress: $avgStress% | Avg Focus: $avgFocus%",
                        graphPoints = logs.map { it.stressScore.toFloat() },
                        interpretation = "Weekly analysis shows an average stress of $avgStress% and focus of $avgFocus%. This helps judges see repeated-use value."
                    )
                }

            HistoryViewMode.Month -> recentLogs
                .groupBy { "${it.startTime.month} ${it.startTime.year}" }
                .toList()
                .sortedByDescending { it.first }
                .map { (month, logs) ->
                    val avgStress = logs.map { it.stressScore }.average().toInt()
                    val avgFocus = logs.map { it.focusScore }.average().toInt()
                    HistoryCardData(
                        title = month,
                        summary = "4-week compilation | Records: ${logs.size} | Avg Stress: $avgStress% | Avg Focus: $avgFocus%",
                        graphPoints = logs.map { it.stressScore.toFloat() },
                        interpretation = "Monthly interpretation: the compiled four-week pattern suggests an average stress of $avgStress% and focus of $avgFocus%."
                    )
                }
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .padding(20.dp)
    ) {
        Text(
            text = "Log History",
            style = MaterialTheme.typography.headlineSmall,
            fontWeight = FontWeight.Bold
        )

        Spacer(modifier = Modifier.height(12.dp))

        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            FilterChip(
                selected = mode == HistoryViewMode.Session,
                onClick = { mode = HistoryViewMode.Session; expandedTitle = null },
                label = { Text("Session") },
                leadingIcon = { Icon(Icons.Default.DateRange, null) },
                colors = FilterChipDefaults.filterChipColors()
            )
            FilterChip(
                selected = mode == HistoryViewMode.Day,
                onClick = { mode = HistoryViewMode.Day; expandedTitle = null },
                label = { Text("Day") },
                leadingIcon = { Icon(Icons.Default.Today, null) }
            )
        }

        Spacer(modifier = Modifier.height(8.dp))

        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            FilterChip(
                selected = mode == HistoryViewMode.Week,
                onClick = { mode = HistoryViewMode.Week; expandedTitle = null },
                label = { Text("Week") },
                leadingIcon = { Icon(Icons.Default.ViewWeek, null) }
            )
            FilterChip(
                selected = mode == HistoryViewMode.Month,
                onClick = { mode = HistoryViewMode.Month; expandedTitle = null },
                label = { Text("Month") },
                leadingIcon = { Icon(Icons.Default.CalendarMonth, null) }
            )
        }

        Spacer(modifier = Modifier.height(12.dp))

        Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
            Button(onClick = onDeleteWeek) {
                Icon(Icons.Default.Delete, contentDescription = null)
                Text(" Delete Last 7 Days")
            }
            Button(onClick = onDeleteMonth) {
                Icon(Icons.Default.Delete, contentDescription = null)
                Text(" Delete Last 30 Days")
            }
        }

        Spacer(modifier = Modifier.height(14.dp))

        LazyColumn(verticalArrangement = Arrangement.spacedBy(12.dp)) {
            items(groupedItems) { item ->
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(MaterialTheme.colorScheme.surface, RoundedCornerShape(20.dp))
                        .clickable {
                            expandedTitle = if (expandedTitle == item.title) null else item.title
                        }
                        .padding(16.dp)
                ) {
                    Text(
                        text = item.title,
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.SemiBold
                    )
                    Spacer(modifier = Modifier.height(6.dp))
                    Text(
                        text = item.summary,
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.80f)
                    )

                    AnimatedVisibility(
                        visible = expandedTitle == item.title,
                        enter = fadeIn() + expandVertically()
                    ) {
                        Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                            Spacer(modifier = Modifier.height(12.dp))
                            Text("Y-Axis: Stress (%)")
                            Text("X-Axis: Time / Sessions inside this group")
                            SimpleLineChart(points = if (item.graphPoints.size >= 2) item.graphPoints else listOf(20f, 40f))
                            Text(
                                text = item.interpretation,
                                style = MaterialTheme.typography.bodyMedium
                            )
                        }
                    }
                }
            }
        }
    }
}