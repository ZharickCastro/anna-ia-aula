package co.edu.ub.annaaula.data.remote.request

import com.google.gson.annotations.SerializedName

data class DocenteRequest(
    @SerializedName("nombre") val nombre: String,
    @SerializedName("documento") val documento: String,
    @SerializedName("telefono") val telefono: String?,
    @SerializedName("especialidad") val especialidad: String?,
    @SerializedName("escuelaId") val escuelaId: Int
)
