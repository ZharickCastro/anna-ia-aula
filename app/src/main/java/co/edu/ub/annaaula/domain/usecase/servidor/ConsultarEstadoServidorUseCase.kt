package co.edu.ub.annaaula.domain.usecase.servidor

import co.edu.ub.annaaula.domain.repository.ServidorRepository
import javax.inject.Inject

/** GET /health */
class ConsultarEstadoServidorUseCase @Inject constructor(private val repository: ServidorRepository) {
    suspend operator fun invoke() = repository.estado()
}
