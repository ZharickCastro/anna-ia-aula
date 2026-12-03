package co.edu.ub.annaaula.domain.usecase.escuelas

import co.edu.ub.annaaula.domain.repository.EscuelaRepository
import javax.inject.Inject

/** GET /api/v1/escuelas/{id} */
class ObtenerEscuelaUseCase @Inject constructor(private val repository: EscuelaRepository) {
    suspend operator fun invoke(id: Int) = repository.obtener(id)
}
