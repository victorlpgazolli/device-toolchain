@file:OptIn(ExperimentalMaterial3Api::class)

package dev.victorlpgazolli.devicetoolchain



import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material3.DrawerValue
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalNavigationDrawer
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.material3.rememberDrawerState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Modifier
import androidx.navigation3.runtime.entryProvider
import androidx.navigation3.ui.NavDisplay
import dev.victorlpgazolli.devicetoolchain.di.appModule
import dev.victorlpgazolli.devicetoolchain.navigation.RootRoutesStructure
import dev.victorlpgazolli.devicetoolchain.navigation.appFeatures
import dev.victorlpgazolli.devicetoolchain.navigation.lastOrNull
import dev.victorlpgazolli.devicetoolchain.navigation.rememberDecorators
import dev.victorlpgazolli.devicetoolchain.navigation.rememberNavStack
import dev.victorlpgazolli.devicetoolchain.navigation.rememberNavigator
import dev.victorlpgazolli.devicetoolchain.ui.screens.deviceManagement.uiModel.DeviceManagementUiAction
import dev.victorlpgazolli.devicetoolchain.ui.screens.deviceManagement.uiModel.DeviceManagementUiModel
import dev.victorlpgazolli.devicetoolchain.ui.screens.shared.CollapsibleSidebar
import dev.victorlpgazolli.devicetoolchain.ui.theme.ApplicationTheme
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import org.kodein.di.compose.rememberInstance
import org.kodein.di.compose.withDI


class Entrypoint {
    @Composable
    fun Content() {
        ApplicationTheme {
            withDI(appModule) {
                val uiModel by rememberInstance<DeviceManagementUiModel>()

                val backStack = rememberNavStack(
                    configuration = RootRoutesStructure.configuration,
                    initialStack = RootRoutesStructure.initialStack
                )
                val entryProvider = entryProvider {
                    appFeatures()
                }
                val navigator = rememberNavigator(backStack)
                LaunchedEffect(Unit) {
                    CoroutineScope(Dispatchers.Main).launch {
                        uiModel.handleAction(
                            DeviceManagementUiAction.Refresh
                        )
                    }
                }

                val drawerState = rememberDrawerState(DrawerValue.Closed)
                val scope = rememberCoroutineScope()
                backStack.lastOrNull()?.let { currentView ->
                    ModalNavigationDrawer(
                        drawerState = drawerState,
                        drawerContent = {
                            CollapsibleSidebar(
                                currentView = currentView,
                                onViewChange = { navigationKey ->
                                    navigator.replace(navigationKey)

                                    scope.launch {
                                        drawerState.close()
                                    }
                                },
                            )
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
                                            Icon(Icons.Filled.Menu, contentDescription = "Menu")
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
                                NavDisplay(
                                    backStack = backStack.backStack,
                                    entryProvider = entryProvider,
                                    entryDecorators = rememberDecorators(backStack)
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}

