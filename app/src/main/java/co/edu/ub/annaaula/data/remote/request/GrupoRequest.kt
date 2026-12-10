package co.edu.ub.annaaula.data.remote.request

import com.google.gson.annotations.SerializedName

data class GrupoRequest(
    @SerializedName("nombre") val nombre: String,
    @SerializedName("jornada") val jornada: String,
    @SerializedName("anio") val anio: Int,
    @SerializedName("escuelaId") val escuelaId: Int,
    @SerializedName("docenteId") val docenteId: Int
)
