package dev.victorlpgazolli.devicetoolchain

import androidx.compose.ui.window.application
import androidx.compose.ui.window.Window
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.background
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.unit.dp
import androidx.compose.foundation.gestures.detectDragGestures
import androidx.compose.material3.Surface
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.ui.awt.ComposePanel
import androidx.compose.ui.awt.ComposeWindow
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.platform.LocalWindowInfo
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.launch
import org.kodein.di.DIAware
import org.kodein.di.compose.localDI
import org.kodein.di.compose.rememberInstance
import org.kodein.di.compose.withDI
import org.kodein.di.instance
import java.awt.Point
import java.awt.SystemColor.window
import java.awt.Window
import java.io.BufferedReader
import java.io.InputStreamReader
import java.lang.System.setProperty
import java.util.Properties
import javax.swing.JPanel
import kotlin.apply
import kotlin.math.roundToInt

fun waitForExitCode(
    command: String,
): Int {
    val process = ProcessBuilder()
        .command("bash", "-c", command)
        .start()

    val exitCode = process.waitFor()
    return exitCode
}


fun runShellCommand(command: String): String {
    val process = ProcessBuilder()
        .command("bash", "-c", command) // usa bash para interpretar o comando
        .redirectErrorStream(true)      // combina stdout e stderr
        .start()

    val output = StringBuilder()
    BufferedReader(InputStreamReader(process.inputStream)).useLines { lines ->
        lines.forEach { output.appendLine(it) }
    }

    process.waitFor() // espera o comando terminar
    return output.toString()
}
fun main() = application(exitProcessOnExit = true) {
    Window(
        onCloseRequest = ::exitApplication,
        title = "DeviceToolchain",
        resizable = true,
    ) {
        withDI(kodein) {
            val listener by rememberInstance<CommandListener>()
            val requests by listener.collectRequestsAsState()

            LaunchedEffect(requests) {
                println("Request: $requests")
                when (val requests = requests) {
                    is Command.ListDevices -> {
                        val hasIOSCLI = waitForExitCode("ios --version") == 0
                        println("hasIOSCLI: $hasIOSCLI")
                        listener.answer(requests)
                    }
                    else -> {}
                }
            }

            LaunchedEffect(window) {
                when (System.getProperty("os.name")) {
                    "Mac OS X" -> {
                        window.rootPane?.apply {
                            putClientProperty("apple.awt.fullWindowContent", true)
                            putClientProperty("apple.awt.transparentTitleBar", true)
                            putClientProperty("apple.awt.windowTitleVisible", false)
                        }
                    }

                    else -> {
                    }
                }

            }

            Surface(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(top = 30.dp),
            ) {
                Column(Modifier.fillMaxSize()) {
                    App()
                }
            }
        }
    }
}