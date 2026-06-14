package com.example.ui.components

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.width
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.unit.dp
import com.example.ui.theme.*

@Composable
fun VuMeter(
    modifier: Modifier = Modifier,
    levelLeft: Float,
    levelRight: Float,
    isClipping: Boolean
) {
    // levelLeft/Right should be 0.0 to 1.0
    
    Box(modifier = modifier) {
        Canvas(modifier = Modifier.fillMaxHeight().width(16.dp)) {
            val h = size.height
            val w = size.width
            val channelW = w / 2 - 1.dp.toPx()
            
            // Draw backgrounds
            drawRect(
                color = SurfaceHigh,
                topLeft = Offset(0f, 0f),
                size = Size(channelW, h)
            )
            drawRect(
                color = SurfaceHigh,
                topLeft = Offset(w - channelW, 0f),
                size = Size(channelW, h)
            )
            
            // Function to draw meter bar based on level and color thresholds
            fun drawLevelMeter(level: Float, startX: Float) {
                // Convert linear level to dB approximation or just use raw 0..1 for UI demo
                // Green: 0 -> 0.75, Yellow: 0.75 -> 0.9, Red: >0.9
                
                if (level <= 0f) return
                
                val fillH = level * h
                val startY = h - fillH
                
                // For simplicity in Canvas, draw colored rectangles overlaid using clipRect or just segments.
                // We will just draw a gradient or simple segments.
                
                val greenH = h * 0.75f
                val yellowH = h * 0.15f
                
                // Draw green rect
                val gY = maxOf(startY, h - greenH)
                val gH = h - gY
                if (gH > 0) drawRect(color = MeterGreen, topLeft = Offset(startX, gY), size = Size(channelW, gH))
                
                // Draw yellow rect
                val yY = maxOf(startY, h - greenH - yellowH)
                val yH = h - greenH - yY
                if (yH > 0) drawRect(color = MeterYellow, topLeft = Offset(startX, yY), size = Size(channelW, yH))
                
                // Draw red rect
                val rY = startY
                val rH = h - greenH - yellowH - rY
                if (rH > 0) drawRect(color = MeterRed, topLeft = Offset(startX, rY), size = Size(channelW, rH))
            }
            
            drawLevelMeter(levelLeft, 0f)
            drawLevelMeter(levelRight, w - channelW)
            
            // Clip Indicator
            if (isClipping) {
                drawRect(
                    color = MeterRed,
                    topLeft = Offset(0f, 0f),
                    size = Size(w, 4.dp.toPx())
                )
            }
        }
    }
}
