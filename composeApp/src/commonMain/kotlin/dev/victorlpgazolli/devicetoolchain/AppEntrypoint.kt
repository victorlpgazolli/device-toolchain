@file:OptIn(ExperimentalMaterial3Api::class)

package dev.victorlpgazolli.devicetoolchain



import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Divider
import androidx.compose.material3.DrawerValue
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalDrawerSheet
import androidx.compose.material3.ModalNavigationDrawer
import androidx.compose.material3.NavigationDrawerItem
import androidx.compose.material3.PrimaryTabRow
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Tab
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.rememberDrawerState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import org.kodein.di.DI
import org.kodein.di.bindProvider
import org.kodein.di.bindSingleton
import org.kodein.di.compose.localDI
import org.kodein.di.compose.withDI
import org.kodein.di.instance

// ============= TEMA E CORES =============

private val md_theme_dark_primary = Color(0xFFEEEEEC)
private val md_theme_dark_onPrimary = Color(0xFF2E3436)
private val md_theme_dark_primaryContainer = Color(0xFF73D216)
private val md_theme_dark_onPrimaryContainer = Color(0xFF2E3436)
private val md_theme_dark_secondary = Color(0xFF73D216)
private val md_theme_dark_onSecondary = Color(0xFF2E3436)
private val md_theme_dark_secondaryContainer = Color(0xFF75507B)
private val md_theme_dark_onSecondaryContainer = Color(0xFF2E3436)
private val md_theme_dark_tertiary = Color(0xFF75507B)
private val md_theme_dark_onTertiary = Color(0xFF2E3436)
private val md_theme_dark_tertiaryContainer = Color(0xFF75507B)
private val md_theme_dark_onTertiaryContainer = Color(0xFF2E3436)
private val md_theme_dark_error = Color(0xFFEF5350)
private val md_theme_dark_onError = Color(0xFFF6F6F6)
private val md_theme_dark_errorContainer = Color(0xFFB00020)
private val md_theme_dark_onErrorContainer = Color(0xFFFFFFFF)
private val md_theme_dark_background = Color(0xFF2E3436)
private val md_theme_dark_onBackground = Color(0xFFF6F6F6)
private val md_theme_dark_surface = Color(0xFF1E2426)
private val md_theme_dark_onSurface = Color(0xFFF6F6F6)
private val md_theme_dark_surfaceVariant = Color(0xFF424242)
private val md_theme_dark_onSurfaceVariant = Color(0xFFBDBDBD)
private val md_theme_dark_outline = Color(0xFF616161)
private val md_theme_dark_inverseOnSurface = Color(0xFF121212)
private val md_theme_dark_inverseSurface = Color(0xFFF6F6F6)
private val md_theme_dark_inversePrimary = Color(0xFF73D216)
private val md_theme_dark_surfaceTint = Color(0xFF73D216)
private val md_theme_dark_outlineVariant = Color(0xFF424242)

private val DarkColorScheme = darkColorScheme(
    primary = md_theme_dark_primary,
    onPrimary = md_theme_dark_onPrimary,
    primaryContainer = md_theme_dark_primaryContainer,
    onPrimaryContainer = md_theme_dark_onPrimaryContainer,
    secondary = md_theme_dark_secondary,
    onSecondary = md_theme_dark_onSecondary,
    secondaryContainer = md_theme_dark_secondaryContainer,
    onSecondaryContainer = md_theme_dark_onSecondaryContainer,
    tertiary = md_theme_dark_tertiary,
    onTertiary = md_theme_dark_onTertiary,
    tertiaryContainer = md_theme_dark_tertiaryContainer,
    onTertiaryContainer = md_theme_dark_onTertiaryContainer,
    error = md_theme_dark_error,
    onError = md_theme_dark_onError,
    errorContainer = md_theme_dark_errorContainer,
    onErrorContainer = md_theme_dark_onErrorContainer,
    background = md_theme_dark_background,
    onBackground = md_theme_dark_onBackground,
    surface = md_theme_dark_surface,
    onSurface = md_theme_dark_onSurface,
    surfaceVariant = md_theme_dark_surfaceVariant,
    onSurfaceVariant = md_theme_dark_onSurfaceVariant,
    outline = md_theme_dark_outline,
    inverseOnSurface = md_theme_dark_inverseOnSurface,
    inverseSurface = md_theme_dark_inverseSurface,
    inversePrimary = md_theme_dark_inversePrimary,
    surfaceTint = md_theme_dark_surfaceTint,
    outlineVariant = md_theme_dark_outlineVariant
)

@Composable
fun ApplicationTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = DarkColorScheme,
        content = content
    )
}

// ============= DATA CLASSES =============

data class Device(
    val id: String,
    val model: String,
    val osVersion: String,
    val platform: Platform,
    val status: DeviceStatus,
    val lastSeen: String,
    val serialNumber: String,
    val batteryLevel: Int? = null,
    val storage: StorageInfo? = null,
    val network: NetworkInfo? = null
)

data class StorageInfo(
    val used: Long,
    val total: Long
)

data class NetworkInfo(
    val type: NetworkType,
    val signalStrength: Int? = null
)

enum class Platform {
    ANDROID, IOS
}

enum class DeviceStatus {
    ONLINE, OFFLINE, CONNECTING
}

enum class NetworkType {
    WIFI, CELLULAR, UNKNOWN
}

enum class DeviceAction {
    REBOOT, SCREENSHOT, INSTALL_APP, UNINSTALL_APP, CLEAR_CACHE, FACTORY_RESET
}

enum class ViewType {
    DEVICES, SETTINGS
}

enum class DeviceDetailTab {
    DETAILS, ACTIONS
}

// ============= UI MODEL =============

class UiModel {
    var devices by mutableStateOf(emptyList<Device>())
    var selectedDevice by mutableStateOf<Device?>(null)
    var selectedTab by mutableStateOf(DeviceDetailTab.DETAILS)
    var currentView by mutableStateOf(ViewType.DEVICES)
    var loading by mutableStateOf(false)
    var isExecutingAction by mutableStateOf(false)
}

// ============= MOCK DATA PROVIDER =============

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

// ============= UTILITÁRIOS =============

object DeviceUtils {
    fun formatBytes(bytes: Long): String {
        return "${(bytes / (1024.0 * 1024.0 * 1024.0))} GB"
    }

    fun getStatusColor(status: DeviceStatus): Color {
        return when (status) {
            DeviceStatus.ONLINE -> Color(0xFF4CAF50) // Verde
            DeviceStatus.OFFLINE -> Color(0xFF9E9E9E) // Cinza
            DeviceStatus.CONNECTING -> Color(0xFFFF9800) // Laranja
        }
    }

//    fun getPlatformIcon(platform: Platform) = when (platform) {
//        Platform.ANDROID -> Text("Icon Android")
//        Platform.IOS -> Text("Icon iOS")
//    }

}

// ============= COMPONENTES UI =============

@Composable
fun StatusIndicator(status: DeviceStatus) {
    Box(
        modifier = Modifier
            .width(8.dp)
            .height(8.dp)
            .clip(RoundedCornerShape(4.dp))
            .background(DeviceUtils.getStatusColor(status))
    )
}

@Composable
fun PlatformIcon(platform: Platform) {
    Text("Icon ${platform.name}")
//    Icon(
//        imageVector = DeviceUtils.getPlatformIcon(platform),
//        contentDescription = platform.name,
//        tint = MaterialTheme.colorScheme.onSurfaceVariant
//    )
}

@Composable
fun DeviceTable(
    devices: List<Device>,
    selectedDevice: Device?,
    onDeviceSelected: (Device) -> Unit
) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(
                text = "Connected Devices",
                style = MaterialTheme.typography.headlineSmall,
                fontWeight = FontWeight.SemiBold
            )
            Text(
                text = "${devices.size} device(s) found",
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )

            Spacer(modifier = Modifier.height(16.dp))

            // Table header
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(MaterialTheme.colorScheme.surfaceVariant)
                    .padding(vertical = 8.dp, horizontal = 16.dp)
            ) {
                Text("Device", fontWeight = FontWeight.Bold, modifier = Modifier.weight(1f))
                Text("Model", fontWeight = FontWeight.Bold, modifier = Modifier.weight(1f))
                Text("OS Version", fontWeight = FontWeight.Bold, modifier = Modifier.weight(1f))
                Text("Platform", fontWeight = FontWeight.Bold, modifier = Modifier.weight(0.7f))
                Text("Status", fontWeight = FontWeight.Bold, modifier = Modifier.weight(0.7f))
            }

            // Device list
            LazyColumn(modifier = Modifier.fillMaxWidth()) {
                itemsIndexed(devices) { index, device ->
                    val isSelected = device.id == selectedDevice?.id

                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .background(
                                if (isSelected) MaterialTheme.colorScheme.primaryContainer
                                else MaterialTheme.colorScheme.surface
                            )
                            .clickable { onDeviceSelected(device) }
                            .padding(vertical = 8.dp, horizontal = 16.dp)
                    ) {
                        Row(
                            modifier = Modifier.weight(1f),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            PlatformIcon(device.platform)
                            Spacer(modifier = Modifier.width(8.dp))
                            Column {
                                Text(
                                    text = device.model,
                                    fontWeight = FontWeight.Medium
                                )
                                Text(
                                    text = device.serialNumber,
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }
                        }
                        Text(device.model, modifier = Modifier.weight(1f))
                        Text(device.osVersion, modifier = Modifier.weight(1f))
                        Text(device.platform.name, modifier = Modifier.weight(0.7f))
                        Row(
                            modifier = Modifier.weight(0.7f),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            StatusIndicator(device.status)
                            Spacer(modifier = Modifier.width(8.dp))
                            Text(
                                text = device.status.name.lowercase().replaceFirstChar { it.uppercase() },
                                style = MaterialTheme.typography.bodySmall
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun DeviceDetails(
    selectedDevice: Device?,
    onTabSelected: (DeviceDetailTab) -> Unit,
    selectedTab: DeviceDetailTab,
    onActionExecuted: (DeviceAction) -> Unit
) {
    if (selectedDevice == null) {
        Box(
            modifier = Modifier.fillMaxSize(),
            contentAlignment = Alignment.Center
        ) {
            Text(
                "No device selected.",
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
    } else {
        Card(
            modifier = Modifier.fillMaxSize(),
            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
        ) {
            Column(modifier = Modifier.fillMaxSize()) {
                // Header
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column {
                        Text(
                            text = selectedDevice.model,
                            style = MaterialTheme.typography.headlineSmall,
                            fontWeight = FontWeight.SemiBold
                        )
                        Text(
                            text = selectedDevice.serialNumber,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                    Card(
                        colors = CardDefaults.cardColors(
                            containerColor = when (selectedDevice.status) {
                                DeviceStatus.ONLINE -> MaterialTheme.colorScheme.primaryContainer
                                DeviceStatus.CONNECTING -> Color(0xFFFF9800)
                                DeviceStatus.OFFLINE -> MaterialTheme.colorScheme.surfaceVariant
                            }
                        )
                    ) {
                        Text(
                            text = selectedDevice.status.name.lowercase().replaceFirstChar { it.uppercase() },
                            modifier = Modifier.padding(horizontal = 12.dp, vertical = 4.dp),
                            style = MaterialTheme.typography.bodySmall
                        )
                    }
                }

                // Tabs
                PrimaryTabRow(selectedTabIndex = selectedTab.ordinal) {
                    DeviceDetailTab.entries.forEach { tab ->
                        Tab(
                            selected = selectedTab == tab,
                            onClick = { onTabSelected(tab) },
                            text = { Text(tab.name) }
                        )
                    }
                }

                // Content
                Box(modifier = Modifier.fillMaxSize().padding(16.dp)) {
                    when (selectedTab) {
                        DeviceDetailTab.DETAILS -> DeviceDetailsContent(selectedDevice)
                        DeviceDetailTab.ACTIONS -> DeviceActionsContent(
                            selectedDevice,
                            onActionExecuted
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun DeviceDetailsContent(device: Device) {
    LazyColumn(modifier = Modifier.fillMaxSize()) {
        item {
            Text(
                "Device Information",
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold
            )
            Spacer(modifier = Modifier.height(16.dp))
        }

        item {
            Card(
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant)
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text(
                        "Basic Information",
                        style = MaterialTheme.typography.titleSmall,
                        fontWeight = FontWeight.SemiBold
                    )
                    Spacer(modifier = Modifier.height(8.dp))

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Column(modifier = Modifier.weight(1f)) {
                            Text("Platform", color = MaterialTheme.colorScheme.onSurfaceVariant)
                            Text(device.platform.name, fontWeight = FontWeight.Medium)
                        }
                        Column(modifier = Modifier.weight(1f)) {
                            Text("OS Version", color = MaterialTheme.colorScheme.onSurfaceVariant)
                            Text(device.osVersion, fontWeight = FontWeight.Medium)
                        }
                    }

                    Spacer(modifier = Modifier.height(8.dp))

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Column(modifier = Modifier.weight(1f)) {
                            Text("Last Seen", color = MaterialTheme.colorScheme.onSurfaceVariant)
                            Text("Date", fontWeight = FontWeight.Medium)
                        }
                        Column(modifier = Modifier.weight(1f)) {
                            Text("Serial Number", color = MaterialTheme.colorScheme.onSurfaceVariant)
                            Text(device.serialNumber, fontWeight = FontWeight.Medium)
                        }
                    }
                }
            }
        }

        device.batteryLevel?.let { batteryLevel ->
            item {
                Spacer(modifier = Modifier.height(16.dp))
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant)
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically
                        ) {
//                            Icon(
//                                Icons.Filled.BatteryFull,
//                                contentDescription = "Battery",
//                                tint = MaterialTheme.colorScheme.primary
//                            )
                            Text("Icon BatteryFull")
                            Spacer(modifier = Modifier.width(8.dp))
                            Text(
                                "Battery",
                                style = MaterialTheme.typography.titleSmall,
                                fontWeight = FontWeight.SemiBold
                            )
                        }
                        Spacer(modifier = Modifier.height(8.dp))

                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Text("Level", color = MaterialTheme.colorScheme.onSurfaceVariant)
                            Text("$batteryLevel%", fontWeight = FontWeight.Medium)
                        }
                        Spacer(modifier = Modifier.height(4.dp))
                        LinearProgressIndicator(
                            progress = batteryLevel / 100f,
                            modifier = Modifier.fillMaxWidth()
                        )
                    }
                }
            }
        }

        device.storage?.let { storage ->
            item {
                Spacer(modifier = Modifier.height(16.dp))
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant)
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically
                        ) {
//                            Icon(
//                                Icons.Filled.Storage,
//                                contentDescription = "Storage",
//                                tint = MaterialTheme.colorScheme.primary
//                            )
                            Text("Icon Storage")
                            Spacer(modifier = Modifier.width(8.dp))
                            Text(
                                "Storage",
                                style = MaterialTheme.typography.titleSmall,
                                fontWeight = FontWeight.SemiBold
                            )
                        }
                        Spacer(modifier = Modifier.height(8.dp))

                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Text("Used", color = MaterialTheme.colorScheme.onSurfaceVariant)
                            Text(
                                "${DeviceUtils.formatBytes(storage.used)} / ${DeviceUtils.formatBytes(storage.total)}",
                                fontWeight = FontWeight.Medium
                            )
                        }
                        Spacer(modifier = Modifier.height(4.dp))
                        LinearProgressIndicator(
                            progress = storage.used.toFloat() / storage.total.toFloat(),
                            modifier = Modifier.fillMaxWidth()
                        )
                        Text(
                            "${((storage.used.toFloat() / storage.total.toFloat()) * 100)}% used",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }
            }
        }

        device.network?.let { network ->
            item {
                Spacer(modifier = Modifier.height(16.dp))
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant)
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically
                        ) {
//                            Icon(
//                                Icons.Filled.Wifi,
//                                contentDescription = "Network",
//                                tint = MaterialTheme.colorScheme.primary
//                            )
                            Text("Icon Wifi")
                            Spacer(modifier = Modifier.width(8.dp))
                            Text(
                                "Network",
                                style = MaterialTheme.typography.titleSmall,
                                fontWeight = FontWeight.SemiBold
                            )
                        }
                        Spacer(modifier = Modifier.height(8.dp))

                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Column(modifier = Modifier.weight(1f)) {
                                Text("Type", color = MaterialTheme.colorScheme.onSurfaceVariant)
                                Text(network.type.name, fontWeight = FontWeight.Medium)
                            }
                            network.signalStrength?.let { signal ->
                                Column(modifier = Modifier.weight(1f)) {
                                    Text("Signal Strength", color = MaterialTheme.colorScheme.onSurfaceVariant)
                                    Row(
                                        verticalAlignment = Alignment.CenterVertically
                                    ) {
//                                        Icon(
//                                            Icons.Filled.SignalCellular4Bar,
//                                            contentDescription = "Signal",
//                                            tint = MaterialTheme.colorScheme.primary
//                                        )
                                        Text("Icon SignalCellular4Bar")
                                        Spacer(modifier = Modifier.width(4.dp))
                                        Text("$signal%", fontWeight = FontWeight.Medium)
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun DeviceActionsContent(
    device: Device,
    onActionExecuted: (DeviceAction) -> Unit
) {
    LazyColumn(modifier = Modifier.fillMaxSize()) {
        item {
            Text(
                "Device Actions",
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold
            )
            Text(
                "Perform actions on ${device.model}",
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
            Spacer(modifier = Modifier.height(16.dp))
        }

        item {
            Card(
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant)
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Button(
                        onClick = { onActionExecuted(DeviceAction.SCREENSHOT) },
                        enabled = device.status == DeviceStatus.ONLINE,
                        modifier = Modifier.fillMaxWidth()
                    ) {
//                        Icon(Icons.Filled.CameraAlt, contentDescription = null)
                        Text("Icon CameraAlt")
                        Spacer(modifier = Modifier.width(8.dp))
                        Text("Take Screenshot")
                    }

                    Spacer(modifier = Modifier.height(8.dp))

                    Button(
                        onClick = { onActionExecuted(DeviceAction.REBOOT) },
                        enabled = device.status == DeviceStatus.ONLINE,
                        modifier = Modifier.fillMaxWidth()
                    ) {
//                        Icon(Icons.Filled.RestartAlt, contentDescription = null)
                        Text("Icon RestartAlt")
                        Spacer(modifier = Modifier.width(8.dp))
                        Text("Reboot Device")
                    }

                    Spacer(modifier = Modifier.height(8.dp))

                    Button(
                        onClick = { onActionExecuted(DeviceAction.INSTALL_APP) },
                        enabled = device.status == DeviceStatus.ONLINE,
                        modifier = Modifier.fillMaxWidth()
                    ) {
//                        Icon(Icons.Filled.Download, contentDescription = null)
                        Text("Icon Download")
                        Spacer(modifier = Modifier.width(8.dp))
                        Text("Install Application")
                    }

                    Spacer(modifier = Modifier.height(8.dp))

                    Button(
                        onClick = { onActionExecuted(DeviceAction.CLEAR_CACHE) },
                        enabled = device.status == DeviceStatus.ONLINE,
                        modifier = Modifier.fillMaxWidth()
                    ) {
//                        Icon(Icons.Filled.Clear, contentDescription = null)
                        Text("Icon Clear")
                        Spacer(modifier = Modifier.width(8.dp))
                        Text("Clear Cache")
                    }

                    Spacer(modifier = Modifier.height(8.dp))

                    Button(
                        onClick = { onActionExecuted(DeviceAction.FACTORY_RESET) },
                        enabled = device.status == DeviceStatus.ONLINE,
                        colors = ButtonDefaults.buttonColors(
                            containerColor = MaterialTheme.colorScheme.error
                        ),
                        modifier = Modifier.fillMaxWidth()
                    ) {
//                        Icon(Icons.Filled.Warning, contentDescription = null)
                        Spacer(modifier = Modifier.width(8.dp))
                        Text("Factory Reset")
                    }

                    if (device.status != DeviceStatus.ONLINE) {
                        Spacer(modifier = Modifier.height(16.dp))
                        Card(
                            colors = CardDefaults.cardColors(
                                containerColor = Color(0xFFFF9800).copy(alpha = 0.1f)
                            )
                        ) {
                            Text(
                                "Device must be online to perform actions",
                                modifier = Modifier.padding(12.dp),
                                style = MaterialTheme.typography.bodySmall,
                                color = Color(0xFFFF9800)
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun SettingsView() {
    LazyColumn(modifier = Modifier.fillMaxSize().padding(16.dp)) {
        item {
            Text(
                "Settings",
                style = MaterialTheme.typography.headlineMedium,
                fontWeight = FontWeight.Bold
            )
            Text(
                "Configure your device management preferences",
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
            Spacer(modifier = Modifier.height(24.dp))
        }

        item {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                Card(
                    modifier = Modifier.weight(1f),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically
                        ) {
//                            Icon(
//                                Icons.Filled.Build,
//                                contentDescription = "Setup",
//                                tint = MaterialTheme.colorScheme.primary
//                            )
                            Text("Icon Build")
                            Spacer(modifier = Modifier.width(8.dp))
                            Text(
                                "Setup",
                                style = MaterialTheme.typography.titleMedium,
                                fontWeight = FontWeight.SemiBold
                            )
                        }
                        Text(
                            "Configure device connection and management settings",
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                        Spacer(modifier = Modifier.height(16.dp))

                        Button(
                            onClick = { },
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Text("Configure Connections")
                        }
                    }
                }

                Card(
                    modifier = Modifier.weight(1f),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically
                        ) {
//                            Icon(
//                                Icons.Filled.Info,
//                                contentDescription = "About",
//                                tint = MaterialTheme.colorScheme.primary
//                            )
                            Text("Icon Info")
                            Spacer(modifier = Modifier.width(8.dp))
                            Text(
                                "About",
                                style = MaterialTheme.typography.titleMedium,
                                fontWeight = FontWeight.SemiBold
                            )
                        }
                        Text(
                            "Information about the Device Manager application",
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                        Spacer(modifier = Modifier.height(16.dp))

                        Text(
                            "Device Toolchain v1.0.0",
                            style = MaterialTheme.typography.bodySmall,
                            fontWeight = FontWeight.Medium
                        )
                        Text(
                            "A comprehensive device management tool for Android and iOS devices.",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun CollapsibleSidebar(
    currentView: ViewType,
    onViewChange: (ViewType) -> Unit
) {
    var isCollapsed by mutableStateOf(false)

    Card(
        modifier = Modifier
            .fillMaxHeight()
            .width(if (isCollapsed) 80.dp else 300.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
    ) {
        Column(modifier = Modifier.fillMaxSize()) {
            // Header
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                if (!isCollapsed) {
                    Column {
                        Text(
                            "Device Manager",
                            style = MaterialTheme.typography.titleLarge,
                            fontWeight = FontWeight.Bold
                        )
                        Text(
                            "Manage your connected devices",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }
                IconButton(onClick = { isCollapsed = !isCollapsed }) {
//                    Icon(
//                        if (isCollapsed) Icons.Filled.Menu else Icons.Filled.Close,
//                        contentDescription = if (isCollapsed) "Expand" else "Collapse"
//                    )
                    Text(if (isCollapsed) "Expand" else "Collapse")
                }
            }

            Divider()

            // Navigation
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Button(
                    onClick = { onViewChange(ViewType.DEVICES) },
                    modifier = Modifier.fillMaxWidth(),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = if (currentView == ViewType.DEVICES)
                            MaterialTheme.colorScheme.primaryContainer
                        else Color.Transparent
                    )
                ) {
//                    Icon(Icons.Filled.PhoneAndroid, contentDescription = null)
                    Text("Icon PhoneAndroid")
                    if (!isCollapsed) {
                        Spacer(modifier = Modifier.width(8.dp))
                        Text("Devices")
                    }
                }

                Button(
                    onClick = { onViewChange(ViewType.SETTINGS) },
                    modifier = Modifier.fillMaxWidth(),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = if (currentView == ViewType.SETTINGS)
                            MaterialTheme.colorScheme.primaryContainer
                        else Color.Transparent
                    )
                ) {
//                    Icon(Icons.Filled.Settings, contentDescription = null)
                    if (!isCollapsed) {
                        Spacer(modifier = Modifier.width(8.dp))
                        Text("Settings")
                    }
                }
            }

            if (!isCollapsed) {
                Divider()
                Text(
                    "Device Toolchain v1.0",
                    modifier = Modifier.padding(16.dp),
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }
    }
}

@Composable
fun DeviceManagerScreen(uiModel: UiModel) {
    Column(modifier = Modifier.fillMaxSize()) {
        // Header
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column {
                Text(
                    "Device Management",
                    style = MaterialTheme.typography.headlineMedium,
                    fontWeight = FontWeight.Bold
                )
                Text(
                    "Monitor and manage your connected devices",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
            Button(
                onClick = {
                    uiModel.loading = true
                    // Simula refresh
                    CoroutineScope(Dispatchers.Main).launch {
                        delay(1000)
                        uiModel.loading = false
                    }
                },
                enabled = !uiModel.loading
            ) {
                if (uiModel.loading) {
                    CircularProgressIndicator(
                        modifier = Modifier.width(16.dp).height(16.dp),
                        strokeWidth = 2.dp
                    )
                } else {
//                    Icon(Icons.Filled.Refresh, contentDescription = null)
                    Text("Icon Refresh")
                }
                Spacer(modifier = Modifier.width(8.dp))
                Text("Refresh")
            }
        }

        Divider()

        // Content
        Row(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp),
            horizontalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            // Device Table
            Box(
                modifier = Modifier
                    .weight(if (uiModel.selectedDevice != null) 1f else 2f)
            ) {
                if (uiModel.loading) {
                    Box(
                        modifier = Modifier.fillMaxSize(),
                        contentAlignment = Alignment.Center
                    ) {
                        CircularProgressIndicator()
                    }
                } else {
                    DeviceTable(
                        devices = uiModel.devices,
                        selectedDevice = uiModel.selectedDevice,
                        onDeviceSelected = { device -> uiModel.selectedDevice = device }
                    )
                }
            }

            // Device Details
            uiModel.selectedDevice?.let {
                Box(modifier = Modifier.weight(1f)) {
                    DeviceDetails(
                        selectedDevice = uiModel.selectedDevice,
                        onTabSelected = { tab -> uiModel.selectedTab = tab },
                        selectedTab = uiModel.selectedTab,
                        onActionExecuted = { action ->
                            uiModel.isExecutingAction = true
                            CoroutineScope(Dispatchers.Main).launch {
                                delay(2000) // Simula execução da ação
                                uiModel.isExecutingAction = false
                            }
                        }
                    )
                }
            }
        }
    }
}

// ============= ENTRYPOINT =============

class Entrypoint {
    @Composable
    fun Content() {
        ApplicationTheme {
            withDI(diModule) {
                val di = localDI()
                val uiModel by di.instance<UiModel>()
                val mockDataProvider by di.instance<MockDataProvider>()

                LaunchedEffect(Unit) {
                    CoroutineScope(Dispatchers.Main).launch {
                        uiModel.loading = true
                        delay(1000) // Simula carregamento
                        uiModel.devices = mockDataProvider.getMockDevices()
                        uiModel.loading = false
                    }
                }

                val drawerState = rememberDrawerState(DrawerValue.Closed)
                val scope = rememberCoroutineScope()

                ModalNavigationDrawer(
                    drawerState = drawerState,
                    drawerContent = {
                        ModalDrawerSheet(
                            modifier = Modifier.width(300.dp)
                        ) {
                            NavigationDrawerHeader()
                            NavigationDrawerItem(
                                label = { Text("Device Manager") },
                                selected = true,
                                onClick = {
                                    scope.launch { drawerState.close() }
                                }
                            )
                        }
                    },
                    gesturesEnabled = drawerState.isOpen
                ) {
                    Scaffold(
                        topBar = {
                            TopAppBar(
                                title = { Text("Device Toolchain") },
                                navigationIcon = {
                                    IconButton(onClick = {
                                        scope.launch {
                                            drawerState.apply {
                                                if (isClosed) open() else close()
                                            }
                                        }
                                    }) {
//                                        Icon(Icons.Filled.Menu, contentDescription = "Menu")
                                        Text("Icon Menu")
                                    }
                                },
                                colors = TopAppBarDefaults.topAppBarColors(
                                    containerColor = MaterialTheme.colorScheme.background,
                                    titleContentColor = MaterialTheme.colorScheme.onBackground
                                )
                            )
                        }
                    ) { paddingValues ->
                        Box(modifier = Modifier.padding(paddingValues).fillMaxSize()) {
                            when (uiModel.currentView) {
                                ViewType.DEVICES -> DeviceManagerScreen(uiModel)
                                ViewType.SETTINGS -> SettingsView()
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun NavigationDrawerHeader() {
    Column(
        modifier = Modifier.fillMaxWidth().padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = "Device Toolchain",
            style = MaterialTheme.typography.headlineMedium,
            color = MaterialTheme.colorScheme.onSurface
        )
        Spacer(Modifier.height(8.dp))
        Text(
            text = "Device Management System",
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
    }
}

// ============= DI MODULE =============


private val diModule = DI {
    import(DI.Module("appModule") {
        bindSingleton { UiModel() }
        bindProvider { MockDataProvider() }
    })
}
