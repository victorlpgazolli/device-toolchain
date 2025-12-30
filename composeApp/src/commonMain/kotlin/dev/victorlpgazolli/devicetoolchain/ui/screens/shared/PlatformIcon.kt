package dev.victorlpgazolli.devicetoolchain.ui.screens.shared

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Android
import androidx.compose.material3.Icon
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import dev.victorlpgazolli.devicetoolchain.data.model.Platform

@Composable
fun PlatformIcon(platform: Platform) {
    Icon(
        when(platform) {
            Platform.ANDROID -> Icons.Filled.Android
            Platform.IOS -> Icons.Filled.Android // Replace with iOS icon when available
        },
        contentDescription = platform.name,
        tint = Color(0xFF3DDC84) // todo: change tint based on platform
    )
}