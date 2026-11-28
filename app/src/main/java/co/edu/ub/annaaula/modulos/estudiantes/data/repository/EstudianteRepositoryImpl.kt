package co.edu.ub.annaaula.modulos.estudiantes.data.repository

import co.edu.ub.annaaula.modulos.estudiantes.data.mapper.toDomain
import co.edu.ub.annaaula.modulos.estudiantes.data.mapper.toRequest
import co.edu.ub.annaaula.modulos.estudiantes.data.remote.EstudianteApi
import co.edu.ub.annaaula.modulos.estudiantes.domain.model.Estudiante
import co.edu.ub.annaaula.modulos.estudiantes.domain.model.EstudianteInput
import co.edu.ub.annaaula.modulos.estudiantes.domain.repository.EstudianteRepository
import retrofit2.HttpException
import javax.inject.Inject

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

    override suspend fun eliminar(id: Int) {
        val respuesta = api.eliminar(id)
        if (!respuesta.isSuccessful) throw HttpException(respuesta)
    }
}
