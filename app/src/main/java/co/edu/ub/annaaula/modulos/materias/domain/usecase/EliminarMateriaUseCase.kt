package co.edu.ub.annaaula.modulos.materias.domain.usecase

import co.edu.ub.annaaula.modulos.materias.domain.repository.MateriaRepository
import javax.inject.Inject

/** DELETE /api/v1/materias/{id} */
class EliminarMateriaUseCase @Inject constructor(private val repository: MateriaRepository) {
    suspend operator fun invoke(id: Int) = repository.eliminar(id)
}
