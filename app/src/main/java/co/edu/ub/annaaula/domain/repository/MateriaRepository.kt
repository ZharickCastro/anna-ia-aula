package co.edu.ub.annaaula.domain.repository

import co.edu.ub.annaaula.domain.model.Materia
import co.edu.ub.annaaula.domain.model.MateriaInput

/**
 * Contrato del repositorio de materias: QUÉ operaciones existen, sin decir CÓMO se hacen.
 * El dominio solo conoce esta interfaz; la implementación real (que llama al servidor)
 * está en data/repository/MateriaRepositoryImpl.kt y Hilt la conecta en di/RepositoryModule.kt.
 */
interface MateriaRepository {
    suspend fun listar(filtros: Map<String, String> = emptyMap()): List<Materia>
    suspend fun obtener(id: Int): Materia
    suspend fun crear(materia: MateriaInput): Materia
    suspend fun actualizar(id: Int, materia: MateriaInput): Materia
    suspend fun eliminar(id: Int)
}
