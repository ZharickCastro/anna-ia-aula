package co.edu.ub.annaaula.modulos.consultas.data.mapper

import co.edu.ub.annaaula.modulos.consultas.data.remote.dto.ConsultaDto
import co.edu.ub.annaaula.modulos.consultas.data.remote.dto.ConsultaRequest
import co.edu.ub.annaaula.modulos.consultas.domain.model.Consulta
import co.edu.ub.annaaula.modulos.consultas.domain.model.ConsultaInput

fun ConsultaDto.toDomain() = Consulta(
    id = id ?: 0,
    pregunta = pregunta.orEmpty(),
    estudianteId = estudianteId ?: 0,
    estudianteNombre = estudianteNombre,
    respuesta = respuesta,
    fuentes = fuentes.orEmpty(),
    creadoEn = creadoEn.orEmpty(),
    actualizadoEn = actualizadoEn.orEmpty()
)

fun ConsultaInput.toRequest() = ConsultaRequest(
    pregunta = pregunta.trim(),
    estudianteId = estudianteId
)
