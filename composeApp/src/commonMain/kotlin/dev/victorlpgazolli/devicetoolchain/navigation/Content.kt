package dev.victorlpgazolli.devicetoolchain.navigation

import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.remember
import androidx.navigation3.runtime.EntryProviderScope
import androidx.navigation3.runtime.NavBackStack
import androidx.navigation3.runtime.NavEntry
import androidx.navigation3.runtime.NavEntryDecorator
import androidx.navigation3.runtime.NavKey
import dev.victorlpgazolli.devicetoolchain.ui.screens.deviceManagement.DeviceManagementScreen
import dev.victorlpgazolli.devicetoolchain.ui.screens.deviceManagement.ui.sections.AddDeviceSection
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

    entry<DeviceManagementRoutes.AddDeviceSection> {
        AddDeviceSection.Content()
    }
}


@Composable
fun rememberDecoratorsInternal(
    stack: StableBackStack<NavKey>,
    navigator: Navigator,
    vararg additionalDecorators: NavEntryDecorator<NavKey>,
): List<NavEntryDecorator<NavKey>> {
    val navigatorSubRouteDecorator = remember(stack, navigator) {
        getNavigatorSubRouteDecorator(stack.backStack, navigator)
    }

    return listOf(
        navigatorSubRouteDecorator,
        *additionalDecorators
    )
}

@Composable
fun rememberDecorators(
    stack: StableBackStack<NavKey>,
    vararg additionalDecorators: NavEntryDecorator<NavKey>,
): List<NavEntryDecorator<NavKey>> =
    rememberDecoratorsInternal(
        stack = stack,
        navigator = Navigator(stack),
        *additionalDecorators
    )



fun getNavigatorSubRouteDecorator(
    backStack: NavBackStack<NavKey>,
    navigator: Navigator = Navigator(backStack.toStable())
) = NavEntryDecorator<NavKey>(
    decorate = { entry ->
        CompositionLocalProvider(
            LocalNavigator provides navigator
        ) {
            entry.Content()
        }
    }
)

fun EntryProviderScope<NavKey>.appFeatures() {
    entry<RootRoutesStructure.DeviceManagementPage> {
        DeviceManagementScreen.Content()
    }
    entry<RootRoutesStructure.SettingsPage> {
        SettingsScreen.Content()
    }
}