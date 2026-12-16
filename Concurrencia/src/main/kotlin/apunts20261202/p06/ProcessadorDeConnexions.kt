package es.cicero.tomas.apunts2026122.p06

import es.cicero.tomas.common.Etiqueta
import es.cicero.tomas.common.log
import kotlinx.coroutines.coroutineScope
import kotlinx.coroutines.joinAll
import kotlinx.coroutines.launch
import kotlinx.coroutines.runBlocking
import kotlinx.coroutines.sync.Mutex
import kotlinx.coroutines.sync.Semaphore
import kotlinx.coroutines.sync.withLock
import kotlinx.coroutines.sync.withPermit
import kotlin.random.Random

const val maxConcurrentConnection = 5

data class Deute(
    val idClient: Int,
    val import: Int
)

sealed class Resultat {
    data class Exit (val deute: Deute): Resultat()
    data class Error (val idError: Int, val motiu: String): Resultat()
}

private class ProcessadorDeConnexions {
    private val semafor: Semaphore = Semaphore(maxConcurrentConnection)
    private val mutex: Mutex = Mutex()
    private val resultats: MutableList<Deute> = mutableListOf()
    
    suspend fun processaClient(id: Int) {
        log("Iniciant processat del deute del client $id")
        var import = semafor.withPermit {
            consultaDeute(id)
        }
        when (import) {
            is Resultat.Error -> {
                log("Error ${import.idError}: ${import.motiu}", Etiqueta.ERROR)
            }
            is Resultat.Exit -> {
                log("Client $id processat correctament", Etiqueta.FEINA)
                mutex.withLock {
                    resultats.add(import.deute)
                }
                log("Afegit deute: ${import.deute}", Etiqueta.FEINA)
            }
        }
    }
    
    private fun consultaDeute(id: Int): Resultat {
        if (Random.nextBoolean()) {
            return Resultat.Exit(Deute(id, Random.nextInt(0,1000)))
        } else {
            return Resultat.Error(404, "Ha sortit false")
        }
    }
    
    suspend fun processaLotClients(ids: List<Int>): List<Deute> {
        log("Iniciant processat de deutes de clients", Etiqueta.PRINCIPAL)
        mutex.withLock {
            resultats.clear()
        }
        coroutineScope {
            ids.map { id ->
                launch {
                    processaClient(id)
                }
            }.joinAll()
        }
        log("Acabat de processar de deutes de clients", Etiqueta.PRINCIPAL)
        return mutex.withLock {
            resultats.toList()
        }
    }
}

fun main(): Unit = runBlocking {
    val ids = listOf(0,1,2,3,4,5,6,7,8,9,10,11,12,13,14,15,16,17,18,19,20)
    val processador = ProcessadorDeConnexions()
    processador.processaLotClients(ids)
}