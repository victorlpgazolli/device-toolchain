package dev.victorlpgazolli.devicetoolchain

import androidx.compose.ui.ExperimentalComposeUiApi
import androidx.compose.ui.window.ComposeViewport
import kotlinx.browser.document
import kotlinx.coroutines.MainScope
import kotlinx.coroutines.launch
import kotlin.coroutines.resume
import kotlin.coroutines.resumeWithException


suspend fun <T: JsAny> kotlin.js.Promise<T>.awaitK(): T = kotlinx.coroutines.suspendCancellableCoroutine { cont ->
    then(
        { res ->
            cont.resume(res)
            res
        },
        { err ->
            cont.resumeWithException(err as Throwable)
            err
        }
    )
}

@OptIn(ExperimentalComposeUiApi::class)
fun main() {
    setupSharedWorker()

    val entrypoint = Entrypoint()
    ComposeViewport(document.body!!) {
        entrypoint.Content()
    }
}