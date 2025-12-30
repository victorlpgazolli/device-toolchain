package dev.victorlpgazolli.devicetoolchain.ui.screens.settings.uiModel

import dev.victorlpgazolli.devicetoolchain.data.model.ThirdPartySoftwareConnection

data class SettingsUiState(
    val loading: Boolean = false,
    val connections: List<ThirdPartySoftwareConnection> = emptyList()
)
