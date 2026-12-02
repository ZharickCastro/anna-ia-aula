package co.edu.ub.annaaula.domain.repository

import co.edu.ub.annaaula.domain.model.Escuela
import co.edu.ub.annaaula.domain.model.EscuelaInput

/**
 * Contrato del repositorio de escuelas: QUÉ operaciones existen, sin decir CÓMO se hacen.
 * El dominio solo conoce esta interfaz; la implementación real (que llama al servidor)
 * está en data/repository/EscuelaRepositoryImpl.kt y Hilt la conecta en di/RepositoryModule.kt.
 */
interface EscuelaRepository {
    suspend fun listar(filtros: Map<String, String> = emptyMap()): List<Escuela>
    suspend fun obtener(id: Int): Escuela
    suspend fun crear(escuela: EscuelaInput): Escuela
    suspend fun actualizar(id: Int, escuela: EscuelaInput): Escuela
    suspend fun eliminar(id: Int)
}
