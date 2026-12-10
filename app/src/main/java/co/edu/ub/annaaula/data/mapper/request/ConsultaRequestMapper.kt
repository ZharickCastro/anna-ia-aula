package co.edu.ub.annaaula.data.mapper.request

import co.edu.ub.annaaula.data.remote.request.ConsultaRequest
import co.edu.ub.annaaula.domain.model.ConsultaInput

fun ConsultaInput.toRequest() = ConsultaRequest(
    pregunta = pregunta.trim(),
    estudianteId = estudianteId
)
