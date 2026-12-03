package co.edu.ub.annaaula.domain.usecase.grupos

import co.edu.ub.annaaula.domain.model.GrupoInput
import co.edu.ub.annaaula.domain.repository.GrupoRepository
import javax.inject.Inject

/** POST /api/v1/grupos */
class CrearGrupoUseCase @Inject constructor(private val repository: GrupoRepository) {
    suspend operator fun invoke(grupo: GrupoInput) = repository.crear(grupo)
}
