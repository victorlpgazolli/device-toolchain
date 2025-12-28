package dev.victorlpgazolli.devicetoolchain.ui.screens

import androidx.compose.runtime.Composable
import androidx.navigation3.runtime.NavKey

abstract class Screen {

    abstract val name: NavKey

    @Composable
    abstract fun Content(): Unit

}