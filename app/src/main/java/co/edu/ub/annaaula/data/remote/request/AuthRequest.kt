package co.edu.ub.annaaula.data.remote.request

import com.google.gson.annotations.SerializedName

data class LoginRequest(
    @SerializedName("usuario") val usuario: String,
    @SerializedName("clave") val clave: String
)

data class IngresoEstudianteRequest(
    @SerializedName("estudianteId") val estudianteId: Int
)

data class CambiarClaveRequest(
    @SerializedName("actual") val actual: String,
    @SerializedName("nueva") val nueva: String
)

data class CuentaRequest(
    @SerializedName("usuario") val usuario: String,
    @SerializedName("clave") val clave: String,
    @SerializedName("rol") val rol: String,
    @SerializedName("docenteId") val docenteId: Int
)

data class RestablecerClaveRequest(
    @SerializedName("clave") val clave: String
)
