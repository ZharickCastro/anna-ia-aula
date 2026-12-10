package co.edu.ub.annaaula.domain.usercase

import co.edu.ub.annaaula.domain.repository.AuthRepository
import javax.inject.Inject

class ListarEstudiantesIngresoUseCase @Inject constructor(private val repository: AuthRepository) {
    suspend operator fun invoke() = repository.estudiantesParaIngreso()
}
