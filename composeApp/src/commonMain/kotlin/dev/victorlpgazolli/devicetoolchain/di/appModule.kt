package dev.victorlpgazolli.devicetoolchain.di

import dev.victorlpgazolli.devicetoolchain.data.source.dataSourceModule
import dev.victorlpgazolli.devicetoolchain.ui.screens.deviceManagement.deviceManagementDiModule
import dev.victorlpgazolli.devicetoolchain.ui.screens.settings.settingsDiModule
import org.kodein.di.DI

val appModule = DI {
    import(screensModule)
    import(dataSourceModule)
    import(deviceManagementDiModule)
    import(settingsDiModule)
}