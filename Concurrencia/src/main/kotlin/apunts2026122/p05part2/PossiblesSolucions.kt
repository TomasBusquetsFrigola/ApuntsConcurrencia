package es.cicero.tomas.apunts2026122.p05part2

import es.cicero.tomas.common.Etiqueta
import es.cicero.tomas.common.log
import kotlinx.coroutines.runBlocking
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.joinAll
import kotlinx.coroutines.launch
import kotlinx.coroutines.sync.Mutex
import kotlinx.coroutines.sync.withLock
import kotlinx.coroutines.withContext
import java.util.concurrent.atomic.AtomicInteger

private const val NUMERO_COROUTINES = 100
private const val NUMERO_ITERACIONS = 10_000



fun main(): Unit = runBlocking {
    suspend fun executaCoroutines(
        nom: String,
        funcio: suspend () -> Unit,
        resultat: () -> Int
    ) {
        val coroutines = (1..NUMERO_COROUTINES).map {
            launch(Dispatchers.Default) {
                for (i in 1..NUMERO_ITERACIONS) {
                    funcio()
                }
            }
        }
        coroutines.joinAll()
        
        log("$nom ha acabat amb el resultat: ${resultat()}", Etiqueta.RESULTAT)
    }
    //region: AtomicInteger
    val atomic = AtomicInteger(0)
    executaCoroutines(
        "Atomic Integer",
        {atomic.incrementAndGet()},
        {atomic.get()}
    )
    //endregion
    //region: Synchronized de Java
    var sincronitzat = 0
    executaCoroutines(
        "Synchronized",
        {
            synchronized(this) {
                sincronitzat++
            }
        },
        {sincronitzat}
    )
    //endregion
    //region: Mutex de Kotlin
    var ambMutex = 0
    val mutex = Mutex()
    executaCoroutines(
        nom = "Mutex",
        funcio = {
            mutex.withLock {
                ambMutex++
            }
        },
        resultat = {
            ambMutex
        }
    )
    //endregion
    //region: Confinament
    var confinat = 0
    val filUnic = Dispatchers.Default.limitedParallelism(1)
    executaCoroutines(
        nom = "Confinament",
        funcio = {
            withContext(filUnic) {
                confinat++
            }
        },
        resultat = { confinat }
    )
    //endregion
    log("FINAL", Etiqueta.ESPERA)
}
