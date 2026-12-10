package co.edu.ub.annaaula.data.mapper.request

import co.edu.ub.annaaula.data.remote.request.EscuelaRequest
import co.edu.ub.annaaula.domain.model.EscuelaInput

fun EscuelaInput.toRequest() = EscuelaRequest(
    nombre = nombre.trim(),
    municipio = municipio,
    rancheria = rancheria?.trim()
)
