package es.cicero.tomas.apunts20261125.p03

import es.cicero.tomas.common.Etiqueta
import es.cicero.tomas.common.log
import kotlinx.coroutines.delay
import kotlinx.coroutines.joinAll
import kotlinx.coroutines.launch
import kotlinx.coroutines.runBlocking
import kotlin.time.Duration.Companion.milliseconds

fun main(): Unit = runBlocking {
    log("Inici", Etiqueta.PRINCIPAL)
    val jobs = (1..10000).map { i ->
        launch {
            log("Filla $i: començo (trigaré 1000 ms)", Etiqueta.FEINA)
            delay(1000.milliseconds)
            log("Filla $i: acabo", Etiqueta.FEINA)
        }
    }
    jobs.joinAll()
    log("Han acabat tots els jobs", Etiqueta.PRINCIPAL)
}