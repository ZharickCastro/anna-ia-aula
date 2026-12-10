package co.edu.ub.annaaula.data.remote.request

import com.google.gson.annotations.SerializedName

data class EscuelaRequest(
    @SerializedName("nombre") val nombre: String,
    @SerializedName("municipio") val municipio: String,
    @SerializedName("rancheria") val rancheria: String?
)
