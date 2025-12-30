package dev.victorlpgazolli.devicetoolchain.navigation

import androidx.navigation3.runtime.NavKey

class Navigator(val stack: StableBackStack<NavKey>) {
    fun navigate(route: NavKey){
        stack.backStack.add(route)
    }

    fun replace(route: NavKey){
        stack.backStack.removeLastOrNull()
        navigate(route)
    }

    fun goBack(){
        stack.backStack.removeLastOrNull()
    }

}