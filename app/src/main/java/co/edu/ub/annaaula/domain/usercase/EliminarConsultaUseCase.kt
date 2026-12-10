package co.edu.ub.annaaula.domain.usercase

import co.edu.ub.annaaula.domain.repository.ConsultaRepository
import javax.inject.Inject

/** DELETE /api/v1/consultas/{id} */
class EliminarConsultaUseCase @Inject constructor(private val repository: ConsultaRepository) {
    suspend operator fun invoke(id: Int) = repository.eliminar(id)
}
