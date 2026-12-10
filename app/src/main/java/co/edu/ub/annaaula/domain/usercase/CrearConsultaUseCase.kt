package co.edu.ub.annaaula.domain.usercase

import co.edu.ub.annaaula.domain.model.ConsultaInput
import co.edu.ub.annaaula.domain.repository.ConsultaRepository
import javax.inject.Inject

class CrearConsultaUseCase @Inject constructor(private val repository: ConsultaRepository) {
    suspend operator fun invoke(consulta: ConsultaInput) = repository.crear(consulta)
}
