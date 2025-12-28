package dev.victorlpgazolli.devicetoolchain.ui.screens.deviceManagement.ui.components

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CameraAlt
import androidx.compose.material.icons.filled.Clear
import androidx.compose.material.icons.filled.Download
import androidx.compose.material.icons.filled.RestartAlt
import androidx.compose.material.icons.filled.Warning
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import dev.victorlpgazolli.devicetoolchain.data.model.Device
import dev.victorlpgazolli.devicetoolchain.data.model.DeviceAction
import dev.victorlpgazolli.devicetoolchain.data.model.DeviceStatus

@Composable
fun DeviceActionsContent(
    device: Device,
    onActionExecuted: (DeviceAction) -> Unit
) {
    LazyColumn(modifier = Modifier.fillMaxSize()) {
        item {
            Text(
                "Device Actions",
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold
            )
            Text(
                "Perform actions on ${device.model}",
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
            Spacer(modifier = Modifier.height(16.dp))
        }

        item {
            Card(
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant)
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Button(
                        onClick = { onActionExecuted(DeviceAction.SCREENSHOT) },
                        enabled = device.status == DeviceStatus.ONLINE,
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Icon(Icons.Filled.CameraAlt, contentDescription = null)
                        Spacer(modifier = Modifier.width(8.dp))
                        Text("Take Screenshot")
                    }

                    Spacer(modifier = Modifier.height(8.dp))

                    Button(
                        onClick = { onActionExecuted(DeviceAction.REBOOT) },
                        enabled = device.status == DeviceStatus.ONLINE,
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Icon(Icons.Filled.RestartAlt, contentDescription = null)
                        Text("Icon RestartAlt")
                        Spacer(modifier = Modifier.width(8.dp))
                        Text("Reboot Device")
                    }

                    Spacer(modifier = Modifier.height(8.dp))

                    Button(
                        onClick = { onActionExecuted(DeviceAction.INSTALL_APP) },
                        enabled = device.status == DeviceStatus.ONLINE,
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Icon(Icons.Filled.Download, contentDescription = "download icon")
                        Spacer(modifier = Modifier.width(8.dp))
                        Text("Install Application")
                    }

                    Spacer(modifier = Modifier.height(8.dp))

                    Button(
                        onClick = { onActionExecuted(DeviceAction.CLEAR_CACHE) },
                        enabled = device.status == DeviceStatus.ONLINE,
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Icon(Icons.Filled.Clear, contentDescription = "clear cache icon")
                        Spacer(modifier = Modifier.width(8.dp))
                        Text("Clear Cache")
                    }

                    Spacer(modifier = Modifier.height(8.dp))

                    Button(
                        onClick = { onActionExecuted(DeviceAction.FACTORY_RESET) },
                        enabled = device.status == DeviceStatus.ONLINE,
                        colors = ButtonDefaults.buttonColors(
                            containerColor = MaterialTheme.colorScheme.error
                        ),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Icon(Icons.Filled.Warning, contentDescription = null)
                        Spacer(modifier = Modifier.width(8.dp))
                        Text("Factory Reset")
                    }

                    if (device.status != DeviceStatus.ONLINE) {
                        Spacer(modifier = Modifier.height(16.dp))
                        Card(
                            colors = CardDefaults.cardColors(
                                containerColor = Color(0xFFFF9800).copy(alpha = 0.1f)
                            )
                        ) {
                            Text(
                                "Device must be online to perform actions",
                                modifier = Modifier.padding(12.dp),
                                style = MaterialTheme.typography.bodySmall,
                                color = Color(0xFFFF9800)
                            )
                        }
                    }
                }
            }
        }
    }
}
