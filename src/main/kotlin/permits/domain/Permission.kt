package com.carlos.permits.domain

import kotlinx.serialization.Serializable

@Serializable
data class Permission(
    val matriculaStudent: String,
    val startDate: String,
    val endDate: String,
    val id: String = java.util.UUID.randomUUID().toString()
)