package co.edu.ub.annaaula.modulos.tareas.data.mapper

import co.edu.ub.annaaula.modulos.tareas.data.remote.dto.TareaDto
import co.edu.ub.annaaula.modulos.tareas.data.remote.dto.TareaRequest
import co.edu.ub.annaaula.modulos.tareas.domain.model.Tarea
import co.edu.ub.annaaula.modulos.tareas.domain.model.TareaInput

fun TareaDto.toDomain() = Tarea(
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
