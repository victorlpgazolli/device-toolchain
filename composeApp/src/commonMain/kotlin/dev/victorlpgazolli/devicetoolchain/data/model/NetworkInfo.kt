package dev.victorlpgazolli.devicetoolchain.data.model


data class NetworkInfo(
    val type: NetworkType,
    val signalStrength: Int? = null
)