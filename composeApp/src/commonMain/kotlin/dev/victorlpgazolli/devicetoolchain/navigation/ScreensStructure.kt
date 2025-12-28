package dev.victorlpgazolli.devicetoolchain.navigation

import androidx.navigation3.runtime.NavKey
import androidx.savedstate.serialization.SavedStateConfiguration
import dev.victorlpgazolli.devicetoolchain.data.model.DeviceId
import kotlinx.serialization.Serializable
import kotlinx.serialization.modules.SerializersModule
import kotlinx.serialization.modules.polymorphic

sealed class RootRoutesStructure {

    @Serializable
    data object DeviceManagementPage : NavKey
    @Serializable
    data object SettingsPage : NavKey

    companion object {
        val keys = listOf(
            SettingsPage,
            DeviceManagementPage,
        )
        val configuration: SavedStateConfiguration by lazy {
            SavedStateConfiguration {
                serializersModule = SerializersModule {
                    polymorphic(NavKey::class) {
                        subclass(DeviceManagementPage::class, DeviceManagementPage.serializer())
                        subclass(SettingsPage::class, SettingsPage.serializer())
                    }
                }
            }
        }
    }
}

sealed class DeviceManagementRoutes : NavKey {
    @Serializable
    data object ConnectedDevicesListSection : NavKey

    @Serializable
    data class DeviceInfoSection(val deviceId: DeviceId? = null): NavKey

    companion object {
        val keys: List<NavKey> = listOf(
            DeviceInfoSection(),
            ConnectedDevicesListSection,
        )

        val configuration: SavedStateConfiguration by lazy {
            SavedStateConfiguration {
                serializersModule = SerializersModule {
                    polymorphic(NavKey::class) {
                        subclass(ConnectedDevicesListSection::class, ConnectedDevicesListSection.serializer())
                        subclass(DeviceInfoSection::class, DeviceInfoSection.serializer())
                    }
                }
            }
        }
    }
}
sealed class DeviceInfoSectionTabs {
    @Serializable
    data class DeviceDetailsTab(val deviceId: DeviceId? = null) : NavKey

    @Serializable
    data class DeviceActionsTab(val deviceId: DeviceId? = null) : NavKey

    companion object {
        val keys: List<NavKey> = listOf(
            DeviceActionsTab(),
            DeviceDetailsTab(),
        )

        val configuration: SavedStateConfiguration by lazy {
            SavedStateConfiguration {
                serializersModule = SerializersModule {
                    polymorphic(NavKey::class) {
                        subclass(DeviceDetailsTab::class, DeviceDetailsTab.serializer())
                        subclass(DeviceActionsTab::class, DeviceActionsTab.serializer())
                    }
                }
            }
        }

    }
}

sealed class SettingsRoutes : NavKey {
    @Serializable
    data object SettingsHomePage : SettingsRoutes()

    companion object {
        val keys = listOf(
            SettingsHomePage
        )
    }
}


