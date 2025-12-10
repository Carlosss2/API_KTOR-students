package com.carlos.students.application

import com.carlos.students.domain.IStudent
import com.carlos.students.domain.Student

class GetStudentByMatriculaUseCase(private val repo: IStudent) {
    suspend fun execute(matricula: String): Student? {
        return repo.findByMatricula(matricula)
    }
}