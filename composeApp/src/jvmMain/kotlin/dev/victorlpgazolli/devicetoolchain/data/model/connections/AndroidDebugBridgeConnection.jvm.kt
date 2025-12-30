package dev.victorlpgazolli.devicetoolchain.data.model.connections

import dev.victorlpgazolli.devicetoolchain.runShellCommand

// check if adb binary is available on the system
actual fun hasAdbBinary(): Boolean {
    val output = runShellCommand("adb version")
    return output.contains("Android Debug Bridge")
}