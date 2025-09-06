package dev.victorlpgazolli.devicetoolchain.ui.screens.settings

import dev.victorlpgazolli.devicetoolchain.di.bindScreen
import dev.victorlpgazolli.devicetoolchain.ui.screens.settings.uiModel.SettingsUiModel
import org.kodein.di.DI
import org.kodein.di.bindSingleton

internal val settingsDiModule = DI.Module("settingsDiModule") {
    bindSingleton <SettingsUiModel> {
        SettingsUiModel()
    }
    bindScreen(SettingsScreen)
}