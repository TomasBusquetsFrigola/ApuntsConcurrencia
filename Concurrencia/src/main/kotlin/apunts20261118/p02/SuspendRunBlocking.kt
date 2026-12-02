package es.cicero.tomas.apunts20261118.p02

import es.cicero.tomas.common.Etiqueta
import es.cicero.tomas.common.log
import kotlinx.coroutines.delay
import kotlinx.coroutines.runBlocking
import kotlin.time.Duration.Companion.milliseconds

private suspend fun descarregaFitxer(url: String): String {
    log("Inici descàrrega de  $url", Etiqueta.FEINA)
    delay(1000.milliseconds)
    log("Final descàrrega de  $url", Etiqueta.FEINA)
    return "Contingut de $url"
}

private suspend fun descarrega2Fitxers(): List<String> {
    val primer = descarregaFitxer("google.com")
    val segon = descarregaFitxer("youtube.com")
    return listOf(primer, segon)
}

fun main() {
    log("Inici del programa", Etiqueta.PRINCIPAL)
    runBlocking{
        log("Dins del runBlocking", Etiqueta.PRINCIPAL)
        /*val list = */descarrega2Fitxers()
    }
    log("He sortit del runBlocking", Etiqueta.PRINCIPAL)
}