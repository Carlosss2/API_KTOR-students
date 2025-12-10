package com.carlos.students.domain

interface IStudent {
    suspend fun save(name: String, firstname: String, matricula: String): Boolean
    suspend fun findAll(): List<Student>
    suspend fun findByMatricula(matricula: String): Student?
}
