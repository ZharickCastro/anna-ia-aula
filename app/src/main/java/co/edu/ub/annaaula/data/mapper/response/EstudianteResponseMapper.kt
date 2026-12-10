package co.edu.ub.annaaula.data.mapper.response

import co.edu.ub.annaaula.data.remote.response.EstudianteResponse
import co.edu.ub.annaaula.domain.model.Estudiante

fun EstudianteResponse.toDomain() = Estudiante(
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
