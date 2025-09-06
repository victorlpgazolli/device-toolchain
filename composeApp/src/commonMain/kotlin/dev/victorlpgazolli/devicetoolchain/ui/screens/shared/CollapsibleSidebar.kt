package dev.victorlpgazolli.devicetoolchain.ui.screens.shared

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Divider
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import dev.victorlpgazolli.devicetoolchain.ui.screens.deviceManagement.uiModel.ViewType

@Composable
fun CollapsibleSidebar(
    currentView: ViewType,
    onViewChange: (ViewType) -> Unit,
    isCollapsed: Boolean,
    onClose: () -> Unit
) {

    Card(
        modifier = Modifier
            .fillMaxHeight()
            .width(if (isCollapsed) 80.dp else 300.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
    ) {
        Column(modifier = Modifier.fillMaxSize()) {
            // Header
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                if (!isCollapsed) {
                    Column {
                        Text(
                            "Device Manager",
                            style = MaterialTheme.typography.titleLarge,
                            fontWeight = FontWeight.Bold
                        )
                        Text(
                            "Manage your connected devices",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }
                IconButton(onClick = {
                    onClose()
                }) {
//                    Icon(
//                        if (isCollapsed) Icons.Filled.Menu else Icons.Filled.Close,
//                        contentDescription = if (isCollapsed) "Expand" else "Collapse"
//                    )
                    Text(if (isCollapsed) "Expand" else "Collapse")
                }
            }

            Divider()

            // Navigation
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Button(
                    onClick = { onViewChange(ViewType.DEVICES) },
                    modifier = Modifier.fillMaxWidth(),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = if (currentView == ViewType.DEVICES)
                            MaterialTheme.colorScheme.primaryContainer
                        else Color.Transparent
                    )
                ) {
//                    Icon(Icons.Filled.PhoneAndroid, contentDescription = null)
                    Text("Icon PhoneAndroid")
                    if (!isCollapsed) {
                        Spacer(modifier = Modifier.width(8.dp))
                        Text("Devices")
                    }
                }

                Button(
                    onClick = { onViewChange(ViewType.SETTINGS) },
                    modifier = Modifier.fillMaxWidth(),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = if (currentView == ViewType.SETTINGS)
                            MaterialTheme.colorScheme.primaryContainer
                        else Color.Transparent
                    )
                ) {
//                    Icon(Icons.Filled.Settings, contentDescription = null)
                    if (!isCollapsed) {
                        Spacer(modifier = Modifier.width(8.dp))
                        Text("Settings")
                    }
                }
            }

            if (!isCollapsed) {
                Divider()
                Text(
                    "Device Toolchain v1.0",
                    modifier = Modifier.padding(16.dp),
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }
    }
}
