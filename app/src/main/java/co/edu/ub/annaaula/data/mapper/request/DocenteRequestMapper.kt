package co.edu.ub.annaaula.data.mapper.request

import co.edu.ub.annaaula.data.remote.request.DocenteRequest
import co.edu.ub.annaaula.domain.model.DocenteInput

fun DocenteInput.toRequest() = DocenteRequest(
    nombre = nombre.trim(),
    documento = documento.trim(),
    telefono = telefono?.trim(),
    especialidad = especialidad?.trim(),
    escuelaId = escuelaId
)
