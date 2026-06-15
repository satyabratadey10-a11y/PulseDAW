package com.example.ui.pianoroll

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.input.pointer.pointerInput
import com.example.ui.theme.*
import kotlin.math.pow

@Composable
fun PianoRollView(
    modifier: Modifier = Modifier,
    onNotePressed: (Float) -> Unit = {},
    onNoteReleased: () -> Unit = {}
) {
    var pressedKeyIndex by remember { mutableStateOf<Int?>(null) }
    
    val keyHeightPx = 40f
    val keyboardWidthPx = 120f
    val totalKeys = 88 // Standard acoustic piano range
    val rootMidiNote = 21 // A0 = 21

    Canvas(
        modifier = modifier
            .fillMaxSize()
            .background(Color(0xFF1A1A1F))
            .pointerInput(Unit) {
                detectTapGestures(
                    onPress = { offset ->
                        // Touch within the vertical keys area
                        if (offset.x <= keyboardWidthPx) {
                            val keyIndex = (offset.y / keyHeightPx).toInt()
                            if (keyIndex in 0 until totalKeys) {
                                pressedKeyIndex = keyIndex
                                
                                val midiNote = rootMidiNote + (totalKeys - 1 - keyIndex)
                                val freq = 440f * 2f.pow((midiNote - 69) / 12f)
                                onNotePressed(freq)
                            }
                        }
                        
                        tryAwaitRelease()
                        pressedKeyIndex = null
                        onNoteReleased()
                    }
                )
            }
    ) {
        val h = size.height
        val w = size.width
        
        val visibleKeys = (h / keyHeightPx).toInt() + 1
        for (i in 0 until visibleKeys) {
            val y = i * keyHeightPx
            // Calculate if it's a black key or white key
            val noteInOctave = (totalKeys - 1 - i) % 12
            val isBlackKey = listOf(1, 4, 6, 9, 11).contains(noteInOctave)
            
            // Draw grid row background
            drawRect(
                color = if (isBlackKey) SurfaceElevated else BackgroundDeep,
                topLeft = Offset(keyboardWidthPx, y),
                size = Size(w - keyboardWidthPx, keyHeightPx)
            )
            // Draw grid row divider
            drawLine(
                color = Color(0xFF3A3A44),
                start = Offset(keyboardWidthPx, y),
                end = Offset(w, y),
                strokeWidth = 1f
            )

            // Draw piano key on the left side
            val keyColor = when {
                pressedKeyIndex == i -> AccentCyan
                isBlackKey -> Color(0xFF0E0E10)
                else -> Color(0xFFF0F0F5)
            }
            drawRect(
                color = keyColor,
                topLeft = Offset(0f, y),
                size = Size(keyboardWidthPx, keyHeightPx)
            )
            // Draw key divider
            drawLine(
                color = Color(0xFF3A3A44),
                start = Offset(0f, y),
                end = Offset(keyboardWidthPx, y),
                strokeWidth = 1f
            )
        }
    }
}
