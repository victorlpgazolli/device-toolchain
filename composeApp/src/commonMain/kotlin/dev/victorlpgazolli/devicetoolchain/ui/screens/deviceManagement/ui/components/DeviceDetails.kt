@file:OptIn(ExperimentalMaterial3Api::class)

package dev.victorlpgazolli.devicetoolchain.ui.screens.deviceManagement.ui.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.PrimaryTabRow
import androidx.compose.material3.Tab
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.navigation3.runtime.NavKey
import androidx.navigation3.runtime.entryProvider
import androidx.navigation3.runtime.rememberNavBackStack
import androidx.navigation3.ui.NavDisplay
import dev.victorlpgazolli.devicetoolchain.data.model.Device
import dev.victorlpgazolli.devicetoolchain.data.model.DeviceStatus
import dev.victorlpgazolli.devicetoolchain.navigation.DeviceInfoSectionTabs
import dev.victorlpgazolli.devicetoolchain.navigation.deviceIdParamDecorator
import dev.victorlpgazolli.devicetoolchain.navigation.featureDeviceInfoTabs
import dev.victorlpgazolli.devicetoolchain.navigation.getFallbackScreen
import dev.victorlpgazolli.devicetoolchain.navigation.rememberDecorators


private fun NavKey.getLabel(): String {
    return when (this) {
        DeviceInfoSectionTabs.DeviceDetailsTab -> "Details"
        DeviceInfoSectionTabs.DeviceActionsTab -> "Actions"
        else -> "Unknown"
    }
}
private fun NavKey.getSelectedIndex(): Int {
    return when (this) {
        DeviceInfoSectionTabs.DeviceDetailsTab -> 0
        DeviceInfoSectionTabs.DeviceActionsTab -> 1
        else -> 0
    }
}

@Composable
fun DeviceDetails(
    selectedDevice: Device,
    onClose: () -> Unit,
    onTabSelected: (NavKey) -> Unit,
    selectedTab: NavKey,
) {
    println(selectedTab)
    val entryProvider = entryProvider(
        fallback = {
            DeviceInfoSectionTabs.getFallbackScreen(selectedDevice.id)
        }
    ) {
        featureDeviceInfoTabs(selectedDevice.id)
    }

    val backStack = rememberNavBackStack(
        configuration = DeviceInfoSectionTabs.configuration,
        *DeviceInfoSectionTabs.keys.toTypedArray()
    )

    Card(
        modifier = Modifier.fillMaxSize(),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
    ) {
        Column(modifier = Modifier.fillMaxSize()) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row {
                    IconButton(onClick = {
                        onClose()
                    }) {
                        Icon(
                            Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = "Back",
                            tint = MaterialTheme.colorScheme.primary
                        )
                    }
                    Column {
                        Text(
                            text = "${selectedDevice.name} - ${selectedDevice.model}",
                            style = MaterialTheme.typography.headlineSmall,
                            fontWeight = FontWeight.SemiBold
                        )
                        Text(
                            text = selectedDevice.serialNumber,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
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

            PrimaryTabRow(selectedTabIndex = selectedTab.getSelectedIndex()) {
                DeviceInfoSectionTabs.keys.forEach { tab ->
                    Tab(
                        selected = selectedTab == tab,
                        onClick = { onTabSelected(tab) },
                        text = { Text(tab.getLabel()) }
                    )
                }
            }

            Box(modifier = Modifier.fillMaxSize().padding(16.dp)) {
                NavDisplay(
                    entryProvider = entryProvider,
                    backStack = backStack,
                    entryDecorators = rememberDecorators(
                        backStack = backStack,
                        additionalDecorators = arrayOf(
                            deviceIdParamDecorator
                        )
                    )
                )
            }
        }
    }
}