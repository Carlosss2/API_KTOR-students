package com.carlos.students


import com.carlos.students.domain.IStudent
import com.carlos.students.domain.Student
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.delay
import kotlinx.coroutines.sync.Mutex
import kotlinx.coroutines.sync.withLock
import kotlinx.coroutines.withContext

/**
 * Simulador de base de datos para Students
 * Usa Dispatchers.IO para operaciones I/O
 * Usa Mutex para proteger acceso concurrente
 */
class SimulatorBD : IStudent {
    private val students = mutableListOf<Student>()
    private val mutex = Mutex()

    override suspend fun save(name: String, firstname: String, matricula: String): Boolean =
        withContext(Dispatchers.IO) {
            delay(40) // Simula latencia de BD
            mutex.withLock {
                students.add(Student(name, firstname, matricula))
                true
            }
        }

    override suspend fun findAll(): List<Student> = withContext(Dispatchers.IO) {
        delay(20) // Simula latencia de BD
        mutex.withLock {
            students.toList() // Copia inmutable
        }
    }

    override suspend fun findByMatricula(matricula: String): Student? =
        withContext(Dispatchers.IO) {
            delay(25) // Simula query específica
            mutex.withLock {
                students.find { it.matricula == matricula }
            }
        }
}