package dev.victorlpgazolli.devicetoolchain.ui.screens.deviceManagement.ui.sections

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.unit.dp
import dev.victorlpgazolli.devicetoolchain.data.model.Platform
import dev.victorlpgazolli.devicetoolchain.navigation.DeviceManagementRoutes
import dev.victorlpgazolli.devicetoolchain.ui.screens.Screen
import dev.victorlpgazolli.devicetoolchain.ui.screens.deviceManagement.ui.components.DeviceTable
import dev.victorlpgazolli.devicetoolchain.ui.screens.deviceManagement.uiModel.AddDeviceUiAction
import dev.victorlpgazolli.devicetoolchain.ui.screens.deviceManagement.uiModel.AddDeviceUiModel
import dev.victorlpgazolli.devicetoolchain.ui.screens.deviceManagement.uiModel.DeviceFilters
import org.kodein.di.compose.rememberInstance

data object AddDeviceSection: Screen() {
    override val name = DeviceManagementRoutes.AddDeviceSection

    @Composable
    override fun Content() {
        val addDeviceUiModel by rememberInstance<AddDeviceUiModel>()
        val uiState by addDeviceUiModel.collectAsState()


        Column {
            Row(
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                listOf(
                    Platform.ANDROID,
                    Platform.IOS
                ).map { platform ->
                    Button(
                        onClick = {
                            addDeviceUiModel.handleAction(
                                AddDeviceUiAction.ApplyFilter(
                                    filter = DeviceFilters(platform)
                                )
                            )
                        },
                        enabled = platform in uiState.availablePlatforms,
                    ) {
                        Text(platform.name)
                    }
                }
            }

            DeviceTable(
                title = "Select a device to add",
                devices = uiState.availableDevices,
                onDeviceSelected = { deviceId -> }
            )
        }
    }
}