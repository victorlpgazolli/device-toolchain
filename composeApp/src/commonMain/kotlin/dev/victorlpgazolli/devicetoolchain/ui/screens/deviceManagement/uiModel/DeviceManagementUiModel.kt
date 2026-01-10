package dev.victorlpgazolli.devicetoolchain.ui.screens.deviceManagement.uiModel

import dev.victorlpgazolli.devicetoolchain.data.source.DeviceDataSource
import dev.victorlpgazolli.devicetoolchain.ui.UiModel
import kotlinx.coroutines.launch

public sealed class DeviceManagementUiAction {
    data object Refresh: DeviceManagementUiAction()
    data class ChangeTab(val tab: DeviceDetailTab): DeviceManagementUiAction()

    data class ChangeView(val view: ViewType): DeviceManagementUiAction()
}

class DeviceManagementUiModel(
    private val deviceDataSource: DeviceDataSource
): UiModel<DeviceManagementUiState>(DeviceManagementUiState()) {
    init {
        handleAction(
            DeviceManagementUiAction.Refresh
        )
    }
    fun handleAction(action: DeviceManagementUiAction): Unit {
        when(action) {
            is DeviceManagementUiAction.Refresh -> refreshDevices()
            is DeviceManagementUiAction.ChangeTab -> changeTab(action.tab)
            is DeviceManagementUiAction.ChangeView -> changeView(action.view)
        }
    }

    private fun refreshDevices() {
        updateState {
            it.copy(
                loading = true
            )
        }
        coroutineScope.launch {
            val devices = deviceDataSource.getDevices()
            updateState {
                it.copy(
                    devices = devices,
                    loading = false
                )
            }
        }
    }
    private fun changeTab(tab: DeviceDetailTab) = updateState { state ->
        state.copy(
            selectedTab = tab
        )
    }
    private fun changeView(view: ViewType) = updateState { state ->
        state.copy(
            currentView = view
        )
    }

}