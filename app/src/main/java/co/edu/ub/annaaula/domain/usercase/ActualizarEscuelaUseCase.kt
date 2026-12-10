package co.edu.ub.annaaula.domain.usercase

import co.edu.ub.annaaula.domain.model.EscuelaInput
import co.edu.ub.annaaula.domain.repository.EscuelaRepository
import javax.inject.Inject

class ActualizarEscuelaUseCase @Inject constructor(private val repository: EscuelaRepository) {
    suspend operator fun invoke(id: Int, escuela: EscuelaInput) = repository.actualizar(id, escuela)
}
