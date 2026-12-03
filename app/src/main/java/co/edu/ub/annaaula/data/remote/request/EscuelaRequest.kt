package co.edu.ub.annaaula.data.remote.request

import com.google.gson.annotations.SerializedName

/** Cuerpo (JSON) que la app envía en POST y PUT /api/v1/escuelas. */
data class EscuelaRequest(
    @SerializedName("nombre") val nombre: String,
    @SerializedName("municipio") val municipio: String,
    @SerializedName("rancheria") val rancheria: String?
)
