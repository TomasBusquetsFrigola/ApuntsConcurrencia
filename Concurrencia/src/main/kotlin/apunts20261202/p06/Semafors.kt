package es.cicero.tomas.apunts2026122.p06

import es.cicero.tomas.common.Etiqueta
import es.cicero.tomas.common.log
import kotlinx.coroutines.delay
import kotlinx.coroutines.joinAll
import kotlinx.coroutines.launch
import kotlinx.coroutines.runBlocking
import kotlinx.coroutines.sync.Semaphore
import kotlinx.coroutines.sync.withPermit
import kotlin.time.Duration.Companion.milliseconds

private val fogons = Semaphore(3)

suspend fun cuinaPlat(id: Int) {
    log("El plat $id està esperant un fogó", Etiqueta.ESPERA)
    fogons.withPermit {
        log("El plat $id s'està cuinant. Hi ha ${fogons.availablePermits} fogons lliures", Etiqueta.FEINA)
        delay(2000.milliseconds)
    }
    log("Cuinat plat $id", Etiqueta.FEINA)
}

fun main(): Unit = runBlocking {
    log("Inici", Etiqueta.PRINCIPAL)
    (1..10).map {
        launch {
            cuinaPlat(it)
        }
    }.joinAll()
    log("FINAL", Etiqueta.PRINCIPAL)
}