package co.edu.ub.annaaula.data.mapper.request

import co.edu.ub.annaaula.data.remote.request.MateriaRequest
import co.edu.ub.annaaula.domain.model.MateriaInput

/** Convierte lo que llenó la persona (MateriaInput) en el JSON que espera el servidor (MateriaRequest). */
fun MateriaInput.toRequest() = MateriaRequest(
    nombre = nombre.trim(),
    descripcion = descripcion?.trim()
)
