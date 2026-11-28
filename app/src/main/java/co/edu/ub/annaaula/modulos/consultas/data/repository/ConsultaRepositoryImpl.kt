package co.edu.ub.annaaula.modulos.consultas.data.repository

import co.edu.ub.annaaula.modulos.consultas.data.mapper.toDomain
import co.edu.ub.annaaula.modulos.consultas.data.mapper.toRequest
import co.edu.ub.annaaula.modulos.consultas.data.remote.ConsultaApi
import co.edu.ub.annaaula.modulos.consultas.domain.model.Consulta
import co.edu.ub.annaaula.modulos.consultas.domain.model.ConsultaInput
import co.edu.ub.annaaula.modulos.consultas.domain.repository.ConsultaRepository
import retrofit2.HttpException
import javax.inject.Inject

class ConsultaRepositoryImpl @Inject constructor(
    private val api: ConsultaApi
) : ConsultaRepository {

    override suspend fun listar(filtros: Map<String, String>): List<Consulta> =
        api.listar(filtros).map { it.toDomain() }

    override suspend fun obtener(id: Int): Consulta = api.obtener(id).toDomain()

    override suspend fun crear(consulta: ConsultaInput): Consulta =
        api.crear(consulta.toRequest()).toDomain()

    override suspend fun actualizar(id: Int, consulta: ConsultaInput): Consulta =
        api.actualizar(id, consulta.toRequest()).toDomain()

    override suspend fun eliminar(id: Int) {
        val respuesta = api.eliminar(id)
        if (!respuesta.isSuccessful) throw HttpException(respuesta)
    }
}
