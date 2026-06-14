package com.example.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.example.ui.theme.*

@Composable
fun TransportBar(
    modifier: Modifier = Modifier,
    isPlaying: Boolean,
    isRecording: Boolean,
    bpm: Int,
    timeSignature: String,
    position: String,
    onPlayPauseClick: () -> Unit,
    onRecordClick: () -> Unit,
    onStopClick: () -> Unit
) {
    Row(
        modifier = modifier
            .fillMaxWidth()
            .height(56.dp)
            .background(SurfaceElevated)
            .padding(horizontal = 8.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        // Playback Controls
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(4.dp)
        ) {
            // Stop
            IconButton(onClick = onStopClick) {
                Icon(
                    imageVector = Icons.Default.Stop,
                    contentDescription = "Stop",
                    tint = TextPrimary
                )
            }
            
            // Play/Pause
            IconButton(
                onClick = onPlayPauseClick,
                modifier = Modifier
                    .size(48.dp)
                    .clip(androidx.compose.foundation.shape.CircleShape)
                    .background(if (isPlaying) AccentGreen else SurfaceHigh)
            ) {
                Icon(
                    imageVector = if (isPlaying) Icons.Default.Pause else Icons.Default.PlayArrow,
                    contentDescription = if (isPlaying) "Pause" else "Play",
                    tint = if (isPlaying) BackgroundDeep else TextPrimary
                )
            }
            
            // Record
            IconButton(
                onClick = onRecordClick,
                modifier = Modifier
                    .size(48.dp)
                    .clip(androidx.compose.foundation.shape.CircleShape)
                    .background(if (isRecording) AccentRed else SurfaceHigh)
            ) {
                Icon(
                    imageVector = Icons.Default.FiberManualRecord,
                    contentDescription = "Record",
                    tint = if (isRecording) TextPrimary else AccentRed
                )
            }
        }
        
        // Display Screen
        Box(
            modifier = Modifier
                .width(180.dp)
                .fillMaxHeight(0.7f)
                .background(BackgroundDeep)
                .padding(horizontal = 8.dp),
            contentAlignment = Alignment.Center
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column {
                    Text(text = "SONG", style = Typography.labelSmall, color = AccentOrange)
                    Text(text = position, style = Typography.labelLarge, color = AccentGreen)
                }
                
                Column(horizontalAlignment = Alignment.End) {
                    Text(text = "$bpm BPM", style = Typography.labelLarge, color = TextPrimary)
                    Text(text = timeSignature, style = Typography.labelSmall, color = TextSecondary)
                }
            }
        }
        
        // Settings & Utils
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(4.dp)
        ) {
            IconButton(onClick = { /* Undo */ }) {
                Icon(
                    imageVector = Icons.Default.Undo,
                    contentDescription = "Undo",
                    tint = TextSecondary
                )
            }
            IconButton(onClick = { /* Metronome toggle */ }) {
                Icon(
                    imageVector = Icons.Default.Hearing, // Temporary icon for metronome
                    contentDescription = "Metronome",
                    tint = TextSecondary
                )
            }
        }
    }
}
