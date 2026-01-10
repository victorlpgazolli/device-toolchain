package dev.victorlpgazolli.devicetoolchain.data.source.remote

import dev.victorlpgazolli.devicetoolchain.data.model.Device
import dev.victorlpgazolli.devicetoolchain.data.model.Platform
import dev.victorlpgazolli.devicetoolchain.data.source.DeviceDataSource

class DevicesRemoteDataSource: DeviceDataSource {
    override suspend fun getDevices(): List<Device> {
        return getPlatformDevices()
    }

    override suspend fun getAvailablePlatforms(): List<Platform> =
        getSupportedPlatform()
}

expect fun getPlatformDevices(): List<Device>

expect fun getSupportedPlatform(): List<Platform>