package dev.victorlpgazolli.devicetoolchain.data.model

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector

interface ThirdPartySoftwareConnection {
    val name: String
    val icon: ImageVector
    val tintWhenEnabled: Color
    val tintWhenDisabled: Color
    val enabled: Lazy<Boolean>

}


