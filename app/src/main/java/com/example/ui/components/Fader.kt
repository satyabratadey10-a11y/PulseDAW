package com.example.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.gestures.detectDragGestures
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.example.ui.theme.*

@Composable
fun Fader(
    modifier: Modifier = Modifier,
    value: Float,
    label: String,
    onValueChange: (Float) -> Unit,
    formatValue: (Float) -> String = { "${(it * 100).toInt()}%" }
) {
    var isDragging by remember { mutableStateOf(false) }

    Column(
        modifier = modifier.width(60.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        // Label
        Text(
            text = label,
            style = com.example.ui.theme.Typography.labelSmall,
            color = TextSecondary,
            textAlign = TextAlign.Center
        )

        Spacer(modifier = Modifier.height(8.dp))

        // Fader unit
        BoxWithConstraints(
            modifier = Modifier
                .width(40.dp)
                .weight(1f)
                .pointerInput(Unit) {
                    detectDragGestures(
                        onDragStart = { isDragging = true },
                        onDragEnd = { isDragging = false },
                        onDragCancel = { isDragging = false }
                    ) { change, dragAmount ->
                        change.consume()
                        // Size will be the height of the BoxWithConstraints. It's safe to use size.height inside here,
                        // but let's just use a relative change based on assumption of 200dp max height.
                        // For a real app, track the physical layout height.
                        val delta = -dragAmount.y / 600f // Scaling factor
                        val newValue = (value + delta).coerceIn(0f, 1f)
                        onValueChange(newValue)
                    }
                },
            contentAlignment = Alignment.BottomCenter
        ) {
            val totalHeight = maxHeight

            // Back track
            Box(
                modifier = Modifier
                    .width(4.dp)
                    .fillMaxHeight()
                    .background(SurfaceHigh)
            )

            // Fill track
            Box(
                modifier = Modifier
                    .width(4.dp)
                    .fillMaxHeight(value)
                    .background(
                        Brush.verticalGradient(
                            colors = listOf(AccentOrange, AccentYellow)
                        )
                    )
            )

            // Thumb
            Box(
                modifier = Modifier
                    .offset(y = -(totalHeight * value))
                    .width(40.dp)
                    .height(16.dp)
                    .clip(RoundedCornerShape(4.dp))
                    .background(SurfaceElevated)
            ) {
                // Notch
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(2.dp)
                        .background(AccentOrange)
                        .align(Alignment.Center)
                )
            }
        }

        Spacer(modifier = Modifier.height(8.dp))

        // Value text
        Text(
            text = formatValue(value),
            style = com.example.ui.theme.Typography.labelLarge,
            color = TextPrimary
        )
    }
}
