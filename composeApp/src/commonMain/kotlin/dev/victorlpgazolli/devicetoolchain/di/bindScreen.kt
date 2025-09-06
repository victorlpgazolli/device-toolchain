package dev.victorlpgazolli.devicetoolchain.di

import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import dev.victorlpgazolli.devicetoolchain.ui.screens.Screen
import dev.victorlpgazolli.devicetoolchain.ui.screens.ScreenNameRegistry
import org.kodein.di.DI
import org.kodein.di.bindSet
import org.kodein.di.compose.localDI
import org.kodein.di.inBindSet
import org.kodein.di.instance
import org.kodein.di.singleton

typealias ScreenEntry = Pair<ScreenNameRegistry, Screen>

val screensModule = DI.Module("screensModule") {
    bindSet<ScreenEntry>()
}

fun DI.Builder.bindScreen(screen: Screen) {
    inBindSet<ScreenEntry> {
        add { singleton { screen.name to screen } }
    }
}
@Composable
fun rememberScreen(name: ScreenNameRegistry): Screen {
    val di = localDI()
    return remember {
        val screenSet: Set<ScreenEntry> by di.instance()

        val screen = screenSet.toMap()[name]

        requireNotNull(screen) { "Screen with name $name is not bound in DI." }
        screen
    }
}