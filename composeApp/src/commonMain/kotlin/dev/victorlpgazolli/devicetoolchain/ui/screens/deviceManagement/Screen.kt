package dev.victorlpgazolli.devicetoolchain.ui.screens.deviceManagement

import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import dev.victorlpgazolli.devicetoolchain.navigation.DeviceManagementRoutes
import dev.victorlpgazolli.devicetoolchain.ui.screens.Screen
import dev.victorlpgazolli.devicetoolchain.ui.screens.deviceManagement.ui.DeviceManagerScreen
import dev.victorlpgazolli.devicetoolchain.ui.screens.deviceManagement.uiModel.DeviceManagementUiModel
import org.kodein.di.compose.rememberInstance


data object DeviceManagementScreen: Screen() {
    override val name = DeviceManagementRoutes.DeviceInfoSection()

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