package co.edu.ub.annaaula.data.repository

import co.edu.ub.annaaula.data.mapper.request.toRequest
import co.edu.ub.annaaula.data.mapper.response.toDomain
import co.edu.ub.annaaula.data.remote.EscuelaApi
import co.edu.ub.annaaula.domain.model.Escuela
import co.edu.ub.annaaula.domain.model.EscuelaInput
import co.edu.ub.annaaula.domain.repository.EscuelaRepository
import javax.inject.Inject
import retrofit2.HttpException

/**
 * Implementación real del repositorio de escuelas.
 * Pide los datos a la API (EscuelaApi) y los convierte con los mappers:
 *   - toDomain(): respuesta del servidor -> modelo de la app (Escuela).
 *   - toRequest(): lo que llenó la persona -> JSON que espera el servidor.
 */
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

    // DELETE no devuelve datos: si el servidor responde con error (ej. el registro tiene
    // otros registros asociados), se lanza la excepción para mostrar su mensaje.
    override suspend fun eliminar(id: Int) {
        val respuesta = api.eliminar(id)
        if (!respuesta.isSuccessful) throw HttpException(respuesta)
    }
}
