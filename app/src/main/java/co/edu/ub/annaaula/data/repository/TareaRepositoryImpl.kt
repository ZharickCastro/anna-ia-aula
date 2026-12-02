package co.edu.ub.annaaula.data.repository

import co.edu.ub.annaaula.data.mapper.request.toRequest
import co.edu.ub.annaaula.data.mapper.response.toDomain
import co.edu.ub.annaaula.data.remote.TareaApi
import co.edu.ub.annaaula.domain.model.Tarea
import co.edu.ub.annaaula.domain.model.TareaInput
import co.edu.ub.annaaula.domain.repository.TareaRepository
import javax.inject.Inject
import retrofit2.HttpException

/**
 * Implementación real del repositorio de tareas.
 * Pide los datos a la API (TareaApi) y los convierte con los mappers:
 *   - toDomain(): respuesta del servidor -> modelo de la app (Tarea).
 *   - toRequest(): lo que llenó la persona -> JSON que espera el servidor.
 */
class TareaRepositoryImpl @Inject constructor(
    private val api: TareaApi
) : TareaRepository {

    override suspend fun listar(filtros: Map<String, String>): List<Tarea> =
        api.listar(filtros).map { it.toDomain() }

    override suspend fun obtener(id: Int): Tarea = api.obtener(id).toDomain()

    override suspend fun crear(tarea: TareaInput): Tarea =
        api.crear(tarea.toRequest()).toDomain()

    override suspend fun actualizar(id: Int, tarea: TareaInput): Tarea =
        api.actualizar(id, tarea.toRequest()).toDomain()

    // DELETE no devuelve datos: si el servidor responde con error (ej. el registro tiene
    // otros registros asociados), se lanza la excepción para mostrar su mensaje.
    override suspend fun eliminar(id: Int) {
        val respuesta = api.eliminar(id)
        if (!respuesta.isSuccessful) throw HttpException(respuesta)
    }
}
