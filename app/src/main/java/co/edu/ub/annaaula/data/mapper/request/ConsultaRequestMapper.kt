package co.edu.ub.annaaula.data.mapper.request

import co.edu.ub.annaaula.data.remote.request.ConsultaRequest
import co.edu.ub.annaaula.domain.model.ConsultaInput

/** Convierte lo que llenó la persona (ConsultaInput) en el JSON que espera el servidor (ConsultaRequest). */
fun ConsultaInput.toRequest() = ConsultaRequest(
    pregunta = pregunta.trim(),
    estudianteId = estudianteId
)
