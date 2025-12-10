package com.carlos.permits.infraestructure.dependencies

import com.carlos.permits.application.CreatePermissionUseCase
import com.carlos.permits.application.GetPermissionUseCase
import com.carlos.permits.infraestructure.SimulatorBD
import com.carlos.permits.infraestructure.controllers.CreatePermissionController
import com.carlos.permits.infraestructure.controllers.GetPermissionController

object PermissionDependencies {
    // repo "global" que simula la BD (similar a variable mySQL en tu ejemplo Go)
    private val permissionRepo = SimulatorBD()

    // use cases
    private val createUseCase = CreatePermissionUseCase(permissionRepo)
    private val getAllUseCase = GetPermissionUseCase(permissionRepo)

    // controllers (uno por use case)
    private val createController = CreatePermissionController(createUseCase)
    private val getAllController = GetPermissionController(getAllUseCase)

    // funciones públicas igual que en tu estilo Go: GetCreate... / GetGetAll...
    fun GetCreatePermissionController(): CreatePermissionController = createController
    fun GetGetAllPermissionController(): GetPermissionController = getAllController
}