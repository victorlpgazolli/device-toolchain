//package dev.victorlpgazolli.devicetoolchain.ui.screens.deviceManagement.registration
//
//import dev.victorlpgazolli.devicetoolchain.ui.screens.UiModel
//
//internal sealed class DevicePlatform {
//    object ANDROID: DevicePlatform()
//    object IOS: DevicePlatform()
//
//    override fun toString(): String {
//        return when (this) {
//            is ANDROID -> "Android"
//            is IOS -> "iOS"
//        }
//    }
//}
//
//internal data class Device(
//    val name: String,
//    val platform: DevicePlatform
//)
//
//internal data class DevicesUiState(
//    val devices: List<Device> = emptyList(),
//    val deviceName: String? = null
//)
//
//
//
//internal sealed class DevicesUiAction {
//    data class UpdateDeviceName(val deviceName: String): DevicesUiAction()
//    data object SaveDevice: DevicesUiAction()
//}
//
//internal class DeviceRegistrationUiModel(): UiModel<DevicesUiState>(DevicesUiState()) {
//
//    fun handleAction(action: DevicesUiAction) = updateState { current ->
//        when(action) {
//            is DevicesUiAction.UpdateDeviceName -> {
//                current.copy(deviceName = action.deviceName)
//            }
//            is DevicesUiAction.SaveDevice -> {
//                requireNotNull(current.deviceName)
//                val newList = current.devices + Device(
//                    name = current.deviceName,
//                    platform = DevicePlatform.ANDROID
//                )
//                current.copy(
//                    devices = newList,
//                    deviceName = null
//                )
//            }
//        }
//    }
//}