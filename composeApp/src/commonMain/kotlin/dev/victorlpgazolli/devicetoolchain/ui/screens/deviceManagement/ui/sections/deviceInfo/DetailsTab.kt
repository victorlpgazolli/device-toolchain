package dev.victorlpgazolli.devicetoolchain.ui.screens.deviceManagement.ui.sections.deviceInfo

import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import dev.victorlpgazolli.devicetoolchain.data.model.Device
import dev.victorlpgazolli.devicetoolchain.navigation.DeviceInfoSectionTabs
import dev.victorlpgazolli.devicetoolchain.navigation.LocalParams
import dev.victorlpgazolli.devicetoolchain.navigation.NavigationParams
import dev.victorlpgazolli.devicetoolchain.ui.screens.Screen
import dev.victorlpgazolli.devicetoolchain.ui.screens.deviceManagement.ui.components.DeviceDetailsContent
import dev.victorlpgazolli.devicetoolchain.ui.screens.deviceManagement.uiModel.DeviceManagementUiModel
import org.kodein.di.compose.rememberInstance

data object DetailsTab: Screen() {
    override val name = DeviceInfoSectionTabs.DeviceDetailsTab()

    @Composable
    override fun Content() {
        val uiModel by rememberInstance<DeviceManagementUiModel>()
        val uiState by uiModel.collectAsState()
        val params by lazyOf(LocalParams.current as NavigationParams.DeviceInfoParams)
        val selectDevice = remember(uiState.devices, params.deviceId) {
            uiState.devices.find { it.id == params.deviceId }
        }

        DeviceDetailsContent(
            device = selectDevice as Device
        )
    }
}