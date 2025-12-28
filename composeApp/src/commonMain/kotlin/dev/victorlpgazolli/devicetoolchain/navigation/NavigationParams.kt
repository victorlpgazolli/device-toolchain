package dev.victorlpgazolli.devicetoolchain.navigation

import dev.victorlpgazolli.devicetoolchain.data.model.DeviceId

sealed class NavigationParams {
    data class DeviceInfoParams(val deviceId: DeviceId) : NavigationParams()
}