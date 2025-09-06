package dev.victorlpgazolli.devicetoolchain.ui.models



data class Device(
    val id: String,
    val model: String,
    val osVersion: String,
    val platform: Platform,
    val status: DeviceStatus,
    val lastSeen: String,
    val serialNumber: String,
    val batteryLevel: Int? = null,
    val storage: StorageInfo? = null,
    val network: NetworkInfo? = null
)