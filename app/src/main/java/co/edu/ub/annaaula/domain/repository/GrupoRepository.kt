package co.edu.ub.annaaula.domain.repository

import co.edu.ub.annaaula.domain.model.Grupo
import co.edu.ub.annaaula.domain.model.GrupoInput

/**
 * Contrato del repositorio de grupos: QUÉ operaciones existen, sin decir CÓMO se hacen.
 * El dominio solo conoce esta interfaz; la implementación real (que llama al servidor)
 * está en data/repository/GrupoRepositoryImpl.kt y Hilt la conecta en di/RepositoryModule.kt.
 */
interface GrupoRepository {
    suspend fun listar(filtros: Map<String, String> = emptyMap()): List<Grupo>
    suspend fun obtener(id: Int): Grupo
    suspend fun crear(grupo: GrupoInput): Grupo
    suspend fun actualizar(id: Int, grupo: GrupoInput): Grupo
    suspend fun eliminar(id: Int)
}
