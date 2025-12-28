package dev.victorlpgazolli.devicetoolchain.data.model

import kotlinx.serialization.Serializable
import kotlin.jvm.JvmInline


@JvmInline
@Serializable
value class DeviceId(val value: String)

data class Device(
    val id: DeviceId,
    val name: String,
    val model: String,
    val brand: String,
    val manufacturer: String,
    val osVersion: String,
    val platform: Platform,
    val status: DeviceStatus,
    val lastSeen: String,
    val serialNumber: String,
    val batteryLevel: Int? = null,
    val storage: StorageInfo? = null,
    val network: NetworkInfo? = null
)