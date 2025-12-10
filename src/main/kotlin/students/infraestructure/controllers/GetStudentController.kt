package com.carlos.students.infraestructure.controllers

import com.carlos.students.application.GetStudentsUseCase
import io.ktor.server.application.ApplicationCall
import io.ktor.server.response.respond
import io.ktor.http.HttpStatusCode
import kotlinx.coroutines.withTimeoutOrNull

class GetStudentController(private val useCase: GetStudentsUseCase) {

    suspend fun getAll(call: ApplicationCall) {
        try {
            // Timeout de 5 segundos para evitar bloqueos indefinidos
            val list = withTimeoutOrNull(5_000L) {
                useCase.execute()
            } ?: emptyList()

            call.respond(list)
        } catch (e: Exception) {
            call.respond(
                status = HttpStatusCode.InternalServerError,
                mapOf("error" to e.message)
            )
        }
    }
}