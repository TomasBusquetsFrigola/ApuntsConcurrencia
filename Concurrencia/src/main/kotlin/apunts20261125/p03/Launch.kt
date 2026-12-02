package es.cicero.tomas.apunts20261125.p03

import es.cicero.tomas.common.Etiqueta
import es.cicero.tomas.common.log
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import kotlinx.coroutines.runBlocking
import kotlin.time.Duration.Companion.milliseconds

fun main(): Unit = runBlocking {
    log("Inici Launch", Etiqueta.PRINCIPAL)
    
    (1..10000).forEach {
        launch {
            log("Filla 1: començo (trigaré 1000 ms)", Etiqueta.FEINA)
            delay(1000.milliseconds)
            log("Filla 1: acabo", Etiqueta.FEINA)
        }
        launch {
            log("Filla 2: començo (trigaré 1000 ms)", Etiqueta.FEINA)
            delay(1000.milliseconds)
            log("Filla 2: acabo", Etiqueta.FEINA)
        }
    }
}