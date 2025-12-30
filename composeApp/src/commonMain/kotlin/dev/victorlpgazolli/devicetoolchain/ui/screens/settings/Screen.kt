package dev.victorlpgazolli.devicetoolchain.ui.screens.settings

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import dev.victorlpgazolli.devicetoolchain.navigation.SettingsRoutes
import dev.victorlpgazolli.devicetoolchain.ui.screens.Screen
import dev.victorlpgazolli.devicetoolchain.ui.screens.settings.uiModel.SettingsUiModel
import org.kodein.di.compose.rememberInstance


data object SettingsScreen: Screen() {
    override val name = SettingsRoutes.SettingsHomePage

    @Composable
    override fun Content() {
        val uiModel by rememberInstance<SettingsUiModel>()
        val uiState by uiModel.collectAsState()

        LaunchedEffect(Unit) {
            uiModel.fetchConfigurations()
        }

        SettingsView(
            uiState = uiState,
            handleAction = uiModel::handleAction
        )
    }
}