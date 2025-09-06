@file:OptIn(ExperimentalMaterial3Api::class)

package dev.victorlpgazolli.devicetoolchain.ui.screens.deviceManagement.sections

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.PrimaryTabRow
import androidx.compose.material3.Tab
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import dev.victorlpgazolli.devicetoolchain.ui.models.Device
import dev.victorlpgazolli.devicetoolchain.ui.models.DeviceAction
import dev.victorlpgazolli.devicetoolchain.ui.models.DeviceStatus
import dev.victorlpgazolli.devicetoolchain.ui.screens.deviceManagement.components.DeviceActionsContent
import dev.victorlpgazolli.devicetoolchain.ui.screens.deviceManagement.components.DeviceDetailsContent
import dev.victorlpgazolli.devicetoolchain.ui.screens.deviceManagement.uiModel.DeviceDetailTab


@Composable
fun DeviceDetails(
    selectedDevice: Device?,
    onTabSelected: (DeviceDetailTab) -> Unit,
    selectedTab: DeviceDetailTab,
    onActionExecuted: (DeviceAction) -> Unit
) {
    if (selectedDevice == null) {
        Box(
            modifier = Modifier.fillMaxSize(),
            contentAlignment = Alignment.Center
        ) {
            Text(
                "No device selected.",
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
    } else {
        Card(
            modifier = Modifier.fillMaxSize(),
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
                    Column {
                        Text(
                            text = selectedDevice.model,
                            style = MaterialTheme.typography.headlineSmall,
                            fontWeight = FontWeight.SemiBold
                        )
                        Text(
                            text = selectedDevice.serialNumber,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                    Card(
                        colors = CardDefaults.cardColors(
                            containerColor = when (selectedDevice.status) {
                                DeviceStatus.ONLINE -> MaterialTheme.colorScheme.primaryContainer
                                DeviceStatus.CONNECTING -> Color(0xFFFF9800)
                                DeviceStatus.OFFLINE -> MaterialTheme.colorScheme.surfaceVariant
                            }
                        )
                    ) {
                        Text(
                            text = selectedDevice.status.name.lowercase().replaceFirstChar { it.uppercase() },
                            modifier = Modifier.padding(horizontal = 12.dp, vertical = 4.dp),
                            style = MaterialTheme.typography.bodySmall
                        )
                    }
                }

                // Tabs
                PrimaryTabRow(selectedTabIndex = selectedTab.ordinal) {
                    DeviceDetailTab.entries.forEach { tab ->
                        Tab(
                            selected = selectedTab == tab,
                            onClick = { onTabSelected(tab) },
                            text = { Text(tab.name) }
                        )
                    }
                }

                // Content
                Box(modifier = Modifier.fillMaxSize().padding(16.dp)) {
                    when (selectedTab) {
                        DeviceDetailTab.DETAILS -> DeviceDetailsContent(selectedDevice)
                        DeviceDetailTab.ACTIONS -> DeviceActionsContent(
                            selectedDevice,
                            onActionExecuted
                        )
                    }
                }
            }
        }
    }
}