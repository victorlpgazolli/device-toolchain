package dev.victorlpgazolli.devicetoolchain.ui.screens.deviceManagement.utils

import androidx.compose.ui.graphics.Color
import dev.victorlpgazolli.devicetoolchain.ui.models.DeviceStatus

object DeviceInfoFormat {
    fun formatBytes(bytes: Long): String {
        return "${(bytes / (1024.0 * 1024.0 * 1024.0))} GB"
    }

    fun getStatusColor(status: DeviceStatus): Color {
        return when (status) {
            DeviceStatus.ONLINE -> Color(0xFF4CAF50) // Verde
            DeviceStatus.OFFLINE -> Color(0xFF9E9E9E) // Cinza
            DeviceStatus.CONNECTING -> Color(0xFFFF9800) // Laranja
        }
    }

//    fun getPlatformIcon(platform: Platform) = when (platform) {
//        Platform.ANDROID -> Text("Icon Android")
//        Platform.IOS -> Text("Icon iOS")
//    }

}