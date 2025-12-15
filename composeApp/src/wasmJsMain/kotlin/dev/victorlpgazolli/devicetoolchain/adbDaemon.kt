@file:JsModule("@yume-chan/adb-daemon-webusb")

package dev.victorlpgazolli.devicetoolchain

import kotlin.js.Promise

external class AdbDaemonWebUsbDeviceManager {
    companion object {
        val BROWSER: AdbDaemonWebUsbDeviceManager?
    }

    constructor(usbManager: USB)
    fun requestDevice(options: RequestDeviceOptions? = definedExternally): Promise<AdbDaemonWebUsbDevice>
    fun getDevices(): Promise<JsArray<AdbDaemonWebUsbDevice>>
    fun addDeviceFilter(filter: USBDeviceFilter): Unit
    fun removeDeviceFilter(filter: USBDeviceFilter): Unit
}



// WebUSB Device classes
external class AdbDaemonWebUsbDevice: JsAny {
    val raw: USBDevice
    val serial: String
    val name: String
    val manufacturerName: String
    val productName: String
    val productId: JsNumber
    val vendorId: JsNumber
    val opened: Boolean

    fun open(): Promise<JsAny?>
    fun close(): Promise<JsAny?>
    fun connect(): Promise<AdbDaemonWebUsbConnection>
}


external interface RequestDeviceOptions {
    val filters: JsArray<USBDeviceFilter>?
    val exclusionFilters: JsArray<USBDeviceFilter>?
}

external class AdbDaemonWebUsbDeviceObserver: JsAny{
    companion object {
        fun create(usb: USB, options: RequestDeviceOptions? = definedExternally): Promise<AdbDaemonWebUsbDeviceObserver>
    }

    val onDeviceAdd: EventEmitter<JsArray<AdbDaemonWebUsbDevice>, JsAny>
    val onDeviceRemove: EventEmitter<JsArray<AdbDaemonWebUsbDevice>, JsAny>
    val onListChange: EventEmitter<JsArray<AdbDaemonWebUsbDevice>, JsAny>
    val current: JsArray<AdbDaemonWebUsbDevice>

    fun dispose(): Unit
}

external class AdbWebUsbBackend {
    fun getDevices(): Promise<JsArray<AdbDaemonWebUsbDevice>>
    fun connect(device: AdbDaemonWebUsbDevice): Promise<AdbTransport>
}

external class AdbWebUsbBackendManager {
    companion object {
        val BROWSER: AdbWebUsbBackendManager?
    }

    constructor(usbManager: USB)
    val backend: AdbWebUsbBackend
    val observer: AdbDaemonWebUsbDeviceObserver
}
// Connection class
external class AdbDaemonWebUsbConnection: JsAny {
    val readable: ReadableStream<AdbPacketData>
    val writable: WritableStream<AdbPacketInit>

    constructor(device: AdbDaemonWebUsbDevice, inEndpoint: USBEndpoint, outEndpoint: USBEndpoint, usbManager: USB)
}