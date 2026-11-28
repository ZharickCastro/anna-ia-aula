package co.edu.ub.annaaula.modulos.materias.domain.usecase

import co.edu.ub.annaaula.modulos.materias.domain.repository.MateriaRepository
import javax.inject.Inject

/** GET /api/v1/materias */
class ListarMateriasUseCase @Inject constructor(private val repository: MateriaRepository) {
    suspend operator fun invoke(filtros: Map<String, String> = emptyMap()) = repository.listar(filtros)
}
