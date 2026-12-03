package co.edu.ub.annaaula.data.repository

import co.edu.ub.annaaula.data.mapper.request.toRequest
import co.edu.ub.annaaula.data.mapper.response.toDomain
import co.edu.ub.annaaula.data.remote.MateriaApi
import co.edu.ub.annaaula.domain.model.Materia
import co.edu.ub.annaaula.domain.model.MateriaInput
import co.edu.ub.annaaula.domain.repository.MateriaRepository
import javax.inject.Inject
import retrofit2.HttpException

/**
 * Implementación real del repositorio de materias.
 * Pide los datos a la API (MateriaApi) y los convierte con los mappers:
 *   - toDomain(): respuesta del servidor -> modelo de la app (Materia).
 *   - toRequest(): lo que llenó la persona -> JSON que espera el servidor.
 */
class MateriaRepositoryImpl @Inject constructor(
    private val api: MateriaApi
) : MateriaRepository {

    override suspend fun listar(filtros: Map<String, String>): List<Materia> =
        api.listar(filtros).map { it.toDomain() }

    override suspend fun obtener(id: Int): Materia = api.obtener(id).toDomain()

    override suspend fun crear(materia: MateriaInput): Materia =
        api.crear(materia.toRequest()).toDomain()

    override suspend fun actualizar(id: Int, materia: MateriaInput): Materia =
        api.actualizar(id, materia.toRequest()).toDomain()

    // DELETE no devuelve datos: si el servidor responde con error (ej. el registro tiene
    // otros registros asociados), se lanza la excepción para mostrar su mensaje.
    override suspend fun eliminar(id: Int) {
        val respuesta = api.eliminar(id)
        if (!respuesta.isSuccessful) throw HttpException(respuesta)
    }
}
