package co.edu.ub.annaaula.modulos.escuelas.domain.usecase

import co.edu.ub.annaaula.modulos.escuelas.domain.model.EscuelaInput
import co.edu.ub.annaaula.modulos.escuelas.domain.repository.EscuelaRepository
import javax.inject.Inject

/** POST /api/v1/escuelas */
class CrearEscuelaUseCase @Inject constructor(private val repository: EscuelaRepository) {
    suspend operator fun invoke(escuela: EscuelaInput) = repository.crear(escuela)
}
