package co.edu.ub.annaaula.domain.model

/** Cuenta para ingresar con contraseña (docente o administrador). La contraseña nunca sale del servidor. */
data class Cuenta(
    val id: Int,
    val usuario: String,
    val rol: RolUsuario,
    val docenteId: Int?,
    val docenteNombre: String?,
    val bloqueada: Boolean
)

/** Lo que se envía al crear una cuenta de docente. */
data class CuentaInput(
    val usuario: String,
    val clave: String,
    val docenteId: Int
)
