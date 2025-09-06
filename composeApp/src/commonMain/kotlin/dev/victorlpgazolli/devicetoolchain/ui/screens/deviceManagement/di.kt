package dev.victorlpgazolli.devicetoolchain.ui.screens.deviceManagement

import dev.victorlpgazolli.devicetoolchain.di.bindScreen
import dev.victorlpgazolli.devicetoolchain.ui.screens.deviceManagement.uiModel.DeviceManagementUiModel
import org.kodein.di.DI
import org.kodein.di.bindSingleton
import org.kodein.di.instance

internal val deviceManagementDiModule = DI.Module("deviceManagementDiModule") {
    bindSingleton <DeviceManagementUiModel> {
        DeviceManagementUiModel(
            mockDataProvider = instance()
        )
    }
    bindScreen(DeviceManagementScreen)
}