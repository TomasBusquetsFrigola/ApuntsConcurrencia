package es.cicero.tomas.apunts20261209.p8

import es.cicero.tomas.common.Etiqueta
import es.cicero.tomas.common.log
import kotlinx.coroutines.CoroutineName
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.Job
import kotlinx.coroutines.launch
import kotlinx.coroutines.runBlocking

fun main(): Unit = runBlocking (CoroutineName("Principal")) {
    val jobPare = coroutineContext[Job]
    log("Pare: nom = ${coroutineContext[CoroutineName]?.name}", Etiqueta.PRINCIPAL)
    
    launch {
        log("Filla 1: nom = ${coroutineContext[CoroutineName]?.name}", Etiqueta.FEINA)
        log("Filla 1: jobPare? = ${coroutineContext[Job]?.parent == jobPare}", Etiqueta.FEINA)
    }
    
    launch (Dispatchers.Default + CoroutineName("Segona filla")) {
        log("Filla 2: nom = ${coroutineContext[CoroutineName]?.name}", Etiqueta.FEINA)
        log("Filla 2: jobPare? = ${coroutineContext[Job]?.parent == jobPare}", Etiqueta.FEINA)
    }
}