package dev.victorlpgazolli.devicetoolchain

// Web APIs para SharedWorker
external interface SharedWorker: JsAny {
    val port: MessagePort
    fun terminate(): Unit
}

external interface MessagePort: JsAny {
    fun postMessage(message: JsAny): Unit
    fun start(): Unit
    fun close(): Unit
    var onmessage: ((MessageEvent) -> Unit)?
    var onerror: ((ErrorEvent) -> Unit)?
}

external interface MessageEvent: JsAny {
    val data: JsAny
    val origin: JsString
    val source: JsAny?
    val ports: JsArray<MessagePort>
}

external interface ErrorEvent: JsAny {
    val message: JsString
    val filename: JsString
    val lineno: JsNumber
    val colno: JsNumber
    val error: JsAny?
}

// Função principal para criar e testar SharedWorker
fun setupSharedWorker() {
    console.log(
        "Iniciando SharedWorker com Kotlin/Wasm...".toJsString()
    )

    try {
        // Criar SharedWorker
        val worker = createSharedWorker()

        // Configurar listeners
        setupWorkerListeners(worker)

        setCurrentSharedWorker(worker)
//        // Enviar mensagem de teste
//        sendTestMessage(worker)

    } catch (e: Throwable) {
        console.error(("Erro ao criar SharedWorker: " + e.message).toJsString())
    }
}


fun createSharedWorker(): SharedWorker {
    val workerScript = """
        self.onconnect = function(e) {
            const port = e.ports[0];
            
            port.onmessage = function(event) {
                console.log('SharedWorker recebeu mensagem:', event.data);
                
                const response = processMessage(event.data);
                
                port.postMessage({
                    type: 'response',
                    originalMessage: event.data,
                    result: response,
                    timestamp: Date.now()
                });
            };
            
            port.start();
        };
        
        function processMessage(data) {
            if (data.type === 'test') {
                return {
                    status: 'success',
                    message: 'Mensagem processada com sucesso!',
                    processedData: data.payload
                };
            } else if (data.type === 'calculation') {
                return {
                    status: 'success',
                    result: data.a + data.b,
                    operation: 'addition'
                };
            } else {
                return {
                    status: 'error',
                    message: 'Tipo de mensagem não reconhecido'
                };
            }
        }
    """.trimIndent()

    val blob = createBlob(workerScript)
    val workerUrl = createObjectURL(blob)

    return getWorker(workerUrl)
}

fun getWorker(url: String): SharedWorker = js("new SharedWorker(url)")

fun createBlob(content: String): JsAny = js("new Blob([content], { type: 'application/javascript' })")

fun createObjectURL(blob: JsAny): String = js("URL.createObjectURL(blob)")

fun setCurrentSharedWorker(worker: SharedWorker): Unit = js("window.currentSharedWorker = worker")



fun setupWorkerListeners(worker: SharedWorker) {
    worker.port.onmessage = { event ->
        console.log(
            ("Resposta recebida do SharedWorker:" + event.data).toJsString()
        )

        val response = event.data as ResponseData
        when (response.type) {
            "response".toJsString() -> {
                console.log(
                    ("Status: " + response.status).toJsString()
                )
                console.log(("Mensagem: " + response.message).toJsString())
                console.log(("Resultado: " + response.result).toJsString())
                console.log(("Timestamp: " + response.timestamp).toJsString())
            }
        }
    }

    worker.port.onerror = { error ->
        console.error(("Erro no SharedWorker:" + error.message).toJsString())
    }

    worker.port.start()
}


external interface ResponseData: JsAny {
    val type: JsString
    val status: JsString?
    val message: JsString?
    val result: JsAny?
    val timestamp: JsNumber?
}
