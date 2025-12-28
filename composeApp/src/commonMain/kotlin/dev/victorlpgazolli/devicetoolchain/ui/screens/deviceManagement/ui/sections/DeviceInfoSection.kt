package dev.victorlpgazolli.devicetoolchain.ui.screens.deviceManagement.ui.sections

import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import dev.victorlpgazolli.devicetoolchain.navigation.DeviceManagementRoutes
import dev.victorlpgazolli.devicetoolchain.navigation.LocalNavigator
import dev.victorlpgazolli.devicetoolchain.navigation.LocalParams
import dev.victorlpgazolli.devicetoolchain.navigation.NavigationParams
import dev.victorlpgazolli.devicetoolchain.ui.screens.Screen
import dev.victorlpgazolli.devicetoolchain.ui.screens.deviceManagement.ui.components.DeviceDetails
import dev.victorlpgazolli.devicetoolchain.ui.screens.deviceManagement.uiModel.DeviceManagementUiAction
import dev.victorlpgazolli.devicetoolchain.ui.screens.deviceManagement.uiModel.DeviceManagementUiModel
import org.kodein.di.compose.rememberInstance

data object DeviceInfoSection: Screen() {
    override val name = DeviceManagementRoutes.DeviceInfoSection()

    @Composable
    override fun Content() {
        val uiModel by rememberInstance<DeviceManagementUiModel>()
        val uiState by uiModel.collectAsState()
        val params by lazyOf(LocalParams.current as NavigationParams.DeviceInfoParams)
        val selectDevice = remember(uiState.devices, params.deviceId) {
            uiState.devices.find { it.id == params.deviceId }
        }
        val navigator = LocalNavigator.current

        selectDevice?.let {
            DeviceDetails(
                selectedDevice = selectDevice,
                onClose = {
                    navigator?.replace(
                        DeviceManagementRoutes.ConnectedDevicesListSection
                    )
                },
                onTabSelected = { tab ->
                    uiModel.handleAction(
                        DeviceManagementUiAction.ChangeTab(tab)
                    )
                },
                selectedTab = uiState.selectedTab,
                onActionExecuted = { action ->
//                            uiState.isExecutingAction = true
//                            CoroutineScope(Dispatchers.Main).launch {
//                                delay(2000) // Simula execução da ação
//                                uiState.isExecutingAction = false
//                            }
                }
            )
        }
    }
}