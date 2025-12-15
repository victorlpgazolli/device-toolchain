package dev.victorlpgazolli.devicetoolchain.data.source

import dev.victorlpgazolli.devicetoolchain.data.model.Device

interface DeviceDataSource {
    suspend fun getDevices(): List<Device>
}