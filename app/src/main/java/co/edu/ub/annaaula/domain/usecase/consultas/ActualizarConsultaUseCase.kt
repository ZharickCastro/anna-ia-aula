package co.edu.ub.annaaula.domain.usecase.consultas

import co.edu.ub.annaaula.domain.model.ConsultaInput
import co.edu.ub.annaaula.domain.repository.ConsultaRepository
import javax.inject.Inject

/** PUT /api/v1/consultas/{id} */
class ActualizarConsultaUseCase @Inject constructor(private val repository: ConsultaRepository) {
    suspend operator fun invoke(id: Int, consulta: ConsultaInput) = repository.actualizar(id, consulta)
}
