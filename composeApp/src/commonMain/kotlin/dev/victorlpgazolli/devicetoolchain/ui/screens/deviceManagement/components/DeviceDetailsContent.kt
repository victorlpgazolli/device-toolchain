package dev.victorlpgazolli.devicetoolchain.ui.screens.deviceManagement.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import dev.victorlpgazolli.devicetoolchain.ui.models.Device
import dev.victorlpgazolli.devicetoolchain.ui.screens.deviceManagement.utils.DeviceInfoFormat

@Composable
fun DeviceDetailsContent(device: Device) {
    LazyColumn(modifier = Modifier.fillMaxSize()) {
        item {
            Text(
                "Device Information",
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold
            )
            Spacer(modifier = Modifier.height(16.dp))
        }

        item {
            Card(
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant)
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text(
                        "Basic Information",
                        style = MaterialTheme.typography.titleSmall,
                        fontWeight = FontWeight.SemiBold
                    )
                    Spacer(modifier = Modifier.height(8.dp))

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Column(modifier = Modifier.weight(1f)) {
                            Text("Platform", color = MaterialTheme.colorScheme.onSurfaceVariant)
                            Text(device.platform.name, fontWeight = FontWeight.Medium)
                        }
                        Column(modifier = Modifier.weight(1f)) {
                            Text("OS Version", color = MaterialTheme.colorScheme.onSurfaceVariant)
                            Text(device.osVersion, fontWeight = FontWeight.Medium)
                        }
                    }

                    Spacer(modifier = Modifier.height(8.dp))

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Column(modifier = Modifier.weight(1f)) {
                            Text("Last Seen", color = MaterialTheme.colorScheme.onSurfaceVariant)
                            Text("Date", fontWeight = FontWeight.Medium)
                        }
                        Column(modifier = Modifier.weight(1f)) {
                            Text("Serial Number", color = MaterialTheme.colorScheme.onSurfaceVariant)
                            Text(device.serialNumber, fontWeight = FontWeight.Medium)
                        }
                    }
                }
            }
        }

        device.batteryLevel?.let { batteryLevel ->
            item {
                Spacer(modifier = Modifier.height(16.dp))
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant)
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically
                        ) {
//                            Icon(
//                                Icons.Filled.BatteryFull,
//                                contentDescription = "Battery",
//                                tint = MaterialTheme.colorScheme.primary
//                            )
                            Text("Icon BatteryFull")
                            Spacer(modifier = Modifier.width(8.dp))
                            Text(
                                "Battery",
                                style = MaterialTheme.typography.titleSmall,
                                fontWeight = FontWeight.SemiBold
                            )
                        }
                        Spacer(modifier = Modifier.height(8.dp))

                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Text("Level", color = MaterialTheme.colorScheme.onSurfaceVariant)
                            Text("$batteryLevel%", fontWeight = FontWeight.Medium)
                        }
                        Spacer(modifier = Modifier.height(4.dp))
                        LinearProgressIndicator(
                            progress = batteryLevel / 100f,
                            modifier = Modifier.fillMaxWidth()
                        )
                    }
                }
            }
        }

        device.storage?.let { storage ->
            item {
                Spacer(modifier = Modifier.height(16.dp))
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant)
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically
                        ) {
//                            Icon(
//                                Icons.Filled.Storage,
//                                contentDescription = "Storage",
//                                tint = MaterialTheme.colorScheme.primary
//                            )
                            Text("Icon Storage")
                            Spacer(modifier = Modifier.width(8.dp))
                            Text(
                                "Storage",
                                style = MaterialTheme.typography.titleSmall,
                                fontWeight = FontWeight.SemiBold
                            )
                        }
                        Spacer(modifier = Modifier.height(8.dp))

                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Text("Used", color = MaterialTheme.colorScheme.onSurfaceVariant)
                            Text(
                                "${DeviceInfoFormat.formatBytes(storage.used)} / ${DeviceInfoFormat.formatBytes(storage.total)}",
                                fontWeight = FontWeight.Medium
                            )
                        }
                        Spacer(modifier = Modifier.height(4.dp))
                        LinearProgressIndicator(
                            progress = storage.used.toFloat() / storage.total.toFloat(),
                            modifier = Modifier.fillMaxWidth()
                        )
                        Text(
                            "${((storage.used.toFloat() / storage.total.toFloat()) * 100)}% used",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }
            }
        }

        device.network?.let { network ->
            item {
                Spacer(modifier = Modifier.height(16.dp))
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant)
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically
                        ) {
//                            Icon(
//                                Icons.Filled.Wifi,
//                                contentDescription = "Network",
//                                tint = MaterialTheme.colorScheme.primary
//                            )
                            Text("Icon Wifi")
                            Spacer(modifier = Modifier.width(8.dp))
                            Text(
                                "Network",
                                style = MaterialTheme.typography.titleSmall,
                                fontWeight = FontWeight.SemiBold
                            )
                        }
                        Spacer(modifier = Modifier.height(8.dp))

                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Column(modifier = Modifier.weight(1f)) {
                                Text("Type", color = MaterialTheme.colorScheme.onSurfaceVariant)
                                Text(network.type.name, fontWeight = FontWeight.Medium)
                            }
                            network.signalStrength?.let { signal ->
                                Column(modifier = Modifier.weight(1f)) {
                                    Text("Signal Strength", color = MaterialTheme.colorScheme.onSurfaceVariant)
                                    Row(
                                        verticalAlignment = Alignment.CenterVertically
                                    ) {
//                                        Icon(
//                                            Icons.Filled.SignalCellular4Bar,
//                                            contentDescription = "Signal",
//                                            tint = MaterialTheme.colorScheme.primary
//                                        )
                                        Text("Icon SignalCellular4Bar")
                                        Spacer(modifier = Modifier.width(4.dp))
                                        Text("$signal%", fontWeight = FontWeight.Medium)
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}
