package es.cicero.tomas.apunts20261125.p04

import es.cicero.tomas.common.Etiqueta
import es.cicero.tomas.common.log
import kotlinx.coroutines.Deferred
import kotlinx.coroutines.async
import kotlinx.coroutines.delay
import kotlinx.coroutines.runBlocking
import kotlin.time.Duration.Companion.milliseconds

private suspend fun calculaPreu(): Int {
    for (i in 1..5) {
        log("Calculant preu ${i * 20}%", Etiqueta.FEINA)
        delay(200.milliseconds)
    }
    return 10
}

private suspend fun calculaStock(): Int {
    for (i in 1..10) {
        log("Calculant stock ${i * 10}%", Etiqueta.FEINA)
        delay(100.milliseconds)
    }
    return 20
}

fun main(): Unit = runBlocking {
    log("Inici", Etiqueta.PRINCIPAL)
    
    val preu: Deferred<Int> = async { calculaPreu() }
    val stock: Deferred<Int> = async { calculaStock() }
    //També, però no es pot fer
    val preuDirecte: Int = async { calculaPreu() }.await()
    log("Càlculs llençats", Etiqueta.PRINCIPAL)
//    val preuFinal = preu.await()
//    val estocFinal = stock.await()
//    val resultat = preuFinal * estocFinal
    val resultat = preu.await() * stock.await()
    log("Resultat final: $resultat", Etiqueta.PRINCIPAL)
}