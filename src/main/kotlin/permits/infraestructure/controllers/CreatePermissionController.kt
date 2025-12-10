package com.carlos.permits.infraestructure.controllers

import com.carlos.permits.application.CreatePermissionUseCase
import com.carlos.permits.domain.Permission
import io.ktor.server.application.ApplicationCall
import io.ktor.server.request.receive
import io.ktor.server.response.respond
import io.ktor.http.HttpStatusCode
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.coroutineScope
import kotlinx.coroutines.async
import kotlinx.coroutines.launch
import kotlinx.coroutines.delay

class CreatePermissionController(
    private val useCase: CreatePermissionUseCase,
    private val appScope: CoroutineScope? = null
) {

    suspend fun create(call: ApplicationCall) {
        try {
            val dto = call.receive<Permission>()
            coroutineScope {
                // Validación: Verificar que la matrícula existe simula consulta a BD de estudiantes
                val validacionMatriculaJob = async {
                    delay(30) // Simula llamada a servicio externo
                    validarMatricula(dto.matriculaStudent)
                }

                // Validación 2: verificar que no haya conflicto de fechas simula query a BD
                val validacionFechasJob = async {
                    delay(25) // Simula query a base de datos
                    validarFechas(dto.startDate, dto.endDate)
                }

                // operacion de guardado
                val saveJob = async {
                    // Esperamos que las validaciones terminen primero
                    val matriculaValida = validacionMatriculaJob.await()
                    val fechasValidas = validacionFechasJob.await()

                    if (!matriculaValida) {
                        throw IllegalArgumentException("Matrícula no válida o no existe")
                    }

                    if (!fechasValidas) {
                        throw IllegalArgumentException("Las fechas tienen conflictos con permisos existentes")
                    }

                    //
                    useCase.execute(dto.matriculaStudent, dto.startDate, dto.endDate)
                }

                // Esperamos que el guardado termine que a su vez espero las validaciones
                saveJob.await()
            }
            // Background job
            appScope?.launch {
                try {
                    println("Background job: permiso creado para ${dto.matriculaStudent}")
                } catch (t: Throwable) {
                    System.err.println("Error en background job: ${t.message}")
                }
            }

            call.respond(status = HttpStatusCode.Created, mapOf("message" to "permiso registrado"))

        } catch (e: IllegalArgumentException) {
            call.respond(status = HttpStatusCode.BadRequest, mapOf("error" to e.message))
        } catch (e: Exception) {
            call.respond(status = HttpStatusCode.InternalServerError, mapOf("error" to e.message))
        }
    }

    // Función auxiliar simula validación de matrícula
    private suspend fun validarMatricula(matricula: String): Boolean {
        // Aquí se simula una llamada a otro servicio o BD
        delay(30) // Simula latencia
        return matricula.isNotEmpty() && matricula.startsWith("A")
    }

    // Función auxiliar simula validación de fechas
    private suspend fun validarFechas(startDate: String, endDate: String): Boolean {
        // Aquí simulas una query para verificar conflictos
        delay(25) // Simula latencia
        return startDate < endDate // Validación simple
    }
}