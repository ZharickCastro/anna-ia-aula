package co.edu.ub.annaaula.data.mapper.response

import co.edu.ub.annaaula.data.remote.response.ConsultaResponse
import co.edu.ub.annaaula.domain.model.Consulta

fun ConsultaResponse.toDomain() = Consulta(
    id = id ?: 0,
    pregunta = pregunta.orEmpty(),
    estudianteId = estudianteId ?: 0,
    estudianteNombre = estudianteNombre,
    respuesta = respuesta,
    fuentes = fuentes.orEmpty(),
    creadoEn = creadoEn.orEmpty(),
    actualizadoEn = actualizadoEn.orEmpty()
)
