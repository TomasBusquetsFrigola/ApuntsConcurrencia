package es.cicero.tomas.apunts20261125.p03

import es.cicero.tomas.common.Etiqueta
import es.cicero.tomas.common.log
import kotlinx.coroutines.CoroutineStart
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import kotlinx.coroutines.runBlocking
import kotlin.time.Duration.Companion.milliseconds

fun main(): Unit = runBlocking {
    log("Inici Launch", Etiqueta.PRINCIPAL)
    
    val job1: Job = launch {
        log("Filla 1: començo (trigaré 1000 ms)", Etiqueta.FEINA)
        delay(1000.milliseconds)
        log("Filla 1: acabo", Etiqueta.FEINA)
    }
    val job2: Job = launch (start = CoroutineStart.LAZY) {
        log("Filla 2: començo (trigaré 1000 ms)", Etiqueta.FEINA)
        delay(5000.milliseconds)
        log("Filla 2: acabo", Etiqueta.FEINA)
    }
    log("Inici del job2", Etiqueta.FEINA)
    job2.start()
    log("Espero primer al job2", Etiqueta.ESPERA)
    job2.join()
    log("El job2 ha acabat i espero al job1", Etiqueta.ESPERA)
    job1.join()
    log("Ja han acabat tots", Etiqueta.PRINCIPAL)
}