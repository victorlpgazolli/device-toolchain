//package dev.victorlpgazolli.devicetoolchain.ui.screens.deviceManagement.execution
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
//import androidx.compose.runtime.Composable
//import androidx.compose.runtime.getValue
//import androidx.compose.ui.Alignment
//import androidx.compose.ui.Modifier
//import org.jetbrains.compose.ui.tooling.preview.Preview
//import org.kodein.di.compose.rememberInstance
//
//
//@Composable
//@Preview
//fun DeviceExecution() {
//    val uiModel by rememberInstance<DeviceExecutionUiModel>()
//    val state by uiModel.collectAsState()
//
//    Column(
//        modifier = Modifier
//            .background(MaterialTheme.colorScheme.primaryContainer)
//            .safeContentPadding()
//            .fillMaxSize(),
//        horizontalAlignment = Alignment.CenterHorizontally,
//    ) {
//        TextField(
//            value = state.executionDescription.orEmpty(),
//            onValueChange = {
//                uiModel.handleAction(DeviceExecutionUiAction.UpdateExecutionDescription(it))
//            },
//            modifier = Modifier.fillMaxWidth(0.8f),
//        )
//        Button(
//            onClick = {
//                uiModel.handleAction(DeviceExecutionUiAction.SaveDevice)
//            }
//        ) {
//            Text("Cadastrar execução de dispositivo",)
//        }
//        AnimatedVisibility(visible = state.executionDescriptionSet.isNotEmpty()) {
//            Column {
//                state.executionDescriptionSet.forEach {
//                    Button(
//                        onClick = {
//                            println("Clicou no ${it}")
//                        }
//                    ) {
//
//                        Text(it)
//                    }
//                }
//            }
//        }
//    }
//}