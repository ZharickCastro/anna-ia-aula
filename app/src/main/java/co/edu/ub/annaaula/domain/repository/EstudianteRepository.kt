package co.edu.ub.annaaula.domain.repository

import co.edu.ub.annaaula.domain.model.Estudiante
import co.edu.ub.annaaula.domain.model.EstudianteInput

/**
 * Contrato del repositorio de estudiantes: QUÉ operaciones existen, sin decir CÓMO se hacen.
 * El dominio solo conoce esta interfaz; la implementación real (que llama al servidor)
 * está en data/repository/EstudianteRepositoryImpl.kt y Hilt la conecta en di/RepositoryModule.kt.
 */
interface EstudianteRepository {
    suspend fun listar(filtros: Map<String, String> = emptyMap()): List<Estudiante>
    suspend fun obtener(id: Int): Estudiante
    suspend fun crear(estudiante: EstudianteInput): Estudiante
    suspend fun actualizar(id: Int, estudiante: EstudianteInput): Estudiante
    suspend fun eliminar(id: Int)
}
