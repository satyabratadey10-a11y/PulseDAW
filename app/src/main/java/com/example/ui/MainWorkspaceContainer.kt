package com.example.ui

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.tween
import androidx.compose.animation.slideInVertically
import androidx.compose.animation.slideOutVertically
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Close
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.TextButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.zIndex
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.ui.browser.BrowserPanel
import com.example.ui.components.TransportBar
import com.example.ui.pianoroll.PianoRollView
import com.example.ui.playlist.PlaylistView
import com.example.ui.theme.BackgroundDeep
import com.example.ui.theme.SurfacePrimary
import com.example.ui.theme.TextPrimary

@Composable
fun MainWorkspaceContainer(
    modifier: Modifier = Modifier,
    viewModel: PulseDawViewModel = viewModel()
) {
    val overlayState by viewModel.overlayState.collectAsState()
    val isPlaying by viewModel.isPlaying.collectAsState()
    val bpm by viewModel.bpm.collectAsState()

    // Base container
    Box(modifier = modifier.fillMaxSize().background(BackgroundDeep)) {
        // Layer 1: PlaylistView (Permanent root background)
        PlaylistView(
            modifier = Modifier
                .fillMaxSize()
                .padding(top = 56.dp) // Leave space for transport
                .zIndex(0f)
        )

        // Bottom control strip for quickly opening overlays
        Row(
            modifier = Modifier
                .align(Alignment.BottomStart)
                .fillMaxWidth()
                .height(48.dp)
                .background(SurfacePrimary)
                .zIndex(1f),
            horizontalArrangement = Arrangement.SpaceEvenly,
            verticalAlignment = Alignment.CenterVertically
        ) {
            TextButton(onClick = { viewModel.setOverlayState(OverlayState.PIANO_ROLL) }) {
                Text("PIANO ROLL", color = TextPrimary)
            }
            TextButton(onClick = { viewModel.setOverlayState(OverlayState.MIXER) }) {
                Text("MIXER", color = TextPrimary)
            }
            TextButton(onClick = { viewModel.setOverlayState(OverlayState.BROWSER) }) {
                Text("BROWSER", color = TextPrimary)
            }
        }

        // Layer 2: Top Transport Bar (Statically anchored)
        TransportBar(
            isPlaying = isPlaying,
            isRecording = false,
            bpm = bpm,
            timeSignature = "4/4",
            position = "011:03:00",
            onPlayPauseClick = { viewModel.togglePlayback() },
            onRecordClick = { /* record logic */ },
            onStopClick = { viewModel.stopPlayback() },
            modifier = Modifier
                .align(Alignment.TopCenter)
                .zIndex(20f)
        )

        // Layer 3: Z-Axis Overlays (Slide up from bottom)
        AnimatedVisibility(
            visible = overlayState == OverlayState.PIANO_ROLL,
            enter = slideInVertically(initialOffsetY = { it }, animationSpec = tween(250)),
            exit = slideOutVertically(targetOffsetY = { it }, animationSpec = tween(250)),
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .fillMaxWidth()
                .fillMaxHeight(0.85f)
                .zIndex(10f)
        ) {
            Box(modifier = Modifier.fillMaxSize()) {
                PianoRollView(
                    onNotePressed = { freq -> viewModel.setFrequency(freq) },
                    onNoteReleased = { viewModel.setFrequency(0f) },
                    modifier = Modifier.fillMaxSize()
                )
                // Close button
                IconButton(
                    onClick = { viewModel.setOverlayState(OverlayState.NONE) },
                    modifier = Modifier.align(Alignment.TopEnd).padding(8.dp)
                ) {
                    Icon(imageVector = Icons.Default.Close, contentDescription = "Close Piano Roll", tint = TextPrimary)
                }
            }
        }

        AnimatedVisibility(
            visible = overlayState == OverlayState.BROWSER,
            enter = slideInVertically(initialOffsetY = { it }, animationSpec = tween(250)),
            exit = slideOutVertically(targetOffsetY = { it }, animationSpec = tween(250)),
            modifier = Modifier
                .align(Alignment.BottomStart)
                .fillMaxHeight()
                .width(280.dp)
                .padding(top = 56.dp)
                .zIndex(10f)
        ) {
            Box(modifier = Modifier.fillMaxSize()) {
                BrowserPanel(modifier = Modifier.fillMaxSize())
                IconButton(
                    onClick = { viewModel.setOverlayState(OverlayState.NONE) },
                    modifier = Modifier.align(Alignment.TopEnd).padding(8.dp)
                ) {
                    Icon(imageVector = Icons.Default.Close, contentDescription = "Close Browser", tint = TextPrimary)
                }
            }
        }
    }
}
