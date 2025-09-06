package dev.victorlpgazolli.devicetoolchain.ui.models


data class NetworkInfo(
    val type: NetworkType,
    val signalStrength: Int? = null
)