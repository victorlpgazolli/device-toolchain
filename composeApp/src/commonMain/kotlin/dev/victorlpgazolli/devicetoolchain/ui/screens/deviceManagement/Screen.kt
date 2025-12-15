package dev.victorlpgazolli.devicetoolchain.ui.screens.deviceManagement

import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import dev.victorlpgazolli.devicetoolchain.ui.screens.Screen
import dev.victorlpgazolli.devicetoolchain.ui.screens.ScreenNameRegistry
import dev.victorlpgazolli.devicetoolchain.ui.screens.deviceManagement.ui.DeviceManagerScreen
import dev.victorlpgazolli.devicetoolchain.ui.screens.deviceManagement.uiModel.DeviceManagementUiModel
import org.kodein.di.compose.rememberInstance


data object DeviceManagement: ScreenNameRegistry

data object DeviceManagementScreen: Screen() {
    override val name = DeviceManagement

    @Composable
    override fun Content() {
        val uiModel by rememberInstance<DeviceManagementUiModel>()
        val uiState by uiModel.collectAsState()

        DeviceManagerScreen(
            uiState = uiState,
            handleAction = uiModel::handleAction
        )
    }
}