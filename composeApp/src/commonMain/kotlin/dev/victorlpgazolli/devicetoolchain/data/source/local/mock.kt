package dev.victorlpgazolli.devicetoolchain.data.source.local

import dev.victorlpgazolli.devicetoolchain.data.model.Device
import dev.victorlpgazolli.devicetoolchain.data.model.DeviceId
import dev.victorlpgazolli.devicetoolchain.data.model.DeviceStatus
import dev.victorlpgazolli.devicetoolchain.data.model.NetworkInfo
import dev.victorlpgazolli.devicetoolchain.data.model.NetworkType
import dev.victorlpgazolli.devicetoolchain.data.model.Platform
import dev.victorlpgazolli.devicetoolchain.data.model.StorageInfo


internal class MockDataProvider {
    fun getMockDevices(): List<Device> {
        return listOf(
            Device(
                id = DeviceId("1"),
                model = "Samsung Galaxy",
                name = "Samsung Galaxy S23",
                brand = "Samsung",
                manufacturer = "Samsung",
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
                id = DeviceId("2"),
                model = "iPhone",
                name = "iPhone 15 Pro",
                brand = "Apple",
                manufacturer = "Apple",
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
                id = DeviceId("3"),
                model = "Google Pixel",
                name = "Google Pixel 8",
                brand = "Google",
                manufacturer = "Google",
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
                id = DeviceId("4"),
                model = "iPad Air",
                name = "iPad Air",
                brand = "Apple",
                manufacturer = "Apple",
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
                id = DeviceId("5"),
                model = "OnePlus",
                name = "OnePlus 11",
                brand = "Samsung",
                manufacturer = "Samsung",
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
