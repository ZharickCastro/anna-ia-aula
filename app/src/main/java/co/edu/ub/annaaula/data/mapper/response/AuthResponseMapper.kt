package co.edu.ub.annaaula.data.mapper.response

import co.edu.ub.annaaula.data.remote.response.CuentaResponse
import co.edu.ub.annaaula.data.remote.response.EstudianteIngresoResponse
import co.edu.ub.annaaula.data.remote.response.SesionResponse
import co.edu.ub.annaaula.domain.model.Cuenta
import co.edu.ub.annaaula.domain.model.EstudianteIngreso
import co.edu.ub.annaaula.domain.model.RolUsuario
import co.edu.ub.annaaula.domain.model.Sesion

/** "admin" / "docente" / "estudiante" del servidor -> RolUsuario de la app. */
fun rolDe(texto: String) = when (texto) {
    "admin" -> RolUsuario.ADMIN
    "docente" -> RolUsuario.DOCENTE
    else -> RolUsuario.ESTUDIANTE
}

fun SesionResponse.toDomain() = Sesion(
    rol = rolDe(rol),
    nombre = nombre,
    docenteId = docenteId,
    estudianteId = estudianteId,
    venceEn = venceEn
)

fun EstudianteIngresoResponse.toDomain() = EstudianteIngreso(id = id, nombre = nombre, grupoNombre = grupoNombre)

fun CuentaResponse.toDomain() = Cuenta(
    id = id,
    usuario = usuario,
    rol = rolDe(rol),
    docenteId = docenteId,
    docenteNombre = docenteNombre,
    bloqueada = bloqueado
)
