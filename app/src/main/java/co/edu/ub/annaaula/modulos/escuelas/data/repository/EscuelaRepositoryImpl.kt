package co.edu.ub.annaaula.modulos.escuelas.data.repository

import co.edu.ub.annaaula.modulos.escuelas.data.mapper.toDomain
import co.edu.ub.annaaula.modulos.escuelas.data.mapper.toRequest
import co.edu.ub.annaaula.modulos.escuelas.data.remote.EscuelaApi
import co.edu.ub.annaaula.modulos.escuelas.domain.model.Escuela
import co.edu.ub.annaaula.modulos.escuelas.domain.model.EscuelaInput
import co.edu.ub.annaaula.modulos.escuelas.domain.repository.EscuelaRepository
import retrofit2.HttpException
import javax.inject.Inject

class EscuelaRepositoryImpl @Inject constructor(
    private val api: EscuelaApi
) : EscuelaRepository {

    override suspend fun listar(filtros: Map<String, String>): List<Escuela> =
        api.listar(filtros).map { it.toDomain() }

    override suspend fun obtener(id: Int): Escuela = api.obtener(id).toDomain()

    override suspend fun crear(escuela: EscuelaInput): Escuela =
        api.crear(escuela.toRequest()).toDomain()

    override suspend fun actualizar(id: Int, escuela: EscuelaInput): Escuela =
        api.actualizar(id, escuela.toRequest()).toDomain()

    override suspend fun eliminar(id: Int) {
        val respuesta = api.eliminar(id)
        if (!respuesta.isSuccessful) throw HttpException(respuesta)
    }
}
