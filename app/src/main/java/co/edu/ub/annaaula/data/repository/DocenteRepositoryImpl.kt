package co.edu.ub.annaaula.data.repository

import co.edu.ub.annaaula.data.mapper.request.toRequest
import co.edu.ub.annaaula.data.mapper.response.toDomain
import co.edu.ub.annaaula.data.remote.DocenteApi
import co.edu.ub.annaaula.domain.model.Docente
import co.edu.ub.annaaula.domain.model.DocenteInput
import co.edu.ub.annaaula.domain.repository.DocenteRepository
import javax.inject.Inject
import retrofit2.HttpException

/**
 * Implementación real del repositorio de docentes.
 * Pide los datos a la API (DocenteApi) y los convierte con los mappers:
 *   - toDomain(): respuesta del servidor -> modelo de la app (Docente).
 *   - toRequest(): lo que llenó la persona -> JSON que espera el servidor.
 */
class DocenteRepositoryImpl @Inject constructor(
    private val api: DocenteApi
) : DocenteRepository {

    override suspend fun listar(filtros: Map<String, String>): List<Docente> =
        api.listar(filtros).map { it.toDomain() }

    override suspend fun obtener(id: Int): Docente = api.obtener(id).toDomain()

    override suspend fun crear(docente: DocenteInput): Docente =
        api.crear(docente.toRequest()).toDomain()

    override suspend fun actualizar(id: Int, docente: DocenteInput): Docente =
        api.actualizar(id, docente.toRequest()).toDomain()

    // DELETE no devuelve datos: si el servidor responde con error (ej. el registro tiene
    // otros registros asociados), se lanza la excepción para mostrar su mensaje.
    override suspend fun eliminar(id: Int) {
        val respuesta = api.eliminar(id)
        if (!respuesta.isSuccessful) throw HttpException(respuesta)
    }
}
