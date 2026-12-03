package co.edu.ub.annaaula.domain.repository

import co.edu.ub.annaaula.domain.model.Docente
import co.edu.ub.annaaula.domain.model.DocenteInput

/**
 * Contrato del repositorio de docentes: QUÉ operaciones existen, sin decir CÓMO se hacen.
 * El dominio solo conoce esta interfaz; la implementación real (que llama al servidor)
 * está en data/repository/DocenteRepositoryImpl.kt y Hilt la conecta en di/RepositoryModule.kt.
 */
interface DocenteRepository {
    suspend fun listar(filtros: Map<String, String> = emptyMap()): List<Docente>
    suspend fun obtener(id: Int): Docente
    suspend fun crear(docente: DocenteInput): Docente
    suspend fun actualizar(id: Int, docente: DocenteInput): Docente
    suspend fun eliminar(id: Int)
}
