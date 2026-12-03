package co.edu.ub.annaaula.data.mapper.request

import co.edu.ub.annaaula.data.remote.request.DocenteRequest
import co.edu.ub.annaaula.domain.model.DocenteInput

/** Convierte lo que llenó la persona (DocenteInput) en el JSON que espera el servidor (DocenteRequest). */
fun DocenteInput.toRequest() = DocenteRequest(
    nombre = nombre.trim(),
    documento = documento.trim(),
    telefono = telefono?.trim(),
    especialidad = especialidad?.trim(),
    escuelaId = escuelaId
)
