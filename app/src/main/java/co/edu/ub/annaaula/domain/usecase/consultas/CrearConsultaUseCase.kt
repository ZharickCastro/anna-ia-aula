package co.edu.ub.annaaula.domain.usecase.consultas

import co.edu.ub.annaaula.domain.model.ConsultaInput
import co.edu.ub.annaaula.domain.repository.ConsultaRepository
import javax.inject.Inject

/** POST /api/v1/consultas */
class CrearConsultaUseCase @Inject constructor(private val repository: ConsultaRepository) {
    suspend operator fun invoke(consulta: ConsultaInput) = repository.crear(consulta)
}
