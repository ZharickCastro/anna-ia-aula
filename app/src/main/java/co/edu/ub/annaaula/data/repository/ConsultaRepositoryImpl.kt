package co.edu.ub.annaaula.data.repository

import co.edu.ub.annaaula.data.mapper.request.toRequest
import co.edu.ub.annaaula.data.mapper.response.toDomain
import co.edu.ub.annaaula.data.remote.ConsultaApi
import co.edu.ub.annaaula.domain.model.Consulta
import co.edu.ub.annaaula.domain.model.ConsultaInput
import co.edu.ub.annaaula.domain.repository.ConsultaRepository
import javax.inject.Inject
import retrofit2.HttpException

/**
 * Implementación real del repositorio de consultas.
 * Pide los datos a la API (ConsultaApi) y los convierte con los mappers:
 *   - toDomain(): respuesta del servidor -> modelo de la app (Consulta).
 *   - toRequest(): lo que llenó la persona -> JSON que espera el servidor.
 */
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

    // DELETE no devuelve datos: si el servidor responde con error (ej. el registro tiene
    // otros registros asociados), se lanza la excepción para mostrar su mensaje.
    override suspend fun eliminar(id: Int) {
        val respuesta = api.eliminar(id)
        if (!respuesta.isSuccessful) throw HttpException(respuesta)
    }
}
