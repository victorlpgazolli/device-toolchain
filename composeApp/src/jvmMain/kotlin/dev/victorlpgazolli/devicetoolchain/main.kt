package dev.victorlpgazolli.devicetoolchain

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Surface
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Window
import androidx.compose.ui.window.application
import java.io.BufferedReader
import java.io.InputStreamReader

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

    val entrypoint = Entrypoint()

    Window(
        onCloseRequest = ::exitApplication,
        title = "DeviceToolchain",
        resizable = true,
    ) {
//            val listener by rememberInstance<CommandListener>()
//            val requests by listener.collectRequestsAsState()
//
//            LaunchedEffect(requests) {
//                println("Request: $requests")
//                when (val requests = requests) {
//                    is Command.ListDevices -> {
//                        val hasIOSCLI = waitForExitCode("ios --version") == 0
//                        println("hasIOSCLI: $hasIOSCLI")
//                        listener.answer(requests)
//                    }
//                    else -> {}
//                }
//            }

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
                    entrypoint.Content()
                }
            }
    }
}