package dev.victorlpgazolli.devicetoolchain.ui.screens.deviceManagement.uiModel

import dev.victorlpgazolli.devicetoolchain.data.source.DeviceDataSource
import dev.victorlpgazolli.devicetoolchain.ui.UiModel
import kotlinx.coroutines.launch

public sealed class AddDeviceUiAction {
    data object Refresh: AddDeviceUiAction()
    data class ApplyFilter(
        val filter: DeviceFilters
    ): AddDeviceUiAction()
}

class AddDeviceUiModel(
    private val deviceDataSource: DeviceDataSource
): UiModel<AddDeviceUiState>(AddDeviceUiState()) {
    init {
        handleAction(
            AddDeviceUiAction.Refresh
        )
    }
    fun handleAction(action: AddDeviceUiAction): Unit {
        when(action) {
            is AddDeviceUiAction.Refresh -> refreshDevices()
            is AddDeviceUiAction.ApplyFilter -> applyFilter(action.filter)
        }
    }

    private fun applyFilter(
        newFilter: DeviceFilters
    ) = updateState { state ->
        state.copy(
            filter = state.filter.copy(
                platform = newFilter.platform ?: state.filter.platform,
                searchQuery = newFilter.searchQuery ?: state.filter.searchQuery
            )
        )
    }

    private fun refreshDevices() {
        updateState {
            it.copy(
                loading = true
            )
        }
        coroutineScope.launch {
            updateState {
                it.copy(
                    availablePlatforms = deviceDataSource.getAvailablePlatforms(),
                    loading = false
                )
            }
        }
    }

}