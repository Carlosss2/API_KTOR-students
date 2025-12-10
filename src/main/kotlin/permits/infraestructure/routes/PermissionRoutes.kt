package com.carlos.permits.infraestructure.routes

import com.carlos.permits.infraestructure.dependencies.PermissionDependencies
import io.ktor.server.application.*
import io.ktor.server.routing.*

fun Application.configurePermissionRoutes() {
    val createController = PermissionDependencies.GetCreatePermissionController()
    val getAllController = PermissionDependencies.GetGetAllPermissionController()

    routing {
        route("/permissions") {
            post {
                createController.create(call)
            }
            get {
                getAllController.getAll(call)
            }
        }
    }
}
