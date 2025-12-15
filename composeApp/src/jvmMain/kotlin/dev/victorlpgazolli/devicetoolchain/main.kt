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
import dev.victorlpgazolli.devicetoolchain.data.model.NetworkType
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

fun getProp(deviceId: String, prop: String): String? {
    val result = runShellCommand(
        "adb -s $deviceId shell getprop $prop"
    ).trim()

    return result.ifBlank { null }
}
fun getBatteryLevel(deviceId: String): Int? {
    val output = runShellCommand(
        "adb -s $deviceId shell dumpsys battery"
    )

    val regex = Regex("level:\\s*(\\d+)")
    return regex.find(output)?.groupValues?.get(1)?.toIntOrNull()
}
fun getWifiSignalStrength(deviceId: String): Int? {
    val output = runShellCommand(
        "adb -s $deviceId shell dumpsys wifi"
    )

    val rssiRegex = Regex("RSSI: (-?\\d+)")
    return rssiRegex.find(output)?.groupValues?.get(1)?.toIntOrNull()
}
fun getNetworkTypeFromConnectivity(deviceId: String): NetworkType? {
    val output = runShellCommand(
        "adb -s $deviceId shell dumpsys connectivity"
    )

    val lines = output.lines()

    // 1. Extrai o ID da rede default
    val defaultNetworkId = lines
        .firstOrNull { it.trim().startsWith("Active default network:") }
        ?.substringAfter(":")
        ?.trim()
        ?: return null

    // 2. Encontra o NetworkAgentInfo correspondente
    val agentLine = lines.firstOrNull {
        it.contains("NetworkAgentInfo{network{$defaultNetworkId}")
    } ?: return null

    // 3. Determina o tipo pelo ni{...}
    return when {
        agentLine.contains("WIFI", ignoreCase = true) ->
            NetworkType.WIFI

        agentLine.contains("MOBILE", ignoreCase = true) ->
            NetworkType.CELLULAR

        agentLine.contains("ETHERNET", ignoreCase = true) ->
            NetworkType.ETHERNET

        else -> NetworkType.UNKNOWN
    }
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

    process.waitFor()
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