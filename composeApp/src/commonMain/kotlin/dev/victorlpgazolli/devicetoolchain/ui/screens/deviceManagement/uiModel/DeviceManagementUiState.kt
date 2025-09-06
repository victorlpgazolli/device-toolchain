package dev.victorlpgazolli.devicetoolchain.ui.screens.deviceManagement.uiModel

import dev.victorlpgazolli.devicetoolchain.ui.models.Device

data class DeviceManagementUiState(
    val devices: List<Device> = emptyList(),
    val selectedDevice: Device? = null,
    val selectedTab: DeviceDetailTab = DeviceDetailTab.DETAILS,
    val currentView: ViewType = ViewType.DEVICES,
    val loading: Boolean = false,
    val isExecutingAction: Boolean = false
)
