package com.carlos.students.infraestructure.controllers
import com.carlos.students.application.GetStudentByMatriculaUseCase
import io.ktor.server.application.ApplicationCall
import io.ktor.server.response.respond
import io.ktor.http.HttpStatusCode
import kotlinx.coroutines.withTimeoutOrNull

class GetStudentByMatriculaController(private val useCase: GetStudentByMatriculaUseCase) {

    suspend fun getByMatricula(call: ApplicationCall) {
        try {
            val matricula = call.parameters["matricula"]
                ?: return call.respond(
                    status = HttpStatusCode.BadRequest,
                    mapOf("error" to "matrícula requerida")
                )

            val student = withTimeoutOrNull(5_000L) {
                useCase.execute(matricula)
            }

            if (student != null) {
                call.respond(student)
            } else {
                call.respond(
                    status = HttpStatusCode.NotFound,
                    mapOf("error" to "estudiante no encontrado")
                )
            }
        } catch (e: Exception) {
            call.respond(
                status = HttpStatusCode.InternalServerError,
                mapOf("error" to e.message)
            )
        }
    }
}
