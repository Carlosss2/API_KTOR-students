package com.carlos.permits.infraestructure.controllers

import com.carlos.permits.application.GetPermissionUseCase
import io.ktor.server.application.ApplicationCall
import io.ktor.server.response.respond
import io.ktor.http.HttpStatusCode
import kotlinx.coroutines.withTimeoutOrNull

class GetPermissionController(private val useCase: GetPermissionUseCase) {

    suspend fun getAll(call: ApplicationCall) {
        try {
            // protegemos con timeout corto para evitar que una operación I/O bloquee indefinidamente.
            //
            val list = withTimeoutOrNull(5_000L) { // 5s
                useCase.execute()
            } ?: emptyList() //

            call.respond(list)
        } catch (e: Exception) {
            call.respond(status = HttpStatusCode.InternalServerError, mapOf("error" to e.message))
        }
    }
}
