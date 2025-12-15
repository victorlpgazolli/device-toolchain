package dev.victorlpgazolli.devicetoolchain.ui.screens.shared

import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import dev.victorlpgazolli.devicetoolchain.data.model.Platform

@Composable
fun PlatformIcon(platform: Platform) {
    Text("Icon ${platform.name}")
//    Icon(
//        imageVector = DeviceUtils.getPlatformIcon(platform),
//        contentDescription = platform.name,
//        tint = MaterialTheme.colorScheme.onSurfaceVariant
//    )
}