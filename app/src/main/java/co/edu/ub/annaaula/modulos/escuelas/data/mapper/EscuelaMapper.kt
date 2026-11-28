package co.edu.ub.annaaula.modulos.escuelas.data.mapper

import co.edu.ub.annaaula.modulos.escuelas.data.remote.dto.EscuelaDto
import co.edu.ub.annaaula.modulos.escuelas.data.remote.dto.EscuelaRequest
import co.edu.ub.annaaula.modulos.escuelas.domain.model.Escuela
import co.edu.ub.annaaula.modulos.escuelas.domain.model.EscuelaInput

fun EscuelaDto.toDomain() = Escuela(
    id = id ?: 0,
    nombre = nombre.orEmpty(),
    municipio = municipio.orEmpty(),
    rancheria = rancheria,

    creadoEn = creadoEn.orEmpty(),
    actualizadoEn = actualizadoEn.orEmpty()
)

fun EscuelaInput.toRequest() = EscuelaRequest(
    nombre = nombre.trim(),
    municipio = municipio,
    rancheria = rancheria?.trim()
)
