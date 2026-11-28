package co.edu.ub.annaaula.modulos.estudiantes.data.mapper

import co.edu.ub.annaaula.modulos.estudiantes.data.remote.dto.EstudianteDto
import co.edu.ub.annaaula.modulos.estudiantes.data.remote.dto.EstudianteRequest
import co.edu.ub.annaaula.modulos.estudiantes.domain.model.Estudiante
import co.edu.ub.annaaula.modulos.estudiantes.domain.model.EstudianteInput

fun EstudianteDto.toDomain() = Estudiante(
    id = id ?: 0,
    nombre = nombre.orEmpty(),
    documento = documento.orEmpty(),
    fechaNacimiento = fechaNacimiento,
    acudiente = acudiente,
    grupoId = grupoId ?: 0,
    grupoNombre = grupoNombre,

    creadoEn = creadoEn.orEmpty(),
    actualizadoEn = actualizadoEn.orEmpty()
)

fun EstudianteInput.toRequest() = EstudianteRequest(
    nombre = nombre.trim(),
    documento = documento.trim(),
    fechaNacimiento = fechaNacimiento,
    acudiente = acudiente?.trim(),
    grupoId = grupoId
)
