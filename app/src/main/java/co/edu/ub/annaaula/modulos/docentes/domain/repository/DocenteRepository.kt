package co.edu.ub.annaaula.modulos.docentes.domain.repository

import co.edu.ub.annaaula.modulos.docentes.domain.model.Docente
import co.edu.ub.annaaula.modulos.docentes.domain.model.DocenteInput

interface DocenteRepository {
    suspend fun listar(filtros: Map<String, String> = emptyMap()): List<Docente>
    suspend fun obtener(id: Int): Docente
    suspend fun crear(docente: DocenteInput): Docente
    suspend fun actualizar(id: Int, docente: DocenteInput): Docente
    suspend fun eliminar(id: Int)
}
