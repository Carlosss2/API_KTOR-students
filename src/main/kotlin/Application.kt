package com.carlos

import com.carlos.permits.infraestructure.routes.configurePermissionRoutes
import com.carlos.students.infraestructure.routes.configureStudentRoutes
import io.ktor.server.application.*
import io.ktor.server.engine.*
import io.ktor.server.netty.*
import io.ktor.server.plugins.contentnegotiation.*
import io.ktor.serialization.kotlinx.json.*
import io.ktor.server.response.*
import io.ktor.server.routing.*

fun main() {
    embeddedServer(
        Netty,
        port = 8080,
        host = "0.0.0.0",
        module = Application::module
    ).start(wait = true)
}

fun Application.module() {
    // plugins
    install(ContentNegotiation) {
        json() // kotlinx.serialization
    }


    // rutas root y composición modular
    configureRouting()
    configurePermissionRoutes()
    configureStudentRoutes()
}


