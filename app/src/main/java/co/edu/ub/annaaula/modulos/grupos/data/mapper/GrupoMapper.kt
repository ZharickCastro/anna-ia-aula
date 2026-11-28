package co.edu.ub.annaaula.modulos.grupos.data.mapper

import co.edu.ub.annaaula.modulos.grupos.data.remote.dto.GrupoDto
import co.edu.ub.annaaula.modulos.grupos.data.remote.dto.GrupoRequest
import co.edu.ub.annaaula.modulos.grupos.domain.model.Grupo
import co.edu.ub.annaaula.modulos.grupos.domain.model.GrupoInput

fun GrupoDto.toDomain() = Grupo(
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

fun GrupoInput.toRequest() = GrupoRequest(
    nombre = nombre.trim(),
    jornada = jornada,
    anio = anio,
    escuelaId = escuelaId,
    docenteId = docenteId
)
