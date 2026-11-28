package co.edu.ub.annaaula.modulos.escuelas.domain.repository

import co.edu.ub.annaaula.modulos.escuelas.domain.model.Escuela
import co.edu.ub.annaaula.modulos.escuelas.domain.model.EscuelaInput

interface EscuelaRepository {
    suspend fun listar(filtros: Map<String, String> = emptyMap()): List<Escuela>
    suspend fun obtener(id: Int): Escuela
    suspend fun crear(escuela: EscuelaInput): Escuela
    suspend fun actualizar(id: Int, escuela: EscuelaInput): Escuela
    suspend fun eliminar(id: Int)
}
