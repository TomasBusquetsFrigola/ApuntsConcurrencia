package es.cicero.tomas.apunts20261209.p7

import es.cicero.tomas.common.Etiqueta
import es.cicero.tomas.common.log
import kotlinx.coroutines.coroutineScope
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import kotlinx.coroutines.runBlocking
import kotlin.time.Duration.Companion.milliseconds

private fun main(): Unit = runBlocking {
    try {
        carregaPantalla()
    } catch (e: IllegalStateException) {
        log("main ha rebut un error: ${e.message}", Etiqueta.PRINCIPAL)
    }
    log("Programa acabat", Etiqueta.PRINCIPAL)
}

private suspend fun carregaPantalla() {
    coroutineScope {
        launch {
            delay(300.milliseconds)
            log("A: Falla", Etiqueta.ERROR)
            throw IllegalStateException("El servidor no respon")
        }
        launch {
            try {
                delay(1000.milliseconds)
                log("B: He acabat la càrrega", Etiqueta.FEINA)
            } finally {
                log("M'han cancel·lat", Etiqueta.CANCELLACIO)
            }
        }
    }
}