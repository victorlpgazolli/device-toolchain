//@file:OptIn(ExperimentalMaterial3Api::class)
//
//package dev.victorlpgazolli.devicetoolchain
//
////import dev.victorlpgazolli.devicetoolchain.ui.screens.UiModel_
////import dev.victorlpgazolli.devicetoolchain.ui.screens.deviceManagement.execution.DeviceExecution
////import dev.victorlpgazolli.devicetoolchain.ui.screens.deviceManagement.registration.Device
//import androidx.compose.foundation.background
//import androidx.compose.foundation.clickable
//import androidx.compose.foundation.layout.Arrangement
//import androidx.compose.foundation.layout.Box
//import androidx.compose.foundation.layout.Column
//import androidx.compose.foundation.layout.Row
//import androidx.compose.foundation.layout.Spacer
//import androidx.compose.foundation.layout.fillMaxHeight
//import androidx.compose.foundation.layout.fillMaxSize
//import androidx.compose.foundation.layout.fillMaxWidth
//import androidx.compose.foundation.layout.height
//import androidx.compose.foundation.layout.padding
//import androidx.compose.foundation.layout.width
//import androidx.compose.foundation.lazy.LazyColumn
//import androidx.compose.foundation.lazy.itemsIndexed
//import androidx.compose.material3.Divider
//import androidx.compose.material3.DrawerValue
//import androidx.compose.material3.ExperimentalMaterial3Api
//import androidx.compose.material3.IconButton
//import androidx.compose.material3.MaterialTheme
//import androidx.compose.material3.ModalDrawerSheet
//import androidx.compose.material3.ModalNavigationDrawer
//import androidx.compose.material3.NavigationDrawerItem
//import androidx.compose.material3.PrimaryTabRow
//import androidx.compose.material3.Scaffold
//import androidx.compose.material3.Tab
//import androidx.compose.material3.Text
//import androidx.compose.material3.TopAppBar
//import androidx.compose.material3.TopAppBarDefaults
//import androidx.compose.material3.darkColorScheme
//import androidx.compose.material3.rememberDrawerState
//import androidx.compose.runtime.Composable
//import androidx.compose.runtime.LaunchedEffect
//import androidx.compose.runtime.getValue
//import androidx.compose.runtime.mutableStateOf
//import androidx.compose.runtime.rememberCoroutineScope
//import androidx.compose.runtime.setValue
//import androidx.compose.ui.Alignment
//import androidx.compose.ui.Modifier
//import androidx.compose.ui.graphics.Color
//import androidx.compose.ui.text.font.FontWeight
//import androidx.compose.ui.unit.dp
//import kotlinx.coroutines.CoroutineScope
//import kotlinx.coroutines.Dispatchers
//import kotlinx.coroutines.launch
//import org.kodein.di.DI
//import org.kodein.di.bindProvider
//import org.kodein.di.bindSingleton
//import org.kodein.di.compose.localDI
//import org.kodein.di.compose.withDI
//import org.kodein.di.instance
//
//private val md_theme_dark_primary = Color(0xFFEEEEEC)
//private val md_theme_dark_onPrimary = Color(0xFF2E3436)
//private val md_theme_dark_primaryContainer = Color(0xFF73D216)
//private val md_theme_dark_onPrimaryContainer = Color(0xFF2E3436)
//private val md_theme_dark_secondary = Color(0xFF73D216)
//private val md_theme_dark_onSecondary = Color(0xFF2E3436)
//private val md_theme_dark_secondaryContainer = Color(0xFF75507B)
//private val md_theme_dark_onSecondaryContainer = Color(0xFF2E3436)
//private val md_theme_dark_tertiary = Color(0xFF75507B)
//private val md_theme_dark_onTertiary = Color(0xFF2E3436)
//private val md_theme_dark_tertiaryContainer = Color(0xFF75507B)
//private val md_theme_dark_onTertiaryContainer = Color(0xFF2E3436)
//private val md_theme_dark_error = Color(0xFFEF5350)
//private val md_theme_dark_onError = Color(0xFFF6F6F6)
//private val md_theme_dark_errorContainer = Color(0xFFB00020)
//private val md_theme_dark_onErrorContainer = Color(0xFFFFFFFF)
//private val md_theme_dark_background = Color(0xFF2E3436)
//private val md_theme_dark_onBackground = Color(0xFFF6F6F6)
//private val md_theme_dark_surface = Color(0xFF1E2426)
//private val md_theme_dark_onSurface = Color(0xFFF6F6F6)
//private val md_theme_dark_surfaceVariant = Color(0xFF424242)
//private val md_theme_dark_onSurfaceVariant = Color(0xFFBDBDBD)
//private val md_theme_dark_outline = Color(0xFF616161)
//private val md_theme_dark_inverseOnSurface = Color(0xFF121212)
//private val md_theme_dark_inverseSurface = Color(0xFFF6F6F6)
//private val md_theme_dark_inversePrimary = Color(0xFF73D216)
//private val md_theme_dark_surfaceTint = Color(0xFF73D216)
//private val md_theme_dark_outlineVariant = Color(0xFF424242)
//
//private val DarkColorScheme = darkColorScheme(
//    primary = md_theme_dark_primary,
//    onPrimary = md_theme_dark_onPrimary,
//    primaryContainer = md_theme_dark_primaryContainer,
//    onPrimaryContainer = md_theme_dark_onPrimaryContainer,
//    secondary = md_theme_dark_secondary,
//    onSecondary = md_theme_dark_onSecondary,
//    secondaryContainer = md_theme_dark_secondaryContainer,
//    onSecondaryContainer = md_theme_dark_onSecondaryContainer,
//    tertiary = md_theme_dark_tertiary,
//    onTertiary = md_theme_dark_onTertiary,
//    tertiaryContainer = md_theme_dark_tertiaryContainer,
//    onTertiaryContainer = md_theme_dark_onTertiaryContainer,
//    error = md_theme_dark_error,
//    onError = md_theme_dark_onError,
//    errorContainer = md_theme_dark_errorContainer,
//    onErrorContainer = md_theme_dark_onErrorContainer,
//    background = md_theme_dark_background,
//    onBackground = md_theme_dark_onBackground,
//    surface = md_theme_dark_surface,
//    onSurface = md_theme_dark_onSurface,
//    surfaceVariant = md_theme_dark_surfaceVariant,
//    onSurfaceVariant = md_theme_dark_onSurfaceVariant,
//    outline = md_theme_dark_outline,
//    inverseOnSurface = md_theme_dark_inverseOnSurface,
//    inverseSurface = md_theme_dark_inverseSurface,
//    inversePrimary = md_theme_dark_inversePrimary,
//    surfaceTint = md_theme_dark_surfaceTint,
//    outlineVariant = md_theme_dark_outlineVariant
//)
//
//@Composable
//private fun ApplicationTheme_(content: @Composable () -> Unit) {
//    MaterialTheme(
//        colorScheme = DarkColorScheme,
//        content = content
//    )
//}
//class Entrypoint {
//
//
//    @Composable
//    fun Content() {
//        ApplicationTheme_ {
//            withDI(diModule) {
//                val di = localDI()
//                val uiModel by di.instance<UiModel_>()
//                val mockDataProvider by di.instance<MockDataProvider>()
//                LaunchedEffect(Unit) {
//                    CoroutineScope(Dispatchers.Main).launch {
//                        uiModel.devices = mockDataProvider.getMockDevices()
//                    }
//                }
//
//                val drawerState = rememberDrawerState(DrawerValue.Closed)
//                val scope = rememberCoroutineScope()
//
//                ModalNavigationDrawer(
//                    drawerState = drawerState,
//                    drawerContent = {
//                        ModalDrawerSheet(
//                            modifier = Modifier.width(300.dp)
//                        ) {
//                            NavigationDrawerHeader_()
//                            NavigationDrawerItem(
//                                label = { Text("Device Manager") },
//                                selected = true,
//                                onClick = {
//                                    scope.launch { drawerState.close() }
//                                }
//                            )
//                        }
//                    },
//                    gesturesEnabled = drawerState.isOpen
//                ) {
//                    Scaffold(
//                        topBar = {
//                            TopAppBar(
//                                title = { Text("ya-webadb") },
//                                navigationIcon = {
//                                    IconButton(onClick = {
//                                        scope.launch { drawerState.apply { if (isClosed) open() else close() } }
//                                    }) {
////                                        Icon(Icons.Filled.Menu, contentDescription = "Menu")
//                                    }
//                                },
//                                colors = TopAppBarDefaults.topAppBarColors(
//                                    containerColor = MaterialTheme.colorScheme.background,
//                                    titleContentColor = MaterialTheme.colorScheme.onBackground
//                                )
//                            )
//                        }
//                    ) { paddingValues ->
//                        Box(modifier = Modifier.padding(paddingValues).fillMaxSize()) {
//                            DeviceManagerScreen_(uiModel)
//                        }
//                    }
//                }
//            }
//        }
//    }
//}
//
//@Composable
//private fun NavigationDrawerHeader_() {
//    Column(
//        modifier = Modifier.fillMaxWidth().padding(16.dp),
//        horizontalAlignment = Alignment.CenterHorizontally
//    ) {
//        Text(
//            text = "ya-webadb",
//            style = MaterialTheme.typography.headlineMedium,
//            color = MaterialTheme.colorScheme.onSurface
//        )
//        Spacer(Modifier.height(8.dp))
//        Text(
//            text = "Yet Another WebADB",
//            style = MaterialTheme.typography.bodyMedium,
//            color = MaterialTheme.colorScheme.onSurfaceVariant
//        )
//    }
//}
//
//
//@Composable
//private fun DeviceTable_(devices: List<Device>, selectedDevice: Device?, onDeviceSelected: (Device) -> Unit) {
//    Column(modifier = Modifier.fillMaxWidth().padding(16.dp)) {
//        // Table header
//        Row(
//            modifier = Modifier
//                .fillMaxWidth()
//                .background(MaterialTheme.colorScheme.surfaceVariant)
//                .padding(vertical = 8.dp)
//        ) {
//            Text("Serial", fontWeight = FontWeight.Bold, modifier = Modifier.weight(1f))
//            Text("Model", fontWeight = FontWeight.Bold, modifier = Modifier.weight(1f))
//            Text("Product", fontWeight = FontWeight.Bold, modifier = Modifier.weight(1f))
//            Text("State", fontWeight = FontWeight.Bold, modifier = Modifier.weight(0.7f))
//        }
//
//        // Device list
//        LazyColumn(
//            modifier = Modifier.fillMaxWidth()
//        ) {
//            itemsIndexed(devices) { index, device ->
//                val isSelected = device.id == selectedDevice?.id
//                Row(
//                    modifier = Modifier
//                        .fillMaxWidth()
//                        .background(
//                            if (isSelected) MaterialTheme.colorScheme.primaryContainer else MaterialTheme.colorScheme.surface
//                        )
//                        .clickable { onDeviceSelected(device) }
//                        .padding(vertical = 8.dp)
//                ) {
//                    Text(device.id, modifier = Modifier.weight(1f))
//                    Text(device.model, modifier = Modifier.weight(1f))
//                    Text(device.product, modifier = Modifier.weight(1f))
//                    Text(device.state, modifier = Modifier.weight(0.7f))
//                }
//            }
//        }
//    }
//}
//
//
//@Composable
//fun DeviceDetailView(
//    selectedDevice: Device?,
//    onTabSelected: (DetailedViewTab) -> Unit,
//    selectedTab: DetailedViewTab,
//) {
//    if (selectedDevice == null) {
//        Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
//            Text("No device selected.", color = MaterialTheme.colorScheme.onSurfaceVariant)
//        }
//    } else {
//        Column(modifier = Modifier.fillMaxSize()) {
//            PrimaryTabRow(selectedTabIndex = selectedTab.ordinal) {
//                DetailedViewTab.entries.forEach { tab ->
//                    Tab(
//                        selected = selectedTab == tab,
//                        onClick = { onTabSelected(tab) },
//                        text = { Text(tab.name) }
//                    )
//                }
//            }
//            Box(modifier = Modifier.fillMaxSize().padding(16.dp)) {
//                when (selectedTab) {
//                    DetailedViewTab.INFO -> InfoTabContent(selectedDevice.detailedViewData)
//                    DetailedViewTab.PROCESSES -> ProcessesTabContent(selectedDevice.detailedViewData)
//                    DetailedViewTab.SCREENCAP -> ScreencapTabContent()
//                }
//            }
//        }
//    }
//}
//
//@Composable
//fun InfoTabContent(data: DetailedViewData) {
//    LazyColumn(modifier = Modifier.fillMaxSize()) {
//        item {
//            Text("Device Properties", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
//            Spacer(Modifier.height(8.dp))
//        }
//        itemsIndexed (data.properties.entries.toList()) { index, (key, value) ->
//            Row(
//                modifier = Modifier.fillMaxWidth().padding(vertical = 4.dp),
//                horizontalArrangement = Arrangement.spacedBy(16.dp)
//            ) {
//                Text(key, modifier = Modifier.weight(1f), fontWeight = FontWeight.SemiBold)
//                Text(value, modifier = Modifier.weight(2f))
//            }
//        }
//    }
//}
//
//@Composable
//fun ProcessesTabContent(data: DetailedViewData) {
//    LazyColumn(modifier = Modifier.fillMaxSize()) {
//        item {
//            Text("Running Processes", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
//            Spacer(Modifier.height(8.dp))
//        }
//        itemsIndexed(data.processes) { index, process ->
//            Text(process, modifier = Modifier.fillMaxWidth().padding(vertical = 4.dp))
//        }
//    }
//}
//
//@Composable
//fun ScreencapTabContent() {
//    Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
//        Text("Screencap view placeholder", color = MaterialTheme.colorScheme.onSurfaceVariant)
//    }
//}
//
//@Composable
//private fun DeviceManagerScreen_(uiModel: UiModel_) {
//    Column(modifier = Modifier.fillMaxSize()) {
//        Row(
//            modifier = Modifier.fillMaxWidth().weight(1f)
//        ) {
//            DeviceTable_(
//                devices = uiModel.devices,
//                selectedDevice = uiModel.selectedDevice,
//                onDeviceSelected = { device -> uiModel.selectedDevice = device }
//            )
//            Divider(
//                modifier = Modifier.fillMaxHeight().width(2.dp).padding(vertical = 16.dp),
//                color = MaterialTheme.colorScheme.outline
//            )
//            DeviceDetailView(
//                selectedDevice = uiModel.selectedDevice,
//                onTabSelected = { tab -> uiModel.selectedTab = tab },
//                selectedTab = uiModel.selectedTab
//            )
//        }
//    }
//}
//
//
//data class Device(
//    val id: String,
//    val model: String,
//    val product: String,
//    val state: String,
//    val detailedViewData: DetailedViewData
//)
//
//data class DetailedViewData(
//    val properties: Map<String, String>,
//    val processes: List<String>
//)
//
//enum class DetailedViewTab {
//    INFO,
//    PROCESSES,
//    SCREENCAP
//}
//
//class UiModel_ {
//    var devices by mutableStateOf(emptyList<Device>())
//    var selectedDevice by mutableStateOf<Device?>(null)
//    var selectedTab by mutableStateOf(DetailedViewTab.INFO)
//}
//
//class MockDataProvider {
//    fun getMockDevices(): List<Device> {
//        val device1 = Device(
//            id = "emulator-5554",
//            model = "sdk_gphone64_x86_64",
//            product = "sdk_gphone64_x86_64",
//            state = "online",
//            detailedViewData = DetailedViewData(
//                properties = mapOf(
//                    "ro.product.model" to "sdk_gphone64_x86_64",
//                    "ro.build.version.release" to "14",
//                    "ro.build.fingerprint" to "google/sdk_gphone64_x86_64/sdk_gphone64_x86_64:14/UEB2.240319.011/11699703:user/release-keys",
//                    "ro.serialno" to "emulator-5554"
//                ),
//                processes = listOf("com.android.systemui", "com.google.android.inputmethod.latin", "com.example.app")
//            )
//        )
//        val device2 = Device(
//            id = "R52C703C7AB",
//            model = "SM-G973F",
//            product = "beyond1qlteue",
//            state = "unauthorized",
//            detailedViewData = DetailedViewData(
//                properties = emptyMap(),
//                processes = emptyList()
//            )
//        )
//        val device3 = Device(
//            id = "offline-device",
//            model = "Unknown",
//            product = "Unknown",
//            state = "offline",
//            detailedViewData = DetailedViewData(
//                properties = emptyMap(),
//                processes = emptyList()
//            )
//        )
//        return listOf(device1, device2, device3)
//    }
//}
//val appModule = DI.Module("appModule") {
//    bindSingleton { UiModel_() }
//    bindProvider { MockDataProvider() }
//}
//
//val diModule = DI {
//    import(appModule)
//}