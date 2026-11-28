package co.edu.ub.annaaula.modulos.tareas.domain.repository

import co.edu.ub.annaaula.modulos.tareas.domain.model.Tarea
import co.edu.ub.annaaula.modulos.tareas.domain.model.TareaInput

interface TareaRepository {
    suspend fun listar(filtros: Map<String, String> = emptyMap()): List<Tarea>
    suspend fun obtener(id: Int): Tarea
    suspend fun crear(tarea: TareaInput): Tarea
    suspend fun actualizar(id: Int, tarea: TareaInput): Tarea
    suspend fun eliminar(id: Int)
}
