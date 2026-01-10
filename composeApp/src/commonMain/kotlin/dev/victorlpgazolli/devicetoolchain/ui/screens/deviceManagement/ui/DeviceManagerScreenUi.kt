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
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Divider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.navigation3.runtime.entryProvider
import androidx.navigation3.ui.NavDisplay
import dev.victorlpgazolli.devicetoolchain.navigation.DeviceManagementRoutes
import dev.victorlpgazolli.devicetoolchain.navigation.LocalNavigator
import dev.victorlpgazolli.devicetoolchain.navigation.fallbackRouteEntry
import dev.victorlpgazolli.devicetoolchain.navigation.featureDeviceManagement
import dev.victorlpgazolli.devicetoolchain.navigation.rememberDecorators
import dev.victorlpgazolli.devicetoolchain.navigation.rememberNavStack
import dev.victorlpgazolli.devicetoolchain.navigation.rememberNavigator
import dev.victorlpgazolli.devicetoolchain.ui.screens.deviceManagement.uiModel.DeviceManagementUiAction
import dev.victorlpgazolli.devicetoolchain.ui.screens.deviceManagement.uiModel.DeviceManagementUiState


@Composable
fun DeviceManagerScreen(
    uiState: DeviceManagementUiState,
    handleAction: (DeviceManagementUiAction) -> Unit
) {
    val entryProvider = entryProvider(
        fallback = {
            return@entryProvider DeviceManagementRoutes.fallbackRouteEntry()
        }
    ) {
        featureDeviceManagement()
    }
    val stack = rememberNavStack(
        configuration = DeviceManagementRoutes.configuration,
        initialStack = DeviceManagementRoutes.initialStack
    )
    val navigator = rememberNavigator(stack)

    Column(modifier = Modifier.fillMaxSize()) {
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
            Row (
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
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
                        Icon(Icons.Filled.Refresh, contentDescription = "refresh devices icon")
                    }
                    Spacer(modifier = Modifier.width(8.dp))
                    Text("Refresh")
                }
                Button(
                    onClick = {
                        navigator.navigate(
                            DeviceManagementRoutes.AddDeviceSection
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
                        Icon(Icons.Filled.Add, contentDescription = "add more devices icon")
                    }
                    Spacer(modifier = Modifier.width(8.dp))
                    Text("Add device")
                }
            }
        }

        Divider()

        Row(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp),
            horizontalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Box(
                modifier = Modifier
            ) {
                if (uiState.loading) {
                    Box(
                        modifier = Modifier.fillMaxSize(),
                        contentAlignment = Alignment.Center
                    ) {
                        CircularProgressIndicator()
                    }
                } else {
                    CompositionLocalProvider(LocalNavigator provides navigator) {
                        NavDisplay(
                            entryProvider = entryProvider,
                            backStack = stack.backStack,
                            entryDecorators = rememberDecorators(stack)
                        )
                    }
                }
            }
        }
    }
}
