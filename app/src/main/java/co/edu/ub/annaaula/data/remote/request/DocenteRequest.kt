package co.edu.ub.annaaula.data.remote.request

import com.google.gson.annotations.SerializedName

/** Cuerpo (JSON) que la app envía en POST y PUT /api/v1/docentes. */
data class DocenteRequest(
    @SerializedName("nombre") val nombre: String,
    @SerializedName("documento") val documento: String,
    @SerializedName("telefono") val telefono: String?,
    @SerializedName("especialidad") val especialidad: String?,
    @SerializedName("escuelaId") val escuelaId: Int
)
