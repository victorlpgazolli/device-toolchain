package dev.victorlpgazolli.devicetoolchain.navigation

import androidx.navigation3.runtime.NavBackStack
import androidx.navigation3.runtime.NavKey

class Navigator(val backStack: NavBackStack<NavKey>) {
    fun navigate(route: NavKey){
        backStack.add(route)
    }

    fun replace(route: NavKey){
        backStack.removeLastOrNull()
        navigate(route)
    }

    fun goBack(){
        backStack.removeLastOrNull()
    }

    val currentRoute: NavKey
        get() = backStack.last()
}