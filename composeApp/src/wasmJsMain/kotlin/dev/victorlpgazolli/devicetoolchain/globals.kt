package dev.victorlpgazolli.devicetoolchain

import org.w3c.dom.Window

// Console global
external object console {
    fun log(vararg msg: JsAny?)
    fun info(vararg msg: JsAny?)
    fun warn(vararg msg: JsAny?)
    fun error(vararg msg: JsAny?)
    fun debug(vararg msg: JsAny?)
}


// Alternativa: inicializar usb como propriedade top-level (uso preferível se quiser evitar js() na função)
val usbGlobal: USB
    get() = getUsb()


// Create a function to get the USB object
external val window: Window
fun getUsb(): USB = js("navigator.usb")

// Create a function to get the Adb client
//fun getAdbClient(): Adb = js("new (require('@yume-chan-adb').default)()")