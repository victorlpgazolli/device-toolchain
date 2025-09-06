package dev.victorlpgazolli.devicetoolchain.ui.screens.settings.uiModel

import dev.victorlpgazolli.devicetoolchain.ui.UiModel

public sealed class SettingsUiAction {
}

class SettingsUiModel: UiModel<SettingsUiState>(SettingsUiState()) {

    fun handleAction(action: SettingsUiAction): Unit {

    }
}
