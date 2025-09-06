package dev.victorlpgazolli.devicetoolchain.ui.screens.deviceManagement.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.unit.dp
import dev.victorlpgazolli.devicetoolchain.ui.models.DeviceStatus
import dev.victorlpgazolli.devicetoolchain.ui.screens.deviceManagement.utils.DeviceInfoFormat

@Composable
fun DeviceStatusIndicator(status: DeviceStatus) {
    Box(
        modifier = Modifier
            .width(8.dp)
            .height(8.dp)
            .clip(RoundedCornerShape(4.dp))
            .background(DeviceInfoFormat.getStatusColor(status))
    )
}