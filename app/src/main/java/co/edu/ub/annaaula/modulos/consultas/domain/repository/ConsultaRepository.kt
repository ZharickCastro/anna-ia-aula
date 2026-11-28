package co.edu.ub.annaaula.modulos.consultas.domain.repository

import co.edu.ub.annaaula.modulos.consultas.domain.model.Consulta
import co.edu.ub.annaaula.modulos.consultas.domain.model.ConsultaInput

interface ConsultaRepository {
    suspend fun listar(filtros: Map<String, String> = emptyMap()): List<Consulta>
    suspend fun obtener(id: Int): Consulta
    suspend fun crear(consulta: ConsultaInput): Consulta
    suspend fun actualizar(id: Int, consulta: ConsultaInput): Consulta
    suspend fun eliminar(id: Int)
}
