package co.edu.ub.annaaula.data.mapper.response

import co.edu.ub.annaaula.data.remote.response.EscuelaResponse
import co.edu.ub.annaaula.domain.model.Escuela

/** Convierte la respuesta del servidor (EscuelaResponse) en el modelo de la app (Escuela). */
fun EscuelaResponse.toDomain() = Escuela(
    id = id ?: 0,
    nombre = nombre.orEmpty(),
    municipio = municipio.orEmpty(),
    rancheria = rancheria,

    creadoEn = creadoEn.orEmpty(),
    actualizadoEn = actualizadoEn.orEmpty()
)
