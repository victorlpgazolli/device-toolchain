package dev.victorlpgazolli.devicetoolchain.data.model.connections

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Android
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import dev.victorlpgazolli.devicetoolchain.data.model.ThirdPartySoftwareConnection

data class AndroidDebugBridgeConnection(
    override val name: String = "Android Debug Bridge (ADB)",
    override val icon: ImageVector = Icons.Filled.Android,
    override val enabled: Lazy<Boolean> = lazy { hasAdbBinary() },
    override val tintWhenEnabled: Color = Color(0xFF3DDC84),
    override val tintWhenDisabled: Color = Color(0xFFFF6F61),
): ThirdPartySoftwareConnection

expect fun hasAdbBinary(): Boolean