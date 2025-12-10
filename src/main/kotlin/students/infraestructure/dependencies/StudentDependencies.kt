package com.carlos.students.infraestructure.dependencies

import com.carlos.students.application.CreateStudentUseCase
import com.carlos.students.application.GetStudentsUseCase
import com.carlos.students.application.GetStudentByMatriculaUseCase
import com.carlos.students.SimulatorBD
import com.carlos.students.infraestructure.controllers.CreateStudentController
import com.carlos.students.infraestructure.controllers.GetStudentController
import com.carlos.students.infraestructure.controllers.GetStudentByMatriculaController


object StudentDependencies {
    // Repositorio "global" que simula la BD
    private val studentRepo = SimulatorBD()

    // Use cases
    private val createUseCase = CreateStudentUseCase(studentRepo)
    private val getAllUseCase = GetStudentsUseCase(studentRepo)
    private val getByMatriculaUseCase = GetStudentByMatriculaUseCase(studentRepo)

    // Controllers
    private val createController = CreateStudentController(createUseCase)
    private val getAllController = GetStudentController(getAllUseCase)
    private val getByMatriculaController = GetStudentByMatriculaController(getByMatriculaUseCase)

    // Getters públicos
    fun GetCreateStudentController(): CreateStudentController = createController
    fun GetGetAllStudentController(): GetStudentController = getAllController
    fun GetGetByMatriculaStudentController(): GetStudentByMatriculaController = getByMatriculaController

}
