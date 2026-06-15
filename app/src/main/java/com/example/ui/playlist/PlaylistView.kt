package com.example.ui.playlist

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import com.example.ui.theme.*

@Composable
fun PlaylistView(modifier: Modifier = Modifier) {
    Canvas(
        modifier = modifier
            .fillMaxSize()
            .background(BackgroundDeep)
    ) {
        val trackHeight = 80f
        val numTracks = (size.height / trackHeight).toInt() + 1
        
        // Draw track backgrounds
        for (i in 0 until numTracks) {
            val y = i * trackHeight
            drawRect(
                color = if (i % 2 == 0) SurfacePrimary else SurfaceElevated,
                topLeft = Offset(0f, y),
                size = Size(size.width, trackHeight)
            )
            // Draw track divider
            drawLine(
                color = BorderSubtle,
                start = Offset(0f, y),
                end = Offset(size.width, y)
            )
        }
        
        // Draw pseudo pattern block
        drawRect(
            color = AccentCyan.copy(alpha = 0.5f),
            topLeft = Offset(100f, trackHeight * 1 + 5f),
            size = Size(300f, trackHeight - 10f)
        )
        // Outline
        drawRect(
            color = AccentCyan,
            topLeft = Offset(100f, trackHeight * 1 + 5f),
            size = Size(300f, trackHeight - 10f),
            style = androidx.compose.ui.graphics.drawscope.Stroke(width = 2f)
        )
        
        // Draw pseudo pattern block 2
        drawRect(
            color = AccentPurple.copy(alpha = 0.5f),
            topLeft = Offset(450f, trackHeight * 2 + 5f),
            size = Size(200f, trackHeight - 10f)
        )
        drawRect(
            color = AccentPurple,
            topLeft = Offset(450f, trackHeight * 2 + 5f),
            size = Size(200f, trackHeight - 10f),
            style = androidx.compose.ui.graphics.drawscope.Stroke(width = 2f)
        )
        
        // Draw timeline ruler
        drawRect(
            color = SurfaceHigh,
            topLeft = Offset(0f, 0f),
            size = Size(size.width, 30f)
        )
        
        // Draw playhead
        drawLine(
            color = AccentGreen,
            start = Offset(150f, 0f),
            end = Offset(150f, size.height),
            strokeWidth = 3f
        )
    }
}
