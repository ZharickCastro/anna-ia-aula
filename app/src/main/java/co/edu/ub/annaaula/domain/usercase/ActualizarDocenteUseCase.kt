package co.edu.ub.annaaula.domain.usercase

import co.edu.ub.annaaula.domain.model.DocenteInput
import co.edu.ub.annaaula.domain.repository.DocenteRepository
import javax.inject.Inject

class ActualizarDocenteUseCase @Inject constructor(private val repository: DocenteRepository) {
    suspend operator fun invoke(id: Int, docente: DocenteInput) = repository.actualizar(id, docente)
}
