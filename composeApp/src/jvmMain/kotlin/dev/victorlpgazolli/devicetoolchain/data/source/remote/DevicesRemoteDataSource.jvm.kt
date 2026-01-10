package dev.victorlpgazolli.devicetoolchain.data.source.remote

import dev.victorlpgazolli.devicetoolchain.data.model.Device
import dev.victorlpgazolli.devicetoolchain.data.model.DeviceId
import dev.victorlpgazolli.devicetoolchain.data.model.DeviceStatus
import dev.victorlpgazolli.devicetoolchain.data.model.NetworkInfo
import dev.victorlpgazolli.devicetoolchain.data.model.Platform
import dev.victorlpgazolli.devicetoolchain.getBatteryLevel
import dev.victorlpgazolli.devicetoolchain.getNetworkTypeFromConnectivity
import dev.victorlpgazolli.devicetoolchain.getProp
import dev.victorlpgazolli.devicetoolchain.getWifiSignalStrength
import dev.victorlpgazolli.devicetoolchain.runShellCommand

actual fun getPlatformDevices(): List<Device> {
    val output = runShellCommand("adb devices -l")
    val lines = output.lines()
        .drop(1)
        .filter { it.isNotBlank() && it.contains("device") }

    return lines.mapNotNull { line ->
        val parts = line.split(Regex("\\s+"))
        val deviceId = parts.firstOrNull() ?: return@mapNotNull null

        if (!line.contains("device")) return@mapNotNull null

        val model = getProp(deviceId, "ro.product.model")
        val brand = getProp(deviceId, "ro.product.brand")
        val manufacturer = getProp(deviceId, "ro.product.manufacturer")
        val name = getProp(deviceId, "ro.product.marketname")
        val osVersion = getProp(deviceId, "ro.build.version.release")
        val serial = getProp(deviceId, "ro.serialno")
        val battery = getBatteryLevel(deviceId)
        val network = getNetworkTypeFromConnectivity(deviceId)?.let {
            NetworkInfo(
                type = it,
                signalStrength = getWifiSignalStrength(deviceId)
            )
        }

        Device(
            id = DeviceId(deviceId),
            model = model ?: "Unknown",
            brand = brand ?: "Unknown",
            manufacturer = manufacturer ?: "Unknown",
            name = name ?: "Unknown",
            osVersion = osVersion ?: "Unknown",
            platform = Platform.ANDROID,
            status = DeviceStatus.ONLINE,
            lastSeen = System.currentTimeMillis().toString(),
            serialNumber = serial ?: deviceId,
            batteryLevel = battery,
            storage = null,
            network = network
        )
    }
}

actual fun getSupportedPlatform(): List<Platform> {
    TODO("Not yet implemented")
}