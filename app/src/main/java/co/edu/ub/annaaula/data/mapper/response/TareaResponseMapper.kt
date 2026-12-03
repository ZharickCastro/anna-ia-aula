package co.edu.ub.annaaula.data.mapper.response

import co.edu.ub.annaaula.data.remote.response.TareaResponse
import co.edu.ub.annaaula.domain.model.Tarea

/** Convierte la respuesta del servidor (TareaResponse) en el modelo de la app (Tarea). */
fun TareaResponse.toDomain() = Tarea(
    id = id ?: 0,
    titulo = titulo.orEmpty(),
    descripcion = descripcion,
    fechaEntrega = fechaEntrega.orEmpty(),
    estado = estado.orEmpty(),
    nota = nota,
    estudianteId = estudianteId ?: 0,
    materiaId = materiaId ?: 0,
    docenteId = docenteId ?: 0,
    estudianteNombre = estudianteNombre,
    materiaNombre = materiaNombre,
    docenteNombre = docenteNombre,

    creadoEn = creadoEn.orEmpty(),
    actualizadoEn = actualizadoEn.orEmpty()
)
