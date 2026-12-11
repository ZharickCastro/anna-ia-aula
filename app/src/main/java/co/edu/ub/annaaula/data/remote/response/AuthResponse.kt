package co.edu.ub.annaaula.data.remote.response

import com.google.gson.annotations.SerializedName

/** Sesión que devuelve el servidor. El token solo viene al ingresar. */
data class SesionResponse(
    @SerializedName("token") val token: String?,
    @SerializedName("rol") val rol: String,
    @SerializedName("nombre") val nombre: String,
    @SerializedName("docenteId") val docenteId: Int?,
    @SerializedName("estudianteId") val estudianteId: Int?,
    @SerializedName("venceEn") val venceEn: String
)

/** GET /api/v1/auth/estudiantes */
data class EstudianteIngresoResponse(
    @SerializedName("id") val id: Int,
    @SerializedName("nombre") val nombre: String,
    @SerializedName("grupoNombre") val grupoNombre: String?
)

/** Cuenta de docente o administrador (sin contraseña: nunca sale del servidor). */
data class CuentaResponse(
    @SerializedName("id") val id: Int,
    @SerializedName("usuario") val usuario: String,
    @SerializedName("rol") val rol: String,
    @SerializedName("docenteId") val docenteId: Int?,
    @SerializedName("docenteNombre") val docenteNombre: String?,
    @SerializedName("bloqueado") val bloqueado: Boolean
)
