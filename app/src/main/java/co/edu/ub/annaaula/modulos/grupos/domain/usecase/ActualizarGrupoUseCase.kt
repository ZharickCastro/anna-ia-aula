package co.edu.ub.annaaula.modulos.grupos.domain.usecase

import co.edu.ub.annaaula.modulos.grupos.domain.model.GrupoInput
import co.edu.ub.annaaula.modulos.grupos.domain.repository.GrupoRepository
import javax.inject.Inject

/** PUT /api/v1/grupos/{id} */
class ActualizarGrupoUseCase @Inject constructor(private val repository: GrupoRepository) {
    suspend operator fun invoke(id: Int, grupo: GrupoInput) = repository.actualizar(id, grupo)
}
