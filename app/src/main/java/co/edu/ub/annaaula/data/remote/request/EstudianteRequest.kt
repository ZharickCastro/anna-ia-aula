package co.edu.ub.annaaula.data.remote.request

import com.google.gson.annotations.SerializedName

data class EstudianteRequest(
    @SerializedName("nombre") val nombre: String,
    @SerializedName("documento") val documento: String,
    @SerializedName("fechaNacimiento") val fechaNacimiento: String?,
    @SerializedName("acudiente") val acudiente: String?,
    @SerializedName("grupoId") val grupoId: Int
)
