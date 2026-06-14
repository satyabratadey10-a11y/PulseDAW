package com.example.ui.components

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.unit.dp
import com.example.ui.theme.*

@Composable
fun MiniKeyboard(
    modifier: Modifier = Modifier,
    octaves: Int = 3,
    startOctave: Int = 3,
    onNotePressed: (note: Int) -> Unit = {},
    onNoteReleased: (note: Int) -> Unit = {}
) {
    val scrollState = rememberScrollState()
    val whiteKeyWidth = 44.dp
    val totalKeys = octaves * 12
    val numWhiteKeys = octaves * 7
    
    // Simplification for the canvas drawing: White key calculation
    // A full octave has 7 white keys.
    val totalWidth = whiteKeyWidth * numWhiteKeys
    
    Row(
        modifier = modifier
            .fillMaxWidth()
            .height(120.dp)
            .background(BackgroundDeep)
            .horizontalScroll(scrollState)
    ) {
        Box(
            modifier = Modifier
                .width(totalWidth)
                .fillMaxHeight()
                .pointerInput(Unit) {
                    detectTapGestures(
                        onPress = { offset ->
                            // Basic mapping to determine which key was hit.
                            // Real app would track active pointers continuously across the keyboard layout.
                            val isTopHalf = offset.y < size.height * 0.6f
                            val whiteKeyIndex = (offset.x / whiteKeyWidth.toPx()).toInt()
                            
                            val octaveIndex = whiteKeyIndex / 7
                            val noteInOctaveWhite = whiteKeyIndex % 7
                            
                            // Map white key index to chromatic note (0 = C, 2 = D, 4 = E, 5 = F, 7 = G, 9 = A, 11 = B)
                            val mappingBase = intArrayOf(0, 2, 4, 5, 7, 9, 11)
                            var note = (octaveIndex * 12) + mappingBase[noteInOctaveWhite]
                            
                            if (isTopHalf) {
                                // Check if we hit a black key. Black keys are offset.
                                // Simplified black key hitbox calculation:
                                val localX = offset.x % whiteKeyWidth.toPx()
                                if (localX > whiteKeyWidth.toPx() * 0.7f && noteInOctaveWhite != 2 && noteInOctaveWhite != 6) {
                                    note += 1 // Hit black key to the right
                                } else if (localX < whiteKeyWidth.toPx() * 0.3f && noteInOctaveWhite != 0 && noteInOctaveWhite != 3) {
                                    note -= 1 // Hit black key to the left
                                }
                            }
                            
                            val finalNote = note + (startOctave * 12)
                            onNotePressed(finalNote)
                            
                            tryAwaitRelease()
                            onNoteReleased(finalNote)
                        }
                    )
                }
        ) {
            Canvas(modifier = Modifier.fillMaxSize()) {
                val h = size.height
                val wKeyPx = whiteKeyWidth.toPx()
                val bKeyPx = wKeyPx * 0.6f
                val bKeyH = h * 0.6f
                
                // Draw white keys
                for (i in 0 until numWhiteKeys) {
                    val x = i * wKeyPx
                    drawRect(
                        color = Color(0xFFE0E0E0),
                        topLeft = Offset(x + 1, 0f),
                        size = Size(wKeyPx - 2, h)
                    )
                }
                
                // Draw black keys
                val blackKeyOffsets = listOf(1, 2, 4, 5, 6) // relative to 7 white keys
                for (o in 0 until octaves) {
                    val basePosX = o * 7 * wKeyPx
                    for (b in blackKeyOffsets) {
                        val cx = basePosX + (b * wKeyPx)
                        val bx = cx - (bKeyPx / 2)
                        drawRect(
                            color = Color(0xFF1E1E1E),
                            topLeft = Offset(bx, 0f),
                            size = Size(bKeyPx, bKeyH)
                        )
                    }
                }
            }
        }
    }
}
