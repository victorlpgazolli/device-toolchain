package dev.victorlpgazolli.devicetoolchain.ui.screens.deviceManagement.uiModel

import dev.victorlpgazolli.devicetoolchain.data.model.Device
import dev.victorlpgazolli.devicetoolchain.data.model.Platform

data class DeviceFilters(
    val platform: Platform? = null,
    val searchQuery: String? = "",
)

data class AddDeviceUiState(
    val availablePlatforms: List<Platform> = emptyList(),
    val availableDevices: List<Device> = emptyList(),
    val filter: DeviceFilters = DeviceFilters(),
    val loading: Boolean = false,
)
