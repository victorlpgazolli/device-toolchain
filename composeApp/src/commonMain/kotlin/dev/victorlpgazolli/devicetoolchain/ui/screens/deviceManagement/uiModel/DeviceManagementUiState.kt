package dev.victorlpgazolli.devicetoolchain.ui.screens.deviceManagement.uiModel

import dev.victorlpgazolli.devicetoolchain.data.model.Device
import dev.victorlpgazolli.devicetoolchain.data.model.DeviceId

data class DeviceManagementUiState(
    val devices: List<Device> = emptyList(),
    val selectedDeviceId: DeviceId? = null,
    val selectedTab: DeviceDetailTab = DeviceDetailTab.DETAILS,
    val currentView: ViewType = ViewType.DEVICES,
    val loading: Boolean = false,
    val isExecutingAction: Boolean = false
)
