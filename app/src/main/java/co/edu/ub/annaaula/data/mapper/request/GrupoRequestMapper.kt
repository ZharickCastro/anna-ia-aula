package co.edu.ub.annaaula.data.mapper.request

import co.edu.ub.annaaula.data.remote.request.GrupoRequest
import co.edu.ub.annaaula.domain.model.GrupoInput

/** Convierte lo que llenó la persona (GrupoInput) en el JSON que espera el servidor (GrupoRequest). */
fun GrupoInput.toRequest() = GrupoRequest(
    nombre = nombre.trim(),
    jornada = jornada,
    anio = anio,
    escuelaId = escuelaId,
    docenteId = docenteId
)
