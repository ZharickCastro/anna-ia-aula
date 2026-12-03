package co.edu.ub.annaaula.domain.repository

import co.edu.ub.annaaula.domain.model.Consulta
import co.edu.ub.annaaula.domain.model.ConsultaInput

/**
 * Contrato del repositorio de consultas: QUÉ operaciones existen, sin decir CÓMO se hacen.
 * El dominio solo conoce esta interfaz; la implementación real (que llama al servidor)
 * está en data/repository/ConsultaRepositoryImpl.kt y Hilt la conecta en di/RepositoryModule.kt.
 */
interface ConsultaRepository {
    suspend fun listar(filtros: Map<String, String> = emptyMap()): List<Consulta>
    suspend fun obtener(id: Int): Consulta
    suspend fun crear(consulta: ConsultaInput): Consulta
    suspend fun actualizar(id: Int, consulta: ConsultaInput): Consulta
    suspend fun eliminar(id: Int)
}
