package co.edu.ub.annaaula.data.mapper.response

import co.edu.ub.annaaula.data.remote.response.DocenteResponse
import co.edu.ub.annaaula.domain.model.Docente

/** Convierte la respuesta del servidor (DocenteResponse) en el modelo de la app (Docente). */
fun DocenteResponse.toDomain() = Docente(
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
