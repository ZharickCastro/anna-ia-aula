package co.edu.ub.annaaula.domain.repository

import co.edu.ub.annaaula.domain.model.Estudiante
import co.edu.ub.annaaula.domain.model.EstudianteInput

interface EstudianteRepository {
    suspend fun listar(filtros: Map<String, String> = emptyMap()): List<Estudiante>
    suspend fun obtener(id: Int): Estudiante
    suspend fun crear(estudiante: EstudianteInput): Estudiante
    suspend fun actualizar(id: Int, estudiante: EstudianteInput): Estudiante
    suspend fun eliminar(id: Int)
}
