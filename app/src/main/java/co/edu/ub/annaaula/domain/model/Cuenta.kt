package co.edu.ub.annaaula.domain.model

data class Cuenta(
    val id: Int,
    val usuario: String,
    val rol: RolUsuario,
    val docenteId: Int?,
    val docenteNombre: String?,
    val bloqueada: Boolean
)

data class CuentaInput(
    val usuario: String,
    val clave: String,
    val docenteId: Int
)
