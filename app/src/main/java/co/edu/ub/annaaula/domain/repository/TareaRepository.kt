package co.edu.ub.annaaula.domain.repository

import co.edu.ub.annaaula.domain.model.Tarea
import co.edu.ub.annaaula.domain.model.TareaInput

/**
 * Contrato del repositorio de tareas: QUÉ operaciones existen, sin decir CÓMO se hacen.
 * El dominio solo conoce esta interfaz; la implementación real (que llama al servidor)
 * está en data/repository/TareaRepositoryImpl.kt y Hilt la conecta en di/RepositoryModule.kt.
 */
interface TareaRepository {
    suspend fun listar(filtros: Map<String, String> = emptyMap()): List<Tarea>
    suspend fun obtener(id: Int): Tarea
    suspend fun crear(tarea: TareaInput): Tarea
    suspend fun actualizar(id: Int, tarea: TareaInput): Tarea
    suspend fun eliminar(id: Int)
}
