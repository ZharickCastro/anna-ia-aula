package co.edu.ub.annaaula.data.mapper.request

import co.edu.ub.annaaula.data.remote.request.EstudianteRequest
import co.edu.ub.annaaula.domain.model.EstudianteInput

/** Convierte lo que llenó la persona (EstudianteInput) en el JSON que espera el servidor (EstudianteRequest). */
fun EstudianteInput.toRequest() = EstudianteRequest(
    nombre = nombre.trim(),
    documento = documento.trim(),
    fechaNacimiento = fechaNacimiento,
    acudiente = acudiente?.trim(),
    grupoId = grupoId
)
