package dev.victorlpgazolli.devicetoolchain.data.source.remote

import dev.victorlpgazolli.devicetoolchain.data.model.Device
import dev.victorlpgazolli.devicetoolchain.data.source.DeviceDataSource

class DevicesRemoteDataSource: DeviceDataSource {
    override suspend fun getDevices(): List<Device> {
        return getPlatformDevices()
    }
}

expect fun getPlatformDevices(): List<Device>