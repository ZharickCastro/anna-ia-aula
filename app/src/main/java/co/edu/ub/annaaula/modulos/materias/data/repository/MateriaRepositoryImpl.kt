package co.edu.ub.annaaula.modulos.materias.data.repository

import co.edu.ub.annaaula.modulos.materias.data.mapper.toDomain
import co.edu.ub.annaaula.modulos.materias.data.mapper.toRequest
import co.edu.ub.annaaula.modulos.materias.data.remote.MateriaApi
import co.edu.ub.annaaula.modulos.materias.domain.model.Materia
import co.edu.ub.annaaula.modulos.materias.domain.model.MateriaInput
import co.edu.ub.annaaula.modulos.materias.domain.repository.MateriaRepository
import retrofit2.HttpException
import javax.inject.Inject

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

    override suspend fun eliminar(id: Int) {
        val respuesta = api.eliminar(id)
        if (!respuesta.isSuccessful) throw HttpException(respuesta)
    }
}
