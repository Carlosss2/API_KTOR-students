package com.carlos.students.application

import com.carlos.students.domain.IStudent

class CreateStudentUseCase(private val repo: IStudent) {
    suspend fun execute(name: String, firstname: String, matricula: String) {

        repo.save(name, firstname, matricula)
    }
}