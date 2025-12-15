package dev.victorlpgazolli.devicetoolchain.ui.screens.deviceManagement.ui.components

import androidx.compose.ui.graphics.Color
import dev.victorlpgazolli.devicetoolchain.data.model.DeviceStatus

fun DeviceStatus.getColor(): Color {
    return when (this) {
        DeviceStatus.ONLINE -> Color(0xFF4CAF50)
        DeviceStatus.OFFLINE -> Color(0xFF9E9E9E)
        DeviceStatus.CONNECTING -> Color(0xFFFF9800)
    }
}