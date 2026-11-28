package co.edu.ub.annaaula.modulos.materias.domain.usecase

import co.edu.ub.annaaula.modulos.materias.domain.model.MateriaInput
import co.edu.ub.annaaula.modulos.materias.domain.repository.MateriaRepository
import javax.inject.Inject

/** PUT /api/v1/materias/{id} */
class ActualizarMateriaUseCase @Inject constructor(private val repository: MateriaRepository) {
    suspend operator fun invoke(id: Int, materia: MateriaInput) = repository.actualizar(id, materia)
}
