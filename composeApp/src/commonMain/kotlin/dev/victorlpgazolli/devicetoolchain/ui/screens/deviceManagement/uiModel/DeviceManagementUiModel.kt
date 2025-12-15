package dev.victorlpgazolli.devicetoolchain.ui.screens.deviceManagement.uiModel

import dev.victorlpgazolli.devicetoolchain.data.model.Device
import dev.victorlpgazolli.devicetoolchain.data.source.DeviceDataSource
import dev.victorlpgazolli.devicetoolchain.ui.UiModel
import kotlinx.coroutines.launch

public sealed class DeviceManagementUiAction {
    data object Refresh: DeviceManagementUiAction()
    data class ChangeTab(val tab: DeviceDetailTab): DeviceManagementUiAction()
    data class SelectDevice(val device: Device): DeviceManagementUiAction()

    data object UnselectDevice: DeviceManagementUiAction()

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
            is DeviceManagementUiAction.SelectDevice -> selectDevice(action.device)
            is DeviceManagementUiAction.UnselectDevice -> unselectDevice()
            is DeviceManagementUiAction.ChangeView -> changeView(action.view)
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
    fun changeTab(tab: DeviceDetailTab) = updateState { state ->
        state.copy(
            selectedTab = tab
        )
    }
    fun changeView(view: ViewType) = updateState { state ->
        state.copy(
            currentView = view
        )
    }
    fun selectDevice(device: Device) = updateState { state ->
        state.copy(
            selectedDeviceId = device.id,
        )
    }
    fun unselectDevice() = updateState { state ->
        state.copy(
            selectedDeviceId = null
        )
    }
}