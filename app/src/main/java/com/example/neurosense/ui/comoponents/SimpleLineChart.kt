package com.example.neurosense.ui.components

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.unit.dp
import com.example.neurosense.ui.theme.FocusBlue

@Composable
fun SimpleLineChart(
    points: List<Float>,
    modifier: Modifier = Modifier
) {
    Canvas(
        modifier = modifier
            .fillMaxWidth()
            .height(240.dp)
            .background(MaterialTheme.colorScheme.surface, RoundedCornerShape(24.dp))
    ) {
        if (points.size < 2) return@Canvas

        val maxValue = (points.maxOrNull() ?: 100f).coerceAtLeast(1f)
        val minValue = (points.minOrNull() ?: 0f)
        val range = (maxValue - minValue).coerceAtLeast(1f)

        val leftPadding = 52f
        val topPadding = 24f
        val bottomPadding = 42f
        val rightPadding = 20f

        val chartWidth = size.width - leftPadding - rightPadding
        val chartHeight = size.height - topPadding - bottomPadding

        for (i in 0..4) {
            val y = topPadding + (chartHeight / 4f) * i
            drawLine(
                color = androidx.compose.ui.graphics.Color.LightGray.copy(alpha = 0.45f),
                start = Offset(leftPadding, y),
                end = Offset(size.width - rightPadding, y),
                strokeWidth = 2f
            )
        }

        val xStep = chartWidth / (points.size - 1)

        val offsets = points.mapIndexed { index, value ->
            val normalized = (value - minValue) / range
            val x = leftPadding + index * xStep
            val y = topPadding + chartHeight - (normalized * chartHeight)
            Offset(x, y)
        }

        for (i in 0 until offsets.size - 1) {
            drawLine(
                color = FocusBlue,
                start = offsets[i],
                end = offsets[i + 1],
                strokeWidth = 6f,
                cap = StrokeCap.Round
            )
        }

        offsets.forEach { point ->
            drawCircle(
                color = FocusBlue,
                radius = 6f,
                center = point
            )
        }

        drawRoundRect(
            color = FocusBlue.copy(alpha = 0.10f),
            topLeft = Offset(leftPadding, topPadding),
            size = androidx.compose.ui.geometry.Size(chartWidth, chartHeight),
            style = Stroke(width = 2f)
        )
    }
}