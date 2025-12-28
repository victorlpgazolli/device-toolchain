package dev.victorlpgazolli.devicetoolchain.navigation

import androidx.compose.runtime.CompositionLocalProvider
import androidx.navigation3.runtime.EntryProviderScope
import androidx.navigation3.runtime.NavEntry
import androidx.navigation3.runtime.NavKey
import dev.victorlpgazolli.devicetoolchain.ui.screens.deviceManagement.DeviceManagementScreen
import dev.victorlpgazolli.devicetoolchain.ui.screens.deviceManagement.ui.sections.ConnectedDevicesListSection
import dev.victorlpgazolli.devicetoolchain.ui.screens.deviceManagement.ui.sections.DeviceInfoSection
import dev.victorlpgazolli.devicetoolchain.ui.screens.settings.SettingsScreen

fun DeviceManagementRoutes.Companion.fallbackRouteEntry(): NavEntry<NavKey> = NavEntry(
    key = DeviceManagementRoutes.ConnectedDevicesListSection,
) {
    ConnectedDevicesListSection.Content()
}


fun EntryProviderScope<NavKey>.featureDeviceManagement() {
    DeviceManagementRoutes.fallbackRouteEntry()

    entry<DeviceManagementRoutes.DeviceInfoSection> { params ->
        requireNotNull(params.deviceId)
        val params = NavigationParams.DeviceInfoParams(params.deviceId)
        CompositionLocalProvider(LocalParams provides params) {
            DeviceInfoSection.Content()
        }
    }
}

fun EntryProviderScope<NavKey>.appFeatures() {
    entry<RootRoutesStructure.DeviceManagementPage> {
        DeviceManagementScreen.Content()
    }
    entry<RootRoutesStructure.SettingsPage> {
        SettingsScreen.Content()
    }
}