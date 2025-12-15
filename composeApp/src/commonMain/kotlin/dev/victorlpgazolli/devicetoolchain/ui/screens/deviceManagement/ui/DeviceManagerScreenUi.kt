package dev.victorlpgazolli.devicetoolchain.ui.screens.deviceManagement.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Divider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import dev.victorlpgazolli.devicetoolchain.ui.screens.deviceManagement.ui.components.DeviceTable
import dev.victorlpgazolli.devicetoolchain.ui.screens.deviceManagement.ui.sections.DeviceDetails
import dev.victorlpgazolli.devicetoolchain.ui.screens.deviceManagement.uiModel.DeviceManagementUiAction
import dev.victorlpgazolli.devicetoolchain.ui.screens.deviceManagement.uiModel.DeviceManagementUiState


@Composable
fun DeviceManagerScreen(
    uiState: DeviceManagementUiState,
    handleAction: (DeviceManagementUiAction) -> Unit
) {
    val selectedDevice = remember(
        uiState.selectedDeviceId,
        uiState.loading,
        uiState.devices
    ) {
        uiState.devices.find { it.id == uiState.selectedDeviceId }
    }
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
                    "Device Management",
                    style = MaterialTheme.typography.headlineMedium,
                    fontWeight = FontWeight.Bold
                )
                Text(
                    "Monitor and manage your connected devices",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
            Button(
                onClick = {
                    handleAction(
                        DeviceManagementUiAction.Refresh
                    )
                },
                enabled = !uiState.loading
            ) {
                if (uiState.loading) {
                    CircularProgressIndicator(
                        modifier = Modifier.width(16.dp).height(16.dp),
                        strokeWidth = 2.dp
                    )
                } else {
//                    Icon(Icons.Filled.Refresh, contentDescription = null)
                    Text("Icon Refresh")
                }
                Spacer(modifier = Modifier.width(8.dp))
                Text("Refresh")
            }
        }

        Divider()

        // Content
        Row(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp),
            horizontalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            // Device Table
            Box(
                modifier = Modifier
                    .weight(if (selectedDevice != null) 1f else 2f)
            ) {
                if (uiState.loading) {
                    Box(
                        modifier = Modifier.fillMaxSize(),
                        contentAlignment = Alignment.Center
                    ) {
                        CircularProgressIndicator()
                    }
                } else {
                    selectedDevice?.let {
                        DeviceDetails(
                            selectedDevice = it,
                            onClose = { handleAction(DeviceManagementUiAction.UnselectDevice) },
                            onTabSelected = { tab -> handleAction(
                                DeviceManagementUiAction.ChangeTab(tab)
                            ) },
                            selectedTab = uiState.selectedTab,
                            onActionExecuted = { action ->
//                            uiState.isExecutingAction = true
//                            CoroutineScope(Dispatchers.Main).launch {
//                                delay(2000) // Simula execução da ação
//                                uiState.isExecutingAction = false
//                            }
                            }
                        )
                    } ?:  DeviceTable(
                            devices = uiState.devices,
                            selectedDevice = selectedDevice,
                            onDeviceSelected = { device ->
                                handleAction(
                                    DeviceManagementUiAction.SelectDevice(device)
                                )
                            }
                        )
                }
            }

            // Device Details

        }
    }
}
