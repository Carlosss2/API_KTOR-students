package com.carlos.students.infraestructure.routes

import com.carlos.students.infraestructure.dependencies.StudentDependencies
import io.ktor.server.application.*
import io.ktor.server.routing.*

fun Application.configureStudentRoutes() {
    val createController = StudentDependencies.GetCreateStudentController()
    val getAllController = StudentDependencies.GetGetAllStudentController()
    val getByMatriculaController = StudentDependencies.GetGetByMatriculaStudentController()


    routing {
        route("/students") {

            post {
                createController.create(call)
            }


            get {
                getAllController.getAll(call)
            }

            get("/{matricula}") {
                getByMatriculaController.getByMatricula(call)
            }

        }
    }
}

