package dev.victorlpgazolli.devicetoolchain.di

import dev.victorlpgazolli.devicetoolchain.ui.MockDataProvider
import dev.victorlpgazolli.devicetoolchain.ui.screens.deviceManagement.deviceManagementDiModule
import dev.victorlpgazolli.devicetoolchain.ui.screens.settings.settingsDiModule
import org.kodein.di.DI
import org.kodein.di.bindProvider

val appModule = DI {
    import(screensModule)
    bindProvider { MockDataProvider() }
    import(deviceManagementDiModule)
    import(settingsDiModule)
}