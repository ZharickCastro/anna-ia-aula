package co.edu.ub.annaaula.domain.repository

import co.edu.ub.annaaula.domain.model.Grupo
import co.edu.ub.annaaula.domain.model.GrupoInput

interface GrupoRepository {
    suspend fun listar(filtros: Map<String, String> = emptyMap()): List<Grupo>
    suspend fun obtener(id: Int): Grupo
    suspend fun crear(grupo: GrupoInput): Grupo
    suspend fun actualizar(id: Int, grupo: GrupoInput): Grupo
    suspend fun eliminar(id: Int)
}
