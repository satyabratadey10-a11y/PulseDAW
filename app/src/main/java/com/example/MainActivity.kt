package com.example

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.ui.components.*
import com.example.ui.theme.MyApplicationTheme
import com.example.ui.theme.*

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MyApplicationTheme {
                Scaffold(
                    modifier = Modifier.fillMaxSize(),
                    containerColor = BackgroundDeep
                ) { innerPadding ->
                    DawMainDashboard(modifier = Modifier.padding(innerPadding))
                }
            }
        }
    }
}

@Composable
fun DawMainDashboard(modifier: Modifier = Modifier) {
    var isPlaying by remember { mutableStateOf(false) }
    var isRecording by remember { mutableStateOf(false) }
    var cutoffValue by remember { mutableStateOf(0.5f) }
    var resonanceValue by remember { mutableStateOf(0.2f) }
    var masterVolume by remember { mutableStateOf(0.8f) }

    Column(modifier = modifier.fillMaxSize()) {
        TransportBar(
            isPlaying = isPlaying,
            isRecording = isRecording,
            bpm = 125,
            timeSignature = "4/4",
            position = "011:03:00",
            onPlayPauseClick = { isPlaying = !isPlaying },
            onRecordClick = { isRecording = !isRecording },
            onStopClick = { isPlaying = false; isRecording = false }
        )
        
        Spacer(modifier = Modifier.height(16.dp))
        
        Row(
            modifier = Modifier.weight(1f).padding(horizontal = 16.dp),
            horizontalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            // Analog Synth Module (Deliverable 8 demo wrapper)
            Column(
                modifier = Modifier
                    .weight(1f)
                    .fillMaxHeight()
                    .background(SurfacePrimary)
                    .padding(16.dp)
            ) {
                Text("ANALOG SYNTH", style = Typography.labelLarge, color = AccentOrange)
                Spacer(modifier = Modifier.height(24.dp))
                Row(horizontalArrangement = Arrangement.spacedBy(24.dp)) {
                    Knob(
                        label = "CUTOFF",
                        value = cutoffValue,
                        onValueChange = { cutoffValue = it },
                        formatValue = { "${(it * 20000).toInt()} Hz" }
                    )
                    Knob(
                        label = "RES",
                        value = resonanceValue,
                        onValueChange = { resonanceValue = it },
                        formatValue = { "${(it * 100).toInt()}%" }
                    )
                }
            }
            
            // Master Mixer strip
            Column(
                modifier = Modifier
                    .width(80.dp)
                    .fillMaxHeight()
                    .background(SurfaceElevated)
                    .padding(8.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text("MASTER", style = Typography.labelSmall, color = TextSecondary)
                Spacer(modifier = Modifier.height(16.dp))
                Row(
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    modifier = Modifier.weight(1f)
                ) {
                    Fader(
                        value = masterVolume,
                        label = "VOL",
                        onValueChange = { masterVolume = it },
                        formatValue = { "%.1f".format(it * 12 - 6) + " dB" }
                    )
                    VuMeter(
                        levelLeft = masterVolume * 0.9f,
                        levelRight = masterVolume * 0.85f,
                        isClipping = false,
                        modifier = Modifier.fillMaxHeight().width(12.dp)
                    )
                }
            }
        }
        
        Spacer(modifier = Modifier.height(16.dp))
        
        // Piano Roll / Keyboard entry
        MiniKeyboard(
            onNotePressed = { /* Send MIDI note on */ },
            onNoteReleased = { /* Send MIDI note off */ }
        )
    }
}

