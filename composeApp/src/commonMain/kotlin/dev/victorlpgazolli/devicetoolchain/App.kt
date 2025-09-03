package dev.victorlpgazolli.devicetoolchain

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.safeContentPadding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import org.jetbrains.compose.resources.painterResource
import org.jetbrains.compose.ui.tooling.preview.Preview

import devicetoolchain.composeapp.generated.resources.Res
import devicetoolchain.composeapp.generated.resources.compose_multiplatform
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.channels.ReceiveChannel
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.SharedFlow
import kotlinx.coroutines.flow.consumeAsFlow
import kotlinx.coroutines.launch
import org.kodein.di.DI
import org.kodein.di.DIAware
import org.kodein.di.bindProvider
import org.kodein.di.bindSingleton
import org.kodein.di.compose.localDI
import org.kodein.di.compose.rememberInstance
import org.kodein.di.compose.withDI
import org.kodein.di.instance
import kotlin.coroutines.suspendCoroutine
import kotlin.random.Random
import kotlin.sequences.forEach

interface CommandListener {
    suspend fun send(command: Command)
    suspend fun answer(command: Command)
    @Composable
    fun collectRequestsAsState(): State<Command?>
    @Composable
    fun collectResponseAsState(): State<Command?>
}
internal class CommandListenerImpl: CommandListener {
    private val requestChannel = Channel<Command>()
    private val responseChannel = Channel<Command>()

    override suspend fun send(command: Command) {
        requestChannel.send(command)
    }

    override suspend fun answer(command: Command) {
        responseChannel.send(command)
    }

    @Composable
    override fun collectRequestsAsState() =
        requestChannel.consumeAsFlow().collectAsState(null)

    @Composable
    override fun collectResponseAsState() =
        responseChannel.consumeAsFlow().collectAsState(null)

}

val kodein = DI {
    bindSingleton <Greeting> { Greeting() }
    bindSingleton <CommandListener> { CommandListenerImpl() }
}
enum class DevicePlatform {
    ANDROID, IOS
}
interface Device {
    val name: String
    val platform: DevicePlatform
}
interface DeviceManager {
    val di : DIAware
    fun getAvailableDevicesNames(): List<Device>
}

sealed class Command {
    data object ListDevices: Command()
}


@Composable
@Preview
fun App() = withDI(kodein) {
    val commandListener by rememberInstance<CommandListener>()
    val responses by commandListener.collectResponseAsState()

    LaunchedEffect(responses) {
        println("Response: $responses")
    }
    LaunchedEffect(Unit) {
        commandListener.send(Command.ListDevices)
    }

    MaterialTheme {
        var showContent by remember { mutableStateOf(false) }
        Column(
            modifier = Modifier
                .background(MaterialTheme.colorScheme.primaryContainer)
                .safeContentPadding()
                .fillMaxSize(),
            horizontalAlignment = Alignment.CenterHorizontally,
        ) {
            Button(onClick = { showContent = !showContent }) {
                Text("Click me!")
            }
            AnimatedVisibility(showContent) {
                val greeting by localDI().instance<Greeting>()
                Column(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalAlignment = Alignment.CenterHorizontally,
                ) {
                    Image(painterResource(Res.drawable.compose_multiplatform), null)
                    Text("Compose: ${greeting.greet()}")
                }
            }
        }
    }
}