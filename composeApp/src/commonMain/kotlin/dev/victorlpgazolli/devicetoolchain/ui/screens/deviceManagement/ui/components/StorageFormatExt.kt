package dev.victorlpgazolli.devicetoolchain.ui.screens.deviceManagement.ui.components

import dev.victorlpgazolli.devicetoolchain.data.model.StorageInfo

fun StorageInfo.getUsedStorage(): String {
    return "${formatBytes(used)} / ${formatBytes(total)}"
}

private fun formatBytes(bytes: Long): String {
    return "${(bytes / (1024.0 * 1024.0 * 1024.0))} GB"
}