package dev.victorlpgazolli.devicetoolchain.data.source.local

import dev.victorlpgazolli.devicetoolchain.data.model.Device
import dev.victorlpgazolli.devicetoolchain.data.model.Platform
import dev.victorlpgazolli.devicetoolchain.data.source.DeviceDataSource

class DevicesLocalDataSource: DeviceDataSource {
    override suspend fun getDevices(): List<Device> {
        return MockDataProvider().getMockDevices()
    }

    override suspend fun getAvailablePlatforms(): List<Platform> =
        listOf(
            Platform.ANDROID,
            Platform.IOS
        )
}