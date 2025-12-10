package com.carlos.permits.domain

interface IPermission {
    suspend fun save(matriculaStudent: String, startDate: String, endDate: String): Boolean
    suspend fun findAll(): List<Permission>
}
