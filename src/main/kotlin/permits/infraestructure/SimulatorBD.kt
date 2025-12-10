package com.carlos.permits.infraestructure

import com.carlos.permits.domain.IPermission
import com.carlos.permits.domain.Permission
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.delay
import kotlinx.coroutines.sync.Mutex
import kotlinx.coroutines.sync.withLock
import kotlinx.coroutines.withContext

class SimulatorBD : IPermission {
    private val permissions = mutableListOf<Permission>()
    private val mutex = Mutex()

    override suspend fun save(matricula: String, fechaInicio: String, fechaFin: String) = withContext(Dispatchers.IO) {
        delay(40)
        mutex.withLock {
            permissions.add(Permission(matricula, fechaInicio, fechaFin))
        }
    }

    override suspend fun findAll(): List<Permission> = withContext(Dispatchers.IO) {
        delay(20)
        mutex.withLock { permissions.toList() }
    }
}
