package co.edu.ub.annaaula.modulos.escuelas.domain.usecase

import co.edu.ub.annaaula.modulos.escuelas.domain.model.EscuelaInput
import co.edu.ub.annaaula.modulos.escuelas.domain.repository.EscuelaRepository
import javax.inject.Inject

/** PUT /api/v1/escuelas/{id} */
class ActualizarEscuelaUseCase @Inject constructor(private val repository: EscuelaRepository) {
    suspend operator fun invoke(id: Int, escuela: EscuelaInput) = repository.actualizar(id, escuela)
}
