package dev.victorlpgazolli.devicetoolchain.navigation

import androidx.compose.runtime.Composable
import androidx.compose.runtime.Immutable
import androidx.compose.runtime.remember
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.navigation3.runtime.NavBackStack
import androidx.navigation3.runtime.NavKey
import androidx.navigation3.runtime.rememberNavBackStack
import androidx.savedstate.serialization.SavedStateConfiguration
import kotlin.jvm.JvmInline

val LocalNavigator = staticCompositionLocalOf<Navigator?> {
    null
}

@JvmInline
@Immutable
value class StableBackStack<T : NavKey>(val backStack: NavBackStack<T>)


fun <T : NavKey> StableBackStack<T>.lastOrNull(): T? {
    return backStack.lastOrNull()
}

@Composable
fun rememberNavigator(stack: StableBackStack<NavKey>): Navigator = remember(stack) {
    Navigator(stack)
}

fun NavBackStack<NavKey>.toStable(): StableBackStack<NavKey> {
    return StableBackStack(this)
}
@Composable
fun rememberNavStack(
    configuration: SavedStateConfiguration,
    initialStack: List<NavKey>
) = rememberNavBackStack(
    configuration = configuration,
    *initialStack.toTypedArray()
).toStable()

val LocalParams = staticCompositionLocalOf<NavigationParams?> {
    null
}
