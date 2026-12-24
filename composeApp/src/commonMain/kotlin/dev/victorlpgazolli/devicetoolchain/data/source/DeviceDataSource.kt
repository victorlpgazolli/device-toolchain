package dev.victorlpgazolli.devicetoolchain.data.source

import dev.victorlpgazolli.devicetoolchain.data.model.Device
import dev.victorlpgazolli.devicetoolchain.data.model.Platform

interface DeviceDataSource {
    suspend fun getDevices(): List<Device>
    suspend fun getAvailablePlatforms(): List<Platform>
}