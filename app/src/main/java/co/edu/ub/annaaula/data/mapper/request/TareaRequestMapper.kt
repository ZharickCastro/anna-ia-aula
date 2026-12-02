package co.edu.ub.annaaula.data.mapper.request

import co.edu.ub.annaaula.data.remote.request.TareaRequest
import co.edu.ub.annaaula.domain.model.TareaInput

/** Convierte lo que llenó la persona (TareaInput) en el JSON que espera el servidor (TareaRequest). */
fun TareaInput.toRequest() = TareaRequest(
    titulo = titulo.trim(),
    descripcion = descripcion?.trim(),
    fechaEntrega = fechaEntrega,
    estado = estado,
    nota = nota,
    estudianteId = estudianteId,
    materiaId = materiaId,
    docenteId = docenteId
)
