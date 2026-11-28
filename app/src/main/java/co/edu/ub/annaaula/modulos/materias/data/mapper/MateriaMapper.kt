package co.edu.ub.annaaula.modulos.materias.data.mapper

import co.edu.ub.annaaula.modulos.materias.data.remote.dto.MateriaDto
import co.edu.ub.annaaula.modulos.materias.data.remote.dto.MateriaRequest
import co.edu.ub.annaaula.modulos.materias.domain.model.Materia
import co.edu.ub.annaaula.modulos.materias.domain.model.MateriaInput

fun MateriaDto.toDomain() = Materia(
    id = id ?: 0,
    nombre = nombre.orEmpty(),
    descripcion = descripcion,

    creadoEn = creadoEn.orEmpty(),
    actualizadoEn = actualizadoEn.orEmpty()
)

fun MateriaInput.toRequest() = MateriaRequest(
    nombre = nombre.trim(),
    descripcion = descripcion?.trim()
)
