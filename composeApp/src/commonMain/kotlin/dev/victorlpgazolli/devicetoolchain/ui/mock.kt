package dev.victorlpgazolli.devicetoolchain.ui

import dev.victorlpgazolli.devicetoolchain.ui.models.Device
import dev.victorlpgazolli.devicetoolchain.ui.models.DeviceStatus
import dev.victorlpgazolli.devicetoolchain.ui.models.NetworkInfo
import dev.victorlpgazolli.devicetoolchain.ui.models.NetworkType
import dev.victorlpgazolli.devicetoolchain.ui.models.Platform
import dev.victorlpgazolli.devicetoolchain.ui.models.StorageInfo


class MockDataProvider {
    fun getMockDevices(): List<Device> {
        return listOf(
            Device(
                id = "1",
                model = "Samsung Galaxy S23",
                osVersion = "Android 14",
                platform = Platform.ANDROID,
                status = DeviceStatus.ONLINE,
                lastSeen = "test",
                serialNumber = "SM-S911BZWAEPR",
                batteryLevel = 78,
                storage = StorageInfo(
                    used = 89L * 1024 * 1024 * 1024, // 89 GB
                    total = 256L * 1024 * 1024 * 1024 // 256 GB
                ),
                network = NetworkInfo(
                    type = NetworkType.WIFI,
                    signalStrength = 85
                )
            ),
            Device(
                id = "2",
                model = "iPhone 15 Pro",
                osVersion = "iOS 17.1",
                platform = Platform.IOS,
                status = DeviceStatus.ONLINE,
                lastSeen = "test", // 2 minutos atrás
                serialNumber = "FK7Y3LL/A",
                batteryLevel = 92,
                storage = StorageInfo(
                    used = 156L * 1024 * 1024 * 1024, // 156 GB
                    total = 512L * 1024 * 1024 * 1024 // 512 GB
                ),
                network = NetworkInfo(
                    type = NetworkType.WIFI,
                    signalStrength = 95
                )
            ),
            Device(
                id = "3",
                model = "Google Pixel 8",
                osVersion = "Android 14",
                platform = Platform.ANDROID,
                status = DeviceStatus.CONNECTING,
                lastSeen = "test", // 5 minutos atrás
                serialNumber = "G8PX4Y2Z1A",
                batteryLevel = 45,
                storage = StorageInfo(
                    used = 67L * 1024 * 1024 * 1024, // 67 GB
                    total = 128L * 1024 * 1024 * 1024 // 128 GB
                ),
                network = NetworkInfo(
                    type = NetworkType.CELLULAR,
                    signalStrength = 72
                )
            ),
            Device(
                id = "4",
                model = "iPad Air",
                osVersion = "iPadOS 17.0",
                platform = Platform.IOS,
                status = DeviceStatus.OFFLINE,
                lastSeen = "test", // 1 dia atrás
                serialNumber = "MM9L3LL/A",
                batteryLevel = 12,
                storage = StorageInfo(
                    used = 34L * 1024 * 1024 * 1024, // 34 GB
                    total = 64L * 1024 * 1024 * 1024 // 64 GB
                ),
                network = NetworkInfo(
                    type = NetworkType.WIFI,
                    signalStrength = 0
                )
            ),
            Device(
                id = "5",
                model = "OnePlus 11",
                osVersion = "Android 13",
                platform = Platform.ANDROID,
                status = DeviceStatus.ONLINE,
                lastSeen = "test",
                serialNumber = "OP11CPH2449",
                batteryLevel = 67,
                storage = StorageInfo(
                    used = 145L * 1024 * 1024 * 1024, // 145 GB
                    total = 256L * 1024 * 1024 * 1024 // 256 GB
                ),
                network = NetworkInfo(
                    type = NetworkType.WIFI,
                    signalStrength = 78
                )
            )
        )
    }
}
