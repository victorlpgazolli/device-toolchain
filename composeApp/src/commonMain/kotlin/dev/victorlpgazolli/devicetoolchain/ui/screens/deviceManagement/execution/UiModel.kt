//package dev.victorlpgazolli.devicetoolchain.ui.screens.deviceManagement.execution
//
//import dev.victorlpgazolli.devicetoolchain.ui.screens.UiModel
//import dev.victorlpgazolli.devicetoolchain.ui.screens.deviceManagement.registration.Device
//import dev.victorlpgazolli.devicetoolchain.ui.screens.deviceManagement.registration.DevicePlatform
//import dev.victorlpgazolli.devicetoolchain.ui.screens.deviceManagement.registration.DevicesUiAction
//import dev.victorlpgazolli.devicetoolchain.ui.screens.deviceManagement.registration.DevicesUiState
//
//internal data class DeviceExecutionState(
//    val executionDescriptionSet: List<String> = emptyList(),
//    val executionDescription: String? = null,
//)
//
//
//internal sealed class  DeviceExecutionUiAction {
//    data class UpdateExecutionDescription(val executionDescription: String): DeviceExecutionUiAction()
//    data object SaveDevice: DeviceExecutionUiAction()
//}
//
//
//internal class DeviceExecutionUiModel(
//
//): UiModel<DeviceExecutionState>(DeviceExecutionState()) {
//
//    fun handleAction(action: DeviceExecutionUiAction) = updateState { current ->
//        when(action) {
//            is DeviceExecutionUiAction.UpdateExecutionDescription -> {
//                current.copy(executionDescription = action.executionDescription)
//            }
//            is DeviceExecutionUiAction.SaveDevice -> {
//                requireNotNull(current.executionDescription)
//                val newList = current.executionDescriptionSet + current.executionDescription
//                current.copy(
//                    executionDescriptionSet = newList,
//                    executionDescription = null
//                )
//            }
//        }
//    }
//}