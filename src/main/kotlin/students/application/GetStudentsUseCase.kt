package com.carlos.students.application

import com.carlos.students.domain.IStudent
import com.carlos.students.domain.Student

class GetStudentsUseCase(private val repo: IStudent) {
    suspend fun execute(): List<Student> {
        return repo.findAll()
    }
}