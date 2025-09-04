//package dev.victorlpgazolli.devicetoolchain.ui.screens
//
//import androidx.compose.runtime.Composable
//import androidx.compose.runtime.collectAsState
//import kotlinx.coroutines.CoroutineScope
//import kotlinx.coroutines.Dispatchers
//import kotlinx.coroutines.flow.MutableStateFlow
//import kotlinx.coroutines.launch
//
//abstract class UiModel<S>(initialState: S) {
//    private val stateFlow = MutableStateFlow<S>(initialState)
//
//    private val coroutineScope = CoroutineScope(Dispatchers.Default)
//
//    @Composable
//    fun collectAsState() = stateFlow.collectAsState<S>(coroutineScope.coroutineContext)
//
//    internal fun updateState(block: (S) -> S) = coroutineScope.launch {
//        block(stateFlow.value).let { newState ->
//            stateFlow.emit(newState)
//        }
//    }
//}