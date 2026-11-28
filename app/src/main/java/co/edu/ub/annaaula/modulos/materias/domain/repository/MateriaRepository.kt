package co.edu.ub.annaaula.modulos.materias.domain.repository

import co.edu.ub.annaaula.modulos.materias.domain.model.Materia
import co.edu.ub.annaaula.modulos.materias.domain.model.MateriaInput

interface MateriaRepository {
    suspend fun listar(filtros: Map<String, String> = emptyMap()): List<Materia>
    suspend fun obtener(id: Int): Materia
    suspend fun crear(materia: MateriaInput): Materia
    suspend fun actualizar(id: Int, materia: MateriaInput): Materia
    suspend fun eliminar(id: Int)
}
