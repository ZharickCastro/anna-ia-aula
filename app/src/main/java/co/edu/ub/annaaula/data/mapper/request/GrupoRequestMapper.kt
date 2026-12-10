package co.edu.ub.annaaula.data.mapper.request

import co.edu.ub.annaaula.data.remote.request.GrupoRequest
import co.edu.ub.annaaula.domain.model.GrupoInput

fun GrupoInput.toRequest() = GrupoRequest(
    nombre = nombre.trim(),
    jornada = jornada,
    anio = anio,
    escuelaId = escuelaId,
    docenteId = docenteId
)
