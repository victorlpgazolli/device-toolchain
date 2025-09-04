package dev.victorlpgazolli.devicetoolchain

import androidx.compose.ui.ExperimentalComposeUiApi
import androidx.compose.ui.window.ComposeViewport
import kotlinx.browser.document

@OptIn(ExperimentalComposeUiApi::class)
fun main() {
    val entrypoint = Entrypoint()
    ComposeViewport(document.body!!) {
        entrypoint.Content()
    }
}