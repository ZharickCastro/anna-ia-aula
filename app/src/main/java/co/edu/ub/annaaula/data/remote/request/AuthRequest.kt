package co.edu.ub.annaaula.data.remote.request

import com.google.gson.annotations.SerializedName

/** POST /api/v1/auth/login: el docente entra con usuario y contraseña. */
data class LoginRequest(
    @SerializedName("usuario") val usuario: String,
    @SerializedName("clave") val clave: String
)

/** POST /api/v1/auth/estudiante: el estudiante entra eligiendo su nombre. */
data class IngresoEstudianteRequest(
    @SerializedName("estudianteId") val estudianteId: Int
)

/** PUT /api/v1/auth/clave: el docente cambia su propia contraseña. */
data class CambiarClaveRequest(
    @SerializedName("actual") val actual: String,
    @SerializedName("nueva") val nueva: String
)

/** POST /api/v1/auth/usuarios: el administrador crea la cuenta de un docente. */
data class CuentaRequest(
    @SerializedName("usuario") val usuario: String,
    @SerializedName("clave") val clave: String,
    @SerializedName("rol") val rol: String,
    @SerializedName("docenteId") val docenteId: Int
)

/** PUT /api/v1/auth/usuarios/{id}/clave: el administrador restablece una contraseña. */
data class RestablecerClaveRequest(
    @SerializedName("clave") val clave: String
)
