package com.carlos.permits.application

import com.carlos.permits.domain.IPermission
import kotlinx.coroutines.async
import kotlinx.coroutines.coroutineScope

class CreatePermissionUseCase(private val repo: IPermission) {
    suspend fun execute(matricula: String, fechaInicio: String, fechaFin: String) {
        repo.save(matricula, fechaInicio, fechaFin)
    }
}