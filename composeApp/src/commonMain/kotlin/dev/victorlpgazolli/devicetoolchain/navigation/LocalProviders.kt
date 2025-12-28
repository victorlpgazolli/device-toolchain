package dev.victorlpgazolli.devicetoolchain.navigation

import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.navigation3.runtime.NavBackStack
import androidx.navigation3.runtime.NavKey

val LocalNavigator = staticCompositionLocalOf<Navigator?> {
    null
}

@Composable
fun rememberNavigator(backStack: NavBackStack<NavKey>): Navigator = remember(backStack) {
    Navigator(backStack)
}

val LocalParams = staticCompositionLocalOf<NavigationParams?> {
    null
}
