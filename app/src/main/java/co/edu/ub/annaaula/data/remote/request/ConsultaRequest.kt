package co.edu.ub.annaaula.data.remote.request

import com.google.gson.annotations.SerializedName

/** Cuerpo (JSON) que la app envía en POST y PUT /api/v1/consultas. */
data class ConsultaRequest(
    @SerializedName("pregunta") val pregunta: String,
    @SerializedName("estudianteId") val estudianteId: Int
)
