package co.edu.ub.annaaula.data.repository

import co.edu.ub.annaaula.data.mapper.request.toRequest
import co.edu.ub.annaaula.data.mapper.response.toDomain
import co.edu.ub.annaaula.data.remote.EstudianteApi
import co.edu.ub.annaaula.domain.model.Estudiante
import co.edu.ub.annaaula.domain.model.EstudianteInput
import co.edu.ub.annaaula.domain.repository.EstudianteRepository
import javax.inject.Inject
import retrofit2.HttpException

/**
 * Implementación real del repositorio de estudiantes.
 * Pide los datos a la API (EstudianteApi) y los convierte con los mappers:
 *   - toDomain(): respuesta del servidor -> modelo de la app (Estudiante).
 *   - toRequest(): lo que llenó la persona -> JSON que espera el servidor.
 */
class EstudianteRepositoryImpl @Inject constructor(
    private val api: EstudianteApi
) : EstudianteRepository {

    override suspend fun listar(filtros: Map<String, String>): List<Estudiante> =
        api.listar(filtros).map { it.toDomain() }

    override suspend fun obtener(id: Int): Estudiante = api.obtener(id).toDomain()

    override suspend fun crear(estudiante: EstudianteInput): Estudiante =
        api.crear(estudiante.toRequest()).toDomain()

    override suspend fun actualizar(id: Int, estudiante: EstudianteInput): Estudiante =
        api.actualizar(id, estudiante.toRequest()).toDomain()

    // DELETE no devuelve datos: si el servidor responde con error (ej. el registro tiene
    // otros registros asociados), se lanza la excepción para mostrar su mensaje.
    override suspend fun eliminar(id: Int) {
        val respuesta = api.eliminar(id)
        if (!respuesta.isSuccessful) throw HttpException(respuesta)
    }
}
