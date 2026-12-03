package co.edu.ub.annaaula.data.mapper.response

import co.edu.ub.annaaula.data.remote.response.GrupoResponse
import co.edu.ub.annaaula.domain.model.Grupo

/** Convierte la respuesta del servidor (GrupoResponse) en el modelo de la app (Grupo). */
fun GrupoResponse.toDomain() = Grupo(
    id = id ?: 0,
    nombre = nombre.orEmpty(),
    jornada = jornada.orEmpty(),
    anio = anio ?: 0,
    escuelaId = escuelaId ?: 0,
    docenteId = docenteId ?: 0,
    escuelaNombre = escuelaNombre,
    docenteNombre = docenteNombre,

    creadoEn = creadoEn.orEmpty(),
    actualizadoEn = actualizadoEn.orEmpty()
)
