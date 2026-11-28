package co.edu.ub.annaaula.modulos.docentes.data.repository

import co.edu.ub.annaaula.modulos.docentes.data.mapper.toDomain
import co.edu.ub.annaaula.modulos.docentes.data.mapper.toRequest
import co.edu.ub.annaaula.modulos.docentes.data.remote.DocenteApi
import co.edu.ub.annaaula.modulos.docentes.domain.model.Docente
import co.edu.ub.annaaula.modulos.docentes.domain.model.DocenteInput
import co.edu.ub.annaaula.modulos.docentes.domain.repository.DocenteRepository
import retrofit2.HttpException
import javax.inject.Inject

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

    override suspend fun eliminar(id: Int) {
        val respuesta = api.eliminar(id)
        if (!respuesta.isSuccessful) throw HttpException(respuesta)
    }
}
