package es.cicero.tomas.apunts20261209.p7

import es.cicero.tomas.common.Etiqueta
import es.cicero.tomas.common.log
import kotlinx.coroutines.coroutineScope
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import kotlinx.coroutines.runBlocking
import kotlin.time.Duration.Companion.milliseconds

fun main() {
    runBlocking {
        log("1. RunBlocking obre un àmbit: A", Etiqueta.PRINCIPAL)
        launch {
            delay(10000.milliseconds)
            log("4. Filla de RunBlocking ha acabat", Etiqueta.FEINA)
        }
        coroutineScope {
            log("2. Obre un altre àmbit: B", Etiqueta.PRINCIPAL)
            launch {
                delay(20000.milliseconds)
                log("5. Filla de B ha acabat", Etiqueta.FEINA)
            }
            log("3. S'ha llençat la segona corrutina filla", Etiqueta.FEINA)
        }
        log("6. B ha acabat la segona corrutina filla", Etiqueta.PRINCIPAL)
    }
    log("7. RunBlocking ha acabat", Etiqueta.PRINCIPAL)
}