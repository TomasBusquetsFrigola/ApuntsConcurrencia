package es.cicero.tomas.apunts20261209.p7

import es.cicero.tomas.common.Etiqueta
import es.cicero.tomas.common.log
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import kotlinx.coroutines.runBlocking
import kotlin.time.Duration.Companion.milliseconds

fun main(): Unit = runBlocking {
    val pare = launch {
        launch {
            try {
                delay(1000.milliseconds)
                log("Filla 1: Acabada", Etiqueta.FEINA)
            } finally {
                log("Filla 1: Candel·lada", Etiqueta.CANCELLACIO)
            }
        }
        launch {
            try {
                delay(1000.milliseconds)
                log("Filla 2: Acabada", Etiqueta.FEINA)
            } finally {
                log("Filla 2: Candel·lada", Etiqueta.CANCELLACIO)
            }
        }
    }
    delay(300.milliseconds)
    pare.cancel()
    pare.join()
    log("Programa finalitzat", Etiqueta.PRINCIPAL)
}