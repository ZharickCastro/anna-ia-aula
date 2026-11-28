package co.edu.ub.annaaula.modulos.docentes.data.mapper

import co.edu.ub.annaaula.modulos.docentes.data.remote.dto.DocenteDto
import co.edu.ub.annaaula.modulos.docentes.data.remote.dto.DocenteRequest
import co.edu.ub.annaaula.modulos.docentes.domain.model.Docente
import co.edu.ub.annaaula.modulos.docentes.domain.model.DocenteInput

fun DocenteDto.toDomain() = Docente(
    id = id ?: 0,
    nombre = nombre.orEmpty(),
    documento = documento.orEmpty(),
    telefono = telefono,
    especialidad = especialidad,
    escuelaId = escuelaId ?: 0,
    escuelaNombre = escuelaNombre,

    creadoEn = creadoEn.orEmpty(),
    actualizadoEn = actualizadoEn.orEmpty()
)

fun DocenteInput.toRequest() = DocenteRequest(
    nombre = nombre.trim(),
    documento = documento.trim(),
    telefono = telefono?.trim(),
    especialidad = especialidad?.trim(),
    escuelaId = escuelaId
)
