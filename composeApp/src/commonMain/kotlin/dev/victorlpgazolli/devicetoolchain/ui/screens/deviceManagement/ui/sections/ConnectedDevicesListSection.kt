package dev.victorlpgazolli.devicetoolchain.ui.screens.deviceManagement.ui.sections

import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import dev.victorlpgazolli.devicetoolchain.navigation.DeviceManagementRoutes
import dev.victorlpgazolli.devicetoolchain.navigation.LocalNavigator
import dev.victorlpgazolli.devicetoolchain.ui.screens.Screen
import dev.victorlpgazolli.devicetoolchain.ui.screens.deviceManagement.ui.components.DeviceTable
import dev.victorlpgazolli.devicetoolchain.ui.screens.deviceManagement.uiModel.DeviceManagementUiModel
import org.kodein.di.compose.rememberInstance

data object ConnectedDevicesListSection: Screen() {
    override val name = DeviceManagementRoutes.ConnectedDevicesListSection

    @Composable
    override fun Content() {
        val uiModel by rememberInstance<DeviceManagementUiModel>()
        val uiState by uiModel.collectAsState()

        val navigator = LocalNavigator.current

        DeviceTable(
            devices = uiState.devices,
            onDeviceSelected = { device ->
                navigator?.replace(
                    DeviceManagementRoutes.DeviceInfoSection(deviceId = device.id)
                )
            }
        )

    }
}