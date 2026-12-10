package co.edu.ub.annaaula.domain.usercase

import co.edu.ub.annaaula.domain.repository.EstudianteRepository
import javax.inject.Inject

class EliminarEstudianteUseCase @Inject constructor(private val repository: EstudianteRepository) {
    suspend operator fun invoke(id: Int) = repository.eliminar(id)
}
