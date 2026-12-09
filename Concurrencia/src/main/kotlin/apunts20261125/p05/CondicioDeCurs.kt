package es.cicero.tomas.apunts20261125.p05

import es.cicero.tomas.common.Etiqueta
import es.cicero.tomas.common.log
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.joinAll
import kotlinx.coroutines.launch
import kotlinx.coroutines.runBlocking
import java.util.concurrent.atomic.AtomicInteger

var comptadorInsegur = 0
var comptadorSegur = AtomicInteger(0)

fun main(): Unit = runBlocking {
    (1..5).forEach {
        comptadorSegur.set(0)
        val corrutines = (1..10_000).map {
            launch (Dispatchers.Default) {
                for (i in 1..10_000) {
                    comptadorSegur.incrementAndGet()
                    comptadorInsegur++
                }
            }
        }
        corrutines.joinAll()
        log("Acabat $comptadorInsegur", Etiqueta.FEINA)
        log("Acabat $comptadorSegur", Etiqueta.FEINA)
        comptadorInsegur = 0
    }
}