package es.cicero.tomas.apunts20261209.p7

import es.cicero.tomas.common.Etiqueta
import es.cicero.tomas.common.log
import kotlinx.coroutines.GlobalScope
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import kotlinx.coroutines.runBlocking
import kotlin.time.Duration.Companion.milliseconds

fun main() {
    runBlocking {
        GlobalScope.launch {
            log("GlobalScope: Començo", Etiqueta.FEINA)
            delay(1000.milliseconds)
            log("GlobalScope: Acabo", Etiqueta.FEINA)
        }
        delay(100.milliseconds)
        log("RunBlocking acaba", Etiqueta.PRINCIPAL)
    }
    log("Programa acaba", Etiqueta.PRINCIPAL)
}