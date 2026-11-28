package co.edu.ub.annaaula.modulos.grupos.data.repository

import co.edu.ub.annaaula.modulos.grupos.data.mapper.toDomain
import co.edu.ub.annaaula.modulos.grupos.data.mapper.toRequest
import co.edu.ub.annaaula.modulos.grupos.data.remote.GrupoApi
import co.edu.ub.annaaula.modulos.grupos.domain.model.Grupo
import co.edu.ub.annaaula.modulos.grupos.domain.model.GrupoInput
import co.edu.ub.annaaula.modulos.grupos.domain.repository.GrupoRepository
import retrofit2.HttpException
import javax.inject.Inject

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

    override suspend fun eliminar(id: Int) {
        val respuesta = api.eliminar(id)
        if (!respuesta.isSuccessful) throw HttpException(respuesta)
    }
}
