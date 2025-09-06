package dev.victorlpgazolli.devicetoolchain.ui.screens

import androidx.compose.runtime.Composable

interface ScreenNameRegistry

abstract class Screen {

    abstract val name: ScreenNameRegistry

    @Composable
    abstract fun Content(): Unit

}