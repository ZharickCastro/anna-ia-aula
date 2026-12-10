package co.edu.ub.annaaula.data.mapper.response

import co.edu.ub.annaaula.data.remote.response.MateriaResponse
import co.edu.ub.annaaula.domain.model.Materia

fun MateriaResponse.toDomain() = Materia(
    id = id ?: 0,
    nombre = nombre.orEmpty(),
    descripcion = descripcion,

    creadoEn = creadoEn.orEmpty(),
    actualizadoEn = actualizadoEn.orEmpty()
)
