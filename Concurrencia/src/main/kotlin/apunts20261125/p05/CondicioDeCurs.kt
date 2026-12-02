package es.cicero.tomas.apunts20261125.p05

import es.cicero.tomas.common.Etiqueta
import es.cicero.tomas.common.log
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.joinAll
import kotlinx.coroutines.launch
import kotlinx.coroutines.runBlocking

var comptador = 0

fun main(): Unit = runBlocking {
    (1..5).forEach {
        val corrutines = (1..10_000).map {
            launch (Dispatchers.Default) {
                for (i in 1..10_000) {
                    comptador++
                }
            }
        }
        corrutines.joinAll()
        log("Acabat $comptador", Etiqueta.FEINA)
        comptador = 0
    }
}