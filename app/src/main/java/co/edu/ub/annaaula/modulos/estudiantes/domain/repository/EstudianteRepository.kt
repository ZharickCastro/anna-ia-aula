package co.edu.ub.annaaula.modulos.estudiantes.domain.repository

import co.edu.ub.annaaula.modulos.estudiantes.domain.model.Estudiante
import co.edu.ub.annaaula.modulos.estudiantes.domain.model.EstudianteInput

interface EstudianteRepository {
    suspend fun listar(filtros: Map<String, String> = emptyMap()): List<Estudiante>
    suspend fun obtener(id: Int): Estudiante
    suspend fun crear(estudiante: EstudianteInput): Estudiante
    suspend fun actualizar(id: Int, estudiante: EstudianteInput): Estudiante
    suspend fun eliminar(id: Int)
}
