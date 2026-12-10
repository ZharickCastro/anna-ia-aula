package co.edu.ub.annaaula.data.mapper.request

import co.edu.ub.annaaula.data.remote.request.MateriaRequest
import co.edu.ub.annaaula.domain.model.MateriaInput

fun MateriaInput.toRequest() = MateriaRequest(
    nombre = nombre.trim(),
    descripcion = descripcion?.trim()
)
