package es.cicero.tomas.apunts20261125.p04

import es.cicero.tomas.common.Etiqueta
import es.cicero.tomas.common.log
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.async
import kotlinx.coroutines.runBlocking

private suspend fun feinaCPU(nom: String): Long {
    log("Començo feina amb CPU $nom", Etiqueta.FEINA)
    var suma = 0L
    for (i in 1..1500_000_000) {
        suma += i % 7
    }
    log("Finalitzo feina de CPU $nom, resultat $suma", Etiqueta.FEINA)
    return suma
}
fun main(): Unit = runBlocking {
    log("Inici", Etiqueta.PRINCIPAL)
    
    val resultat1 = async (Dispatchers.Default) { feinaCPU("Filla 1") }
    val resultat2 = async (Dispatchers.Default) { feinaCPU("Filla 2") }
    
    val total1 = resultat1.await() + resultat2.await()
    
    val resultat3 = async { feinaCPU("Filla 1") }
    val resultat4 = async { feinaCPU("Filla 2") }
    
    val total2 = resultat1.await() + resultat2.await()
    
    log("Ja han acabat", Etiqueta.RESULTAT)
    
    /**
     * Dispatchers importants:
     *      MAIN: tracta les interfícies d'usuari i interfícies gràfiques
     *      IO: per processos d'espera
     *      Default: per la resta d'operacions.
     */
}