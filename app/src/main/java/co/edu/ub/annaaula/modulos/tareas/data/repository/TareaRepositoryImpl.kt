package co.edu.ub.annaaula.modulos.tareas.data.repository

import co.edu.ub.annaaula.modulos.tareas.data.mapper.toDomain
import co.edu.ub.annaaula.modulos.tareas.data.mapper.toRequest
import co.edu.ub.annaaula.modulos.tareas.data.remote.TareaApi
import co.edu.ub.annaaula.modulos.tareas.domain.model.Tarea
import co.edu.ub.annaaula.modulos.tareas.domain.model.TareaInput
import co.edu.ub.annaaula.modulos.tareas.domain.repository.TareaRepository
import retrofit2.HttpException
import javax.inject.Inject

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

    override suspend fun eliminar(id: Int) {
        val respuesta = api.eliminar(id)
        if (!respuesta.isSuccessful) throw HttpException(respuesta)
    }
}
