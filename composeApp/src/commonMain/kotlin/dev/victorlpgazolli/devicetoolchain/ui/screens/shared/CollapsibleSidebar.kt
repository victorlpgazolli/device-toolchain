package dev.victorlpgazolli.devicetoolchain.ui.screens.shared

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalDrawerSheet
import androidx.compose.material3.NavigationDrawerItem
import androidx.compose.material3.NavigationDrawerItemDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.navigation3.runtime.NavKey
import dev.victorlpgazolli.devicetoolchain.navigation.RootRoutesStructure

val defaultOptions = listOf(
    RootRoutesStructure.DeviceManagementPage,
    RootRoutesStructure.SettingsPage,
)

fun NavKey.label(): String = when (this) {
    RootRoutesStructure.DeviceManagementPage -> "Devices"
    RootRoutesStructure.SettingsPage -> "Settings"
    else -> error("Unsupported NavKey for sidebar: $this")
}


@Composable
fun CollapsibleSidebar(
    currentView: NavKey,
    onViewChange: (NavKey) -> Unit,
    options: List<NavKey> = defaultOptions,
) {
    ModalDrawerSheet(
        modifier = Modifier
            .fillMaxHeight()
    ) {
        Column(
            modifier = Modifier.padding(16.dp).weight(1f),
        ) {
            Column(
                modifier = Modifier.padding(bottom=16.dp),
            ) {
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
            options.map {
                NavigationDrawerItem(
                    label = { Text(it.label()) },
                    selected = it == currentView,
                    modifier = Modifier.padding(vertical = 4.dp),
                    shape = RoundedCornerShape(8.dp),
                    onClick = { onViewChange(it) },
                    colors = NavigationDrawerItemDefaults.colors(
                        selectedContainerColor = MaterialTheme.colorScheme.primaryContainer,
                        unselectedContainerColor = Color.Transparent
                    )
                )
            }
        }


        Text(
            "Device Toolchain v1.0",
            modifier = Modifier.padding(16.dp),
            style = MaterialTheme.typography.bodySmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
    }
}
