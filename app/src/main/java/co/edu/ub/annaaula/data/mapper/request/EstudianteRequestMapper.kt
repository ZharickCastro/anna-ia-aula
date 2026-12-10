package co.edu.ub.annaaula.data.mapper.request

import co.edu.ub.annaaula.data.remote.request.EstudianteRequest
import co.edu.ub.annaaula.domain.model.EstudianteInput

fun EstudianteInput.toRequest() = EstudianteRequest(
    nombre = nombre.trim(),
    documento = documento.trim(),
    fechaNacimiento = fechaNacimiento,
    acudiente = acudiente?.trim(),
    grupoId = grupoId
)
