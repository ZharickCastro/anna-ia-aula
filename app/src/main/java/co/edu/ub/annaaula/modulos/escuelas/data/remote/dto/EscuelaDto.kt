package co.edu.ub.annaaula.modulos.escuelas.data.remote.dto

import com.google.gson.annotations.SerializedName

// DTOs: la forma EXACTA del JSON de /api/v1/escuelas.

data class EscuelaDto(
    @SerializedName("id") val id: Int? = null,
    @SerializedName("nombre") val nombre: String? = null,
    @SerializedName("municipio") val municipio: String? = null,
    @SerializedName("rancheria") val rancheria: String? = null,
    @SerializedName("creadoEn") val creadoEn: String? = null,
    @SerializedName("actualizadoEn") val actualizadoEn: String? = null
)

data class EscuelaRequest(
    @SerializedName("nombre") val nombre: String,
    @SerializedName("municipio") val municipio: String,
    @SerializedName("rancheria") val rancheria: String?
)
