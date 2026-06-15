package com.example.ui.browser

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Audiotrack
import androidx.compose.material.icons.filled.Folder
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.ui.theme.*

@Composable
fun BrowserPanel(modifier: Modifier = Modifier) {
    Column(
        modifier = modifier
            .fillMaxHeight()
            .width(240.dp)
            .background(SurfacePrimary)
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        Text("BROWSER", style = Typography.labelLarge, color = AccentOrange)
        Spacer(modifier = Modifier.height(16.dp))
        
        BrowserItem(title = "Factory Soundbanks", icon = Icons.Default.Folder)
        BrowserItem(title = "User Projects", icon = Icons.Default.Folder)
        BrowserItem(title = "Drums", icon = Icons.Default.Folder)
        BrowserItem(title = "808_Kick.wav", icon = Icons.Default.Audiotrack, isFile = true)
        BrowserItem(title = "Snare_01.wav", icon = Icons.Default.Audiotrack, isFile = true)
    }
}

@Composable
fun BrowserItem(title: String, icon: androidx.compose.ui.graphics.vector.ImageVector, isFile: Boolean = false) {
    Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.fillMaxWidth().padding(vertical = 4.dp)) {
        Icon(icon, contentDescription = null, tint = if (isFile) AccentCyan else TextSecondary, modifier = Modifier.size(20.dp))
        Spacer(modifier = Modifier.width(8.dp))
        Text(title, style = Typography.bodyMedium, color = if (isFile) TextPrimary else TextSecondary)
    }
}
