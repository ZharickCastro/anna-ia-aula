package co.edu.ub.annaaula.domain.usercase

import co.edu.ub.annaaula.domain.repository.ServidorRepository
import javax.inject.Inject

class ConsultarEstadoServidorUseCase @Inject constructor(private val repository: ServidorRepository) {
    suspend operator fun invoke() = repository.estado()
}
