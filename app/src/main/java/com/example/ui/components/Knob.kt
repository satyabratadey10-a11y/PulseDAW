package com.example.ui.components

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.gestures.detectDragGestures
import androidx.compose.foundation.layout.*
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.example.ui.theme.*
import kotlin.math.cos
import kotlin.math.sin

@Composable
fun Knob(
    modifier: Modifier = Modifier,
    label: String,
    value: Float,
    valueRange: ClosedFloatingPointRange<Float> = 0f..1f,
    onValueChange: (Float) -> Unit,
    formatValue: (Float) -> String = { String.format("%.2f", it) }
) {
    var isDragging by remember { mutableStateOf(false) }

    Column(
        modifier = modifier,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = label,
            style = MaterialTheme.typography.labelSmall,
            color = TextSecondary,
            textAlign = TextAlign.Center
        )

        Spacer(modifier = Modifier.height(4.dp))

        Box(
            modifier = Modifier
                .size(44.dp)
                .pointerInput(Unit) {
                    detectDragGestures(
                        onDragStart = { isDragging = true },
                        onDragEnd = { isDragging = false },
                        onDragCancel = { isDragging = false }
                    ) { change, dragAmount ->
                        change.consume()
                        val range = valueRange.endInclusive - valueRange.start
                        val delta = -dragAmount.y * 0.005f // 1px = 0.5% range approx
                        val newValue = (value + delta * range).coerceIn(valueRange)
                        onValueChange(newValue)
                    }
                },
            contentAlignment = Alignment.Center
        ) {
            Canvas(modifier = Modifier.fillMaxSize()) {
                val strokeWidth = 3.dp.toPx()
                val radius = size.minDimension / 2 - strokeWidth
                val center = Offset(size.width / 2, size.height / 2)

                // Background track
                drawArc(
                    color = SurfaceHigh,
                    startAngle = 135f,
                    sweepAngle = 270f,
                    useCenter = false,
                    style = Stroke(width = strokeWidth, cap = StrokeCap.Round)
                )

                // Active arc
                val normalizedValue = (value - valueRange.start) / (valueRange.endInclusive - valueRange.start)
                val sweep = 270f * normalizedValue
                drawArc(
                    color = if (isDragging) AccentOrange.copy(alpha = 0.8f) else AccentOrange,
                    startAngle = 135f,
                    sweepAngle = sweep,
                    useCenter = false,
                    style = Stroke(width = strokeWidth, cap = StrokeCap.Round)
                )

                // Knob Body
                drawCircle(
                    color = KnobBody,
                    radius = radius - strokeWidth,
                    center = center
                )

                // Indicator Line
                val angleRad = Math.toRadians((135f + sweep).toDouble())
                val indicatorLength = radius - strokeWidth
                drawLine(
                    color = KnobIndicator,
                    start = center,
                    end = Offset(
                        x = center.x + (cos(angleRad) * indicatorLength).toFloat(),
                        y = center.y + (sin(angleRad) * indicatorLength).toFloat()
                    ),
                    strokeWidth = 2.dp.toPx(),
                    cap = StrokeCap.Round
                )
            }
        }

        Spacer(modifier = Modifier.height(4.dp))

        Text(
            text = formatValue(value),
            style = MaterialTheme.typography.labelLarge,
            color = TextPrimary,
            textAlign = TextAlign.Center
        )
    }
}
