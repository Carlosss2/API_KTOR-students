package com.carlos.permits.application

import com.carlos.permits.domain.IPermission
import com.carlos.permits.domain.Permission

class GetPermissionUseCase(private val repo: IPermission) {
    suspend fun execute(): List<Permission> {
        return repo.findAll()
    }
}
