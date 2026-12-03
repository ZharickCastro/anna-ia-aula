package co.edu.ub.annaaula.domain.usecase.materias

import co.edu.ub.annaaula.domain.model.MateriaInput
import co.edu.ub.annaaula.domain.repository.MateriaRepository
import javax.inject.Inject

/** POST /api/v1/materias */
class CrearMateriaUseCase @Inject constructor(private val repository: MateriaRepository) {
    suspend operator fun invoke(materia: MateriaInput) = repository.crear(materia)
}
