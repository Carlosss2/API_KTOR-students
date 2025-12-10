package com.carlos.students.domain

import kotlinx.serialization.Serializable

@Serializable
data class Student(
    val name: String,
    val firstname: String,
    val matricula: String,
    val id: String = java.util.UUID.randomUUID().toString()
)
