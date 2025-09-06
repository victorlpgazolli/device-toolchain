package dev.victorlpgazolli.devicetoolchain.ui.screens.deviceManagement.uiModel

import dev.victorlpgazolli.devicetoolchain.ui.MockDataProvider
import dev.victorlpgazolli.devicetoolchain.ui.UiModel
import dev.victorlpgazolli.devicetoolchain.ui.models.Device
import kotlinx.coroutines.delay

public sealed class DeviceManagementUiAction {
    data object Refresh: DeviceManagementUiAction()
    data class ChangeTab(val tab: DeviceDetailTab): DeviceManagementUiAction()
    data class SelectDevice(val device: Device): DeviceManagementUiAction()

    data class ChangeView(val view: ViewType): DeviceManagementUiAction()
}

class DeviceManagementUiModel(
    private val mockDataProvider: MockDataProvider
): UiModel<DeviceManagementUiState>(DeviceManagementUiState()) {
    init {
        updateState { state ->
            state.copy(
                devices = mockDataProvider.getMockDevices()
            )
        }

    }

    fun handleAction(action: DeviceManagementUiAction): Unit {
        when(action) {
            is DeviceManagementUiAction.Refresh -> refreshDevices()
            is DeviceManagementUiAction.ChangeTab -> changeTab(action.tab)
            is DeviceManagementUiAction.SelectDevice -> selectDevice(action.device)
            is DeviceManagementUiAction.ChangeView -> changeView(action.view)
        }
    }

    fun refreshDevices() = updateState { state ->
        state.copy(
            loading = true
        )
    }.also {
        updateState { state ->
            delay(3000)
            state.copy(
                loading = false
            )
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
            selectedDevice = device
        )
    }
}