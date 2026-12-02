package co.edu.ub.annaaula.data.remote.request

import com.google.gson.annotations.SerializedName

/** Cuerpo (JSON) que la app envía en POST y PUT /api/v1/grupos. */
data class GrupoRequest(
    @SerializedName("nombre") val nombre: String,
    @SerializedName("jornada") val jornada: String,
    @SerializedName("anio") val anio: Int,
    @SerializedName("escuelaId") val escuelaId: Int,
    @SerializedName("docenteId") val docenteId: Int
)
