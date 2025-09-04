//package dev.victorlpgazolli.devicetoolchain.ui.screens.deviceManagement.registration
//
//import androidx.compose.animation.AnimatedVisibility
//import androidx.compose.foundation.background
//import androidx.compose.foundation.layout.Column
//import androidx.compose.foundation.layout.fillMaxSize
//import androidx.compose.foundation.layout.fillMaxWidth
//import androidx.compose.foundation.layout.safeContentPadding
//import androidx.compose.material3.Button
//import androidx.compose.material3.MaterialTheme
//import androidx.compose.material3.Text
//import androidx.compose.material3.TextField
//import androidx.compose.runtime.*
//import androidx.compose.ui.Alignment
//import androidx.compose.ui.Modifier
//import org.jetbrains.compose.ui.tooling.preview.Preview
//
//import org.kodein.di.compose.rememberInstance
//
////interface CommandListener {
////    suspend fun send(command: Command)
////    suspend fun answer(command: Command)
////    @Composable
////    fun collectRequestsAsState(): State<Command?>
////    @Composable
////    fun collectResponseAsState(): State<Command?>
////}
////internal class CommandListenerImpl: CommandListener {
////    private val requestChannel = Channel<Command>()
////    private val responseChannel = Channel<Command>()
////
////    override suspend fun send(command: Command) {
////        requestChannel.send(command)
////    }
////
////    override suspend fun answer(command: Command) {
////        responseChannel.send(command)
////    }
////
////    @Composable
////    override fun collectRequestsAsState() =
////        requestChannel.consumeAsFlow().collectAsState(null)
////
////    @Composable
////    override fun collectResponseAsState() =
////        responseChannel.consumeAsFlow().collectAsState(null)
////
////}
//
//
////enum class DevicePlatform {
////    ANDROID, IOS
////}
////interface Device {
////    val name: String
////    val platform: DevicePlatform
////}
////interface DeviceManager {
////    val di : DIAware
////    fun getAvailableDevicesNames(): List<Device>
////}
////
////sealed class Command {
////    data object ListDevices: Command()
////}
//
//
//@Composable
//@Preview
//fun DeviceRegistration() {
//    val uiModel by rememberInstance<DeviceRegistrationUiModel>()
//    val state by uiModel.collectAsState()
//
//    Column(
//        modifier = Modifier
//            .background(MaterialTheme.colorScheme.primaryContainer)
//            .safeContentPadding()
//            .fillMaxSize(),
//        horizontalAlignment = Alignment.CenterHorizontally,
//    ) {
//        Text("Cadastre dispositivo")
//        TextField(
//            value = state.deviceName.orEmpty(),
//            onValueChange = {
//                uiModel.handleAction(DevicesUiAction.UpdateDeviceName(it))
//            },
//            modifier = Modifier.fillMaxWidth(0.8f),
//        )
//        Button(
//            onClick = {
//                uiModel.handleAction(DevicesUiAction.SaveDevice)
//            }
//        ) {
//            Text("Cadastrar dispositivo",)
//        }
//        AnimatedVisibility(visible = state.devices.isNotEmpty()) {
//            Column {
//                state.devices.forEach {
//                    Button(
//                        onClick = {
//                            println("Clicou no ${it.name}")
//                        }
//                    ) {
//
//                        Text(it.name + " " + it.platform.toString())
//                    }
//                }
//            }
//        }
//    }
//}