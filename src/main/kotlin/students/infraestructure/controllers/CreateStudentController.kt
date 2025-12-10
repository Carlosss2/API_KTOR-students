package com.carlos.students.infraestructure.controllers
import com.carlos.students.application.CreateStudentUseCase
import com.carlos.students.domain.Student
import io.ktor.server.application.ApplicationCall
import io.ktor.server.request.receive
import io.ktor.server.response.respond
import io.ktor.http.HttpStatusCode
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.coroutineScope
import kotlinx.coroutines.async
import kotlinx.coroutines.launch

class CreateStudentController(
    private val useCase: CreateStudentUseCase,
    private val appScope: CoroutineScope? = null
) {

    suspend fun create(call: ApplicationCall) {
        try {
            val dto = call.receive<Student>()

            // Operación principal: guardado
            coroutineScope {
                val saveDeferred = async {
                    useCase.execute(dto.name, dto.firstname, dto.matricula)
                }
                saveDeferred.await()
            }

            // Background job opcional (ej: enviar email de bienvenida)
            appScope?.launch {
                try {
                    println("Background job: estudiante ${dto.name} ${dto.firstname} registrado")
                    // Aquí podrías: enviar email, actualizar cache, etc.
                } catch (t: Throwable) {
                    System.err.println("Error en background job: ${t.message}")
                }
            }

            call.respond(
                status = HttpStatusCode.Created,
                mapOf("message" to "estudiante registrado")
            )

        } catch (e: IllegalArgumentException) {
            call.respond(
                status = HttpStatusCode.BadRequest,
                mapOf("error" to e.message)
            )
        } catch (e: Exception) {
            call.respond(
                status = HttpStatusCode.InternalServerError,
                mapOf("error" to e.message)
            )
        }
    }
}
