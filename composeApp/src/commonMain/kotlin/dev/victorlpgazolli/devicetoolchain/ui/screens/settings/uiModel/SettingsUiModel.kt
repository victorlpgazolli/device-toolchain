package dev.victorlpgazolli.devicetoolchain.ui.screens.settings.uiModel

import dev.victorlpgazolli.devicetoolchain.data.model.connections.AndroidDebugBridgeConnection
import dev.victorlpgazolli.devicetoolchain.ui.UiModel
import kotlinx.coroutines.launch

public sealed class SettingsUiAction {
    data object RefetchConnections : SettingsUiAction()
}

class SettingsUiModel: UiModel<SettingsUiState>(SettingsUiState()) {

    fun handleAction(action: SettingsUiAction): Unit {
        when (action) {
            SettingsUiAction.RefetchConnections -> {
                fetchConfigurations()
            }
        }
    }

    fun fetchConfigurations(): Unit {
        coroutineScope.launch {
            updateState {
                it.copy(
                    connections = listOf(
                        AndroidDebugBridgeConnection(),
                    )
                )
            }
        }
    }
}
