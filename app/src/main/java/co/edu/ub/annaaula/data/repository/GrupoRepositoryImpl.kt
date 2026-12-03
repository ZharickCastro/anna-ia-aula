package co.edu.ub.annaaula.data.repository

import co.edu.ub.annaaula.data.mapper.request.toRequest
import co.edu.ub.annaaula.data.mapper.response.toDomain
import co.edu.ub.annaaula.data.remote.GrupoApi
import co.edu.ub.annaaula.domain.model.Grupo
import co.edu.ub.annaaula.domain.model.GrupoInput
import co.edu.ub.annaaula.domain.repository.GrupoRepository
import javax.inject.Inject
import retrofit2.HttpException

/**
 * Implementación real del repositorio de grupos.
 * Pide los datos a la API (GrupoApi) y los convierte con los mappers:
 *   - toDomain(): respuesta del servidor -> modelo de la app (Grupo).
 *   - toRequest(): lo que llenó la persona -> JSON que espera el servidor.
 */
class GrupoRepositoryImpl @Inject constructor(
    private val api: GrupoApi
) : GrupoRepository {

    override suspend fun listar(filtros: Map<String, String>): List<Grupo> =
        api.listar(filtros).map { it.toDomain() }

    override suspend fun obtener(id: Int): Grupo = api.obtener(id).toDomain()

    override suspend fun crear(grupo: GrupoInput): Grupo =
        api.crear(grupo.toRequest()).toDomain()

    override suspend fun actualizar(id: Int, grupo: GrupoInput): Grupo =
        api.actualizar(id, grupo.toRequest()).toDomain()

    // DELETE no devuelve datos: si el servidor responde con error (ej. el registro tiene
    // otros registros asociados), se lanza la excepción para mostrar su mensaje.
    override suspend fun eliminar(id: Int) {
        val respuesta = api.eliminar(id)
        if (!respuesta.isSuccessful) throw HttpException(respuesta)
    }
}
