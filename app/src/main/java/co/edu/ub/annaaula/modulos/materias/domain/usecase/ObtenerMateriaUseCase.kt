package co.edu.ub.annaaula.modulos.materias.domain.usecase

import co.edu.ub.annaaula.modulos.materias.domain.repository.MateriaRepository
import javax.inject.Inject

/** GET /api/v1/materias/{id} */
class ObtenerMateriaUseCase @Inject constructor(private val repository: MateriaRepository) {
    suspend operator fun invoke(id: Int) = repository.obtener(id)
}
