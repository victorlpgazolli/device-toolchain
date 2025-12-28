package dev.victorlpgazolli.devicetoolchain.ui.screens.deviceManagement.uiModel

import dev.victorlpgazolli.devicetoolchain.data.source.DeviceDataSource
import dev.victorlpgazolli.devicetoolchain.ui.UiModel
import kotlinx.coroutines.launch

public sealed class DeviceManagementUiAction {
    data object Refresh: DeviceManagementUiAction()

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
        }
    }

    fun refreshDevices() {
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

}