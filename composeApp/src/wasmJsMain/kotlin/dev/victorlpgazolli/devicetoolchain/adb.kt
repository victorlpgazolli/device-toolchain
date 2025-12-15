@file:JsModule("@yume-chan/adb")

package dev.victorlpgazolli.devicetoolchain

import org.khronos.webgl.Uint8Array
import kotlin.js.Promise

// Web Streams API
external interface ReadableStream<T : JsAny>: JsAny {
    val locked: Boolean
    fun cancel(reason: JsAny? = definedExternally): Promise<JsAny?>
    fun getReader(): ReadableStreamDefaultReader<T>
    fun pipeTo(destination: WritableStream<T>): Promise<JsAny?>
    fun pipeThrough(transform: TransformStream<T, JsAny>): ReadableStream<JsAny>
}

external interface ReadableStreamDefaultReader<T : JsAny>: JsAny {
    fun read(): Promise<ReadableStreamReadResult<T>>
    fun cancel(reason: JsAny? = definedExternally): Promise<JsAny?>
    fun releaseLock(): Unit
}

external interface ReadableStreamReadResult<T : JsAny>: JsAny {
    val done: Boolean
    val value: T?
}

external interface WritableStream<T : JsAny>: JsAny {
    val locked: Boolean
    fun abort(reason: JsAny? = definedExternally): Promise<JsAny?>
    fun close(): Promise<JsAny?>
    fun getWriter(): WritableStreamDefaultWriter<T>
}

external interface WritableStreamDefaultWriter<T : JsAny>: JsAny {
    fun write(chunk: T): Promise<JsAny?>
    fun abort(reason: JsAny? = definedExternally): Promise<JsAny?>
    fun close(): Promise<JsAny?>
    fun releaseLock(): Unit
}

external interface TransformStream<I : JsAny, O : JsAny>: JsAny {
    val readable: ReadableStream<O>
    val writable: WritableStream<I>
}

external interface TransformStreamDefaultController<O : JsAny>: JsAny {
    fun enqueue(chunk: O): Unit
    fun close(): Unit
    fun error(reason: JsAny? = definedExternally): Unit
}

external interface QueuingStrategy<T : JsAny>: JsAny {
    val highWaterMark: JsNumber?
    val size: ((chunk: T) -> JsNumber)?
}

external interface UnderlyingSource<T : JsAny>: JsAny {
    val start: ((controller: ReadableStreamDefaultController<T>) -> Unit)?
    val pull: ((controller: ReadableStreamDefaultController<T>) -> Unit)?
    val cancel: ((reason: JsAny?) -> Unit)?
}

external interface UnderlyingSink<T : JsAny>: JsAny {
    val start: ((controller: WritableStreamDefaultController<T>) -> Unit)?
    val write: ((chunk: T, controller: WritableStreamDefaultController<T>) -> Unit)?
    val close: (() -> Unit)?
    val abort: ((reason: JsAny?) -> Unit)?
}

external interface ReadableStreamDefaultController<T : JsAny>: JsAny {
    fun enqueue(chunk: T): Unit
    fun close(): Unit
    fun error(reason: JsAny? = definedExternally): Unit
}

external interface WritableStreamDefaultController<T : JsAny>: JsAny {
    fun error(reason: JsAny? = definedExternally): Unit
}

// Core ADB classes
external class Adb(transport: AdbTransport): JsAny {
    val transport: AdbTransport
    val serial: String
    val banner: AdbBanner
    val clientFeatures: JsArray<AdbFeature>
    val deviceFeatures: JsArray<AdbFeature>
    val subprocess: AdbSubprocessService
    val power: AdbPower
    val reverse: AdbReverseService
    val tcpip: AdbTcpIpService

    fun canUseFeature(feature: AdbFeature): Boolean
    fun createSocket(service: String): Promise<AdbSocket>
    fun close(): Promise<JsAny?>
}

external interface AdbTransport: JsAny {
    val serial: String
    val maxPayloadSize: JsNumber
    val banner: AdbBanner
    val disconnected: Promise<JsAny?>
    val clientFeatures: JsArray<AdbFeature>

    fun connect(service: String): Promise<AdbSocket>
    fun addReverseTunnel(handler: (AdbSocket) -> Promise<JsAny?>, address: String? = definedExternally): Promise<JsString>
    fun removeReverseTunnel(address: String): Promise<JsAny?>
    fun clearReverseTunnels(): Promise<JsAny?>
    fun close(): Promise<JsAny?>
}

external interface AdbSocket: JsAny {
    val readable: ReadableStream<Uint8Array>
    val writable: WritableStream<Uint8Array>
    fun close(): Promise<JsAny?>
}

external interface AdbBanner {
    val version: JsNumber
    val maxPayloadSize: JsNumber
    val features: JsArray<AdbFeature>
}

external interface AdbFeature: JsAny

// ADB Services
external class AdbSync(adb: Adb) {
    fun stat(path: String): Promise<AdbSyncStat>
    fun lstat(path: String): Promise<AdbSyncStat>
    fun readdir(path: String): Promise<JsArray<AdbSyncStat>>
    fun read(path: String, options: AdbSyncReadOptions? = definedExternally): ReadableStream<Uint8Array>
    fun write(path: String, options: AdbSyncWriteOptions? = definedExternally): WritableStream<Uint8Array>
    fun send(path: String, options: AdbSyncSendOptions? = definedExternally): Promise<JsAny?>
    fun recv(path: String, options: AdbSyncRecvOptions? = definedExternally): Promise<JsAny?>
    fun isDirectory(path: String): Promise<JsBoolean>
    fun isFile(path: String): Promise<JsBoolean>
    fun isSymbolicLink(path: String): Promise<JsBoolean>
    fun size(path: String): Promise<JsNumber>
    fun utime(path: String, atime: JsNumber, mtime: JsNumber): Promise<JsAny?>
    fun dispose(): Promise<JsAny?>
}

external interface AdbSyncStat: JsAny {
    val name: String
    val mode: JsNumber
    val size: JsNumber
    val mtime: JsNumber
}

external interface AdbSyncReadOptions {
    val offset: JsNumber?
    val length: JsNumber?
}

external interface AdbSyncWriteOptions {
    val mode: JsNumber?
    val mtime: JsNumber?
    val dryRun: Boolean?
}

external interface AdbSyncSendOptions {
    val mode: JsNumber?
    val mtime: JsNumber?
    val dryRun: Boolean?
}

external interface AdbSyncRecvOptions {
    val dryRun: Boolean?
}

external class AdbPower(adb: Adb) {
    fun reboot(): Promise<JsAny?>
    fun reboot(reason: String): Promise<JsAny?>
    fun shutdown(): Promise<JsAny?>
    fun bootloader(): Promise<JsAny?>
    fun recovery(): Promise<JsAny?>
    fun sideload(): Promise<JsAny?>
    fun sideloadAutoReboot(): Promise<JsAny?>
}

external class AdbReverseService(adb: Adb): JsAny {
    fun list(): Promise<JsArray<AdbReversePort>>
    fun add(devicePort: JsNumber, localPort: JsNumber): Promise<JsAny?>
    fun add(devicePort: JsNumber, localAddress: String): Promise<JsAny?>
    fun remove(devicePort: JsNumber): Promise<JsAny?>
    fun removeAll(): Promise<JsAny?>
}

external interface AdbReversePort: JsAny {
    val devicePort: JsNumber
    val localPort: JsNumber
    val localAddress: String
}

external class AdbSubprocessService(adb: Adb): JsAny {
    fun spawn(command: String, args: JsArray<JsString>? = definedExternally): Promise<AdbSubprocess>
    fun shell(command: String): Promise<AdbSubprocess>
    fun shell(): Promise<AdbSubprocess>
}

external interface AdbSubprocess: JsAny {
    val stdin: WritableStream<Uint8Array>
    val stdout: ReadableStream<Uint8Array>
    val stderr: ReadableStream<Uint8Array>
    val exitCode: Promise<JsNumber>
    fun kill(): Promise<JsAny?>
}

external class AdbTcpIpService(adb: Adb): JsAny {
    fun enable(port: JsNumber? = definedExternally): Promise<JsAny?>
    fun disable(): Promise<JsAny?>
    fun waitForDisconnect(): Promise<JsAny?>
}

// ADB Packet classes
external class AdbPacket: JsAny {
    val command: JsNumber
    val arg0: JsNumber
    val arg1: JsNumber
    val payloadLength: JsNumber
    val checksum: JsNumber
    val magic: JsNumber
    val payload: Uint8Array
}

external class AdbPacketSerializeStream(
    override val readable: ReadableStream<Uint8Array>,
    override val writable: WritableStream<AdbPacketInit>
) : TransformStream<AdbPacketInit, Uint8Array> {
    constructor()
}

external class AdbPacketDeserializeStream(
    override val readable: ReadableStream<AdbPacket>,
    override val writable: WritableStream<Uint8Array>
) : TransformStream<Uint8Array, AdbPacket> {
    constructor()
}

external interface AdbPacketData: JsAny {
    val command: JsNumber
    val arg0: JsNumber
    val arg1: JsNumber
    val payloadLength: JsNumber
    val payload: Uint8Array
}

external interface AdbPacketInit: JsAny {
    val command: JsNumber
    val arg0: JsNumber
    val arg1: JsNumber
    val payloadLength: JsNumber
    val checksum: JsNumber
    val magic: JsNumber
    val payload: Uint8Array
}



// Stream classes
// Stream-extra library classes
external class ProgressStream<T : JsAny>(
    override val readable: ReadableStream<T>,
    override val writable: WritableStream<T>
) : TransformStream<T, T> {
    constructor(onProgress: (progress: JsNumber) -> Unit)
}

external class InspectStream<T : JsAny>(
    override val readable: ReadableStream<T>,
    override val writable: WritableStream<T>
) : TransformStream<T, T> {
    constructor(write: (value: T) -> Unit, extras: InspectStreamExtras? = definedExternally)
}

external interface InspectStreamExtras {
    val close: (() -> Unit)?
    val cancel: (() -> Unit)?
}

external class WrapReadableStream<T : JsAny>(override val locked: Boolean) : ReadableStream<T> {
    val readable: ReadableStream<T>
    constructor(wrapper: ReadableStream<T>)

    override fun cancel(reason: JsAny?): Promise<JsAny?> = definedExternally

    override fun getReader(): ReadableStreamDefaultReader<T> = definedExternally

    override fun pipeTo(destination: WritableStream<T>): Promise<JsAny?> = definedExternally

    override fun pipeThrough(transform: TransformStream<T, JsAny>): ReadableStream<JsAny> = definedExternally

}

external class WrapWritableStream<T : JsAny>(override val locked: Boolean) : WritableStream<T> {
    val writable: WritableStream<T>
    constructor(start: WritableStream<T>)

    override fun abort(reason: JsAny?): Promise<JsAny?> = definedExternally

    override fun close(): Promise<JsAny?> = definedExternally

    override fun getWriter(): WritableStreamDefaultWriter<T> = definedExternally
}

external class WrapConsumableStream<T : JsAny>(override val locked: Boolean) : ReadableStream<Consumable<T>> {
    constructor(stream: ReadableStream<T>)

    override fun cancel(reason: JsAny?): Promise<JsAny?> = definedExternally

    override fun getReader(): ReadableStreamDefaultReader<Consumable<T>> = definedExternally

    override fun pipeTo(destination: WritableStream<Consumable<T>>): Promise<JsAny?> = definedExternally

    override fun pipeThrough(transform: TransformStream<Consumable<T>, JsAny>): ReadableStream<JsAny> = definedExternally
}

external class PushReadableStream<T : JsAny>(override val locked: Boolean) : ReadableStream<T> {
    constructor(controller: (PushReadableStreamController<T>) -> Unit)

    override fun cancel(reason: JsAny?): Promise<JsAny?> = definedExternally

    override fun getReader(): ReadableStreamDefaultReader<T> = definedExternally

    override fun pipeTo(destination: WritableStream<T>): Promise<JsAny?> = definedExternally

    override fun pipeThrough(transform: TransformStream<T, JsAny>): ReadableStream<JsAny> = definedExternally
}

external interface PushReadableStreamController<T : JsAny>: JsAny {
    fun enqueue(chunk: T): Promise<JsAny?>
    fun close(): Unit
    fun error(error: JsAny): Unit
}

external class ConsumableTransformStream<T : JsAny, R : JsAny>(
    override val readable: ReadableStream<Consumable<R>>,
    override val writable: WritableStream<Consumable<T>>
) : TransformStream<Consumable<T>, Consumable<R>> {
    constructor(transformer: ConsumableTransformStreamTransformer<T, R>)
}

external interface ConsumableTransformStreamTransformer<T : JsAny, R : JsAny>: JsAny {
    fun transform(chunk: Consumable<T>, controller: TransformStreamDefaultController<Consumable<R>>): Promise<JsAny?>
    fun flush(controller: TransformStreamDefaultController<Consumable<R>>): Promise<JsAny?>?
    fun start(controller: TransformStreamDefaultController<Consumable<R>>): Promise<JsAny?>?
}

// Struct library classes
external class StructDeserializeStream<T : JsAny>(
    override val readable: ReadableStream<T>,
    override val writable: WritableStream<Uint8Array>
) : TransformStream<Uint8Array, T> {
    constructor(struct: StructDefinition<T>)
}

external class StructSerializeStream<T : JsAny>(
    override val readable: ReadableStream<Uint8Array>,
    override val writable: WritableStream<T>
) : TransformStream<T, Uint8Array> {
    constructor(struct: StructDefinition<T>)
}

external interface StructDefinition<T : JsAny>: JsAny {
    val size: JsNumber
    fun deserialize(buffer: Uint8Array, offset: JsNumber): T
    fun serialize(value: T, buffer: Uint8Array, offset: JsNumber): Unit
}

external class BufferCombiner {
    constructor(chunkSize: JsNumber)
    fun write(chunk: Uint8Array): Unit
    fun flush(): Uint8Array?
    fun reset(): Unit
}

external class DistributionStream(
    override val readable: ReadableStream<MaybeConsumable<Uint8Array>>,
    override val writable: WritableStream<MaybeConsumable<Uint8Array>>
) : TransformStream<MaybeConsumable<Uint8Array>, MaybeConsumable<Uint8Array>> {
    constructor(combiner: BufferCombiner)
}

external class SplitStringStream(
    override val readable: ReadableStream<JsString>,
    override val writable: WritableStream<Uint8Array>
) : TransformStream<Uint8Array, JsString> {
    constructor(delimiter: String)
}

external class ConcatStringStream(
    override val readable: ReadableStream<JsString>,
    override val writable: WritableStream<JsString>
) : TransformStream<JsString, JsString> {
    constructor()
}

external class TextDecoderStream(
    override val readable: ReadableStream<JsString>,
    override val writable: WritableStream<Uint8Array>
) : TransformStream<Uint8Array, JsString> {
    constructor(encoding: String? = definedExternally)
}

// Direct Sockets classes
external class AdbDaemonDirectSocketsDevice {
    val serial: String
    val name: String
    val opened: Boolean

    fun open(): Promise<JsAny?>
    fun close(): Promise<JsAny?>
    fun connect(options: AdbDaemonDirectSocketsDeviceOptions? = definedExternally): Promise<AdbTransport>
}

external interface AdbDaemonDirectSocketsDeviceOptions {
    val host: String?
    val port: JsNumber?
}

// Event library classes
external interface Disposable {
    fun dispose(): Unit
}

//external class AutoDisposable : Disposable {
//    protected fun addDisposable<T : Disposable>(disposable: T): T
//    override fun dispose(): Unit
//}

//external class DisposableList : AutoDisposable {
//    fun add<T : Disposable>(disposable: T): T
//}

external interface EventListener<TEvent : JsAny, TThis : JsAny, TArgs : JsAny, TResult : JsAny>: JsAny {
    fun invoke(thisArg: TThis, e: TEvent, vararg args: TArgs): TResult
}

external interface RemoveEventListener : Disposable {
    fun invoke(): Unit
}

external interface Event<TEvent : JsAny, TResult : JsAny> {
    fun invoke(listener: EventListener<TEvent, JsAny, JsAny, TResult>): RemoveEventListener
    fun <TThis : JsAny, TArgs : JsAny> invoke(
        listener: EventListener<TEvent, TThis, TArgs, TResult>,
        thisArg: TThis,
        vararg args: TArgs
    ): RemoveEventListener
}

open external class EventEmitter<TEvent : JsAny, TResult : JsAny> : Disposable {
    val event: Event<TEvent, TResult>
    fun fire(e: TEvent): Unit
    override fun dispose(): Unit
}

external class StickyEventEmitter<TEvent : JsAny, TResult : JsAny> : EventEmitter<TEvent, TResult>

// Stream-extra utility types
external interface Consumable<T : JsAny>: JsAny {
    fun tryConsume(consumer: (T) -> Promise<JsAny?>): Promise<JsAny?>
    fun tryConsumeSync(consumer: (T) -> Unit): Unit
}

external interface MaybeConsumable<T : JsAny>: JsAny {
    fun tryConsume(consumer: (T) -> Promise<JsAny?>): Promise<JsAny?>
    fun tryConsumeSync(consumer: (T) -> Unit): Unit
}

// Web APIs
external interface USB: JsAny {
    fun requestDevice(options: RequestDeviceOptions? = definedExternally): Promise<USBDevice>
    fun getDevices(): Promise<JsArray<USBDevice>>
    fun addEventListener(type: String, listener: (USBConnectionEvent) -> Unit): Unit
    fun removeEventListener(type: String, listener: (USBConnectionEvent) -> Unit): Unit
}

external interface USBDevice: JsAny {
    val productId: JsNumber
    val vendorId: JsNumber
    val productName: String
    val manufacturerName: String
    val serialNumber: String
    val opened: Boolean

    fun open(): Promise<JsAny?>
    fun close(): Promise<JsAny?>
    fun selectConfiguration(configurationValue: JsNumber): Promise<JsAny?>
    fun claimInterface(interfaceNumber: JsNumber): Promise<JsAny?>
    fun releaseInterface(interfaceNumber: JsNumber): Promise<JsAny?>
    fun selectAlternateInterface(interfaceNumber: JsNumber, alternateSetting: JsNumber): Promise<JsAny?>
    fun controlTransferIn(setup: USBControlTransferParameters, length: JsNumber): Promise<USBInTransferResult>
    fun controlTransferOut(setup: USBControlTransferParameters, data: Uint8Array? = definedExternally): Promise<USBOutTransferResult>
    fun transferIn(endpointNumber: JsNumber, length: JsNumber): Promise<USBInTransferResult>
    fun transferOut(endpointNumber: JsNumber, data: Uint8Array): Promise<USBOutTransferResult>
    fun isochronousTransferIn(endpointNumber: JsNumber, packetLengths: JsArray<JsNumber>): Promise<USBIsochronousInTransferResult>
    fun isochronousTransferOut(endpointNumber: JsNumber, data: Uint8Array, packetLengths: JsArray<JsNumber>): Promise<USBIsochronousOutTransferResult>
    fun reset(): Promise<JsAny?>
}

external interface USBDeviceFilter: JsAny  {
    val productId: JsNumber?
    val vendorId: JsNumber?
    val classCode: JsNumber?
    val subclassCode: JsNumber?
    val protocolCode: JsNumber?
    val serialNumber: String?
}

external interface USBConnectionEvent: JsAny  {
    val device: USBDevice
}

external interface USBControlTransferParameters: JsAny  {
    val requestType: String
    val recipient: String
    val request: JsNumber
    val value: JsNumber
    val index: JsNumber
}

external interface USBInTransferResult: JsAny {
    val data: Uint8Array?
    val status: String
}

external interface USBOutTransferResult: JsAny  {
    val bytesWritten: JsNumber
    val status: String
}

external interface USBIsochronousInTransferResult: JsAny  {
    val data: Uint8Array
    val packets: JsArray<USBPacketStatus>
}

external interface USBIsochronousOutTransferResult: JsAny  {
    val packets: JsArray<USBPacketStatus>
}

external interface USBPacketStatus: JsAny {
    val bytesWritten: JsNumber
    val status: String
}

external interface USBEndpoint {
    val endpointNumber: JsNumber
    val direction: String
    val type: String
    val packetSize: JsNumber
}


