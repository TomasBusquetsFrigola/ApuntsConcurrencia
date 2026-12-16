package es.cicero.tomas.apunts20261209.p8

import es.cicero.tomas.common.Etiqueta
import es.cicero.tomas.common.log
import kotlinx.coroutines.CoroutineExceptionHandler
import kotlinx.coroutines.CoroutineName
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.Job
import kotlinx.coroutines.launch
import kotlinx.coroutines.runBlocking
import kotlin.coroutines.ContinuationInterceptor
import kotlin.coroutines.CoroutineContext

fun main(): Unit = runBlocking {
    val gestor = CoroutineExceptionHandler { context, throwable ->
        log("Error no capturat: ${throwable.message}", Etiqueta.ERROR)
    }
    
    val context: CoroutineContext = Dispatchers.Default + CoroutineName("Descarrega opcions") + gestor
    
    log("Nom: ${context[CoroutineName]?.name}", Etiqueta.RESULTAT)
    log("Dispatcher: ${context[ContinuationInterceptor]}", Etiqueta.RESULTAT)
    log("Job: ${context[Job]}", Etiqueta.RESULTAT)
    
    launch (context = context) {
        log("Dins del launch ->" +
                "\tNom: ${context[CoroutineName]?.name}" +
                "\tJob: ${context[Job]}",
            Etiqueta.FEINA)
    }.join()
}