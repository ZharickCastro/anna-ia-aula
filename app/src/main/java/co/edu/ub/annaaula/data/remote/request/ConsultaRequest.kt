package co.edu.ub.annaaula.data.remote.request

import com.google.gson.annotations.SerializedName

data class ConsultaRequest(
    @SerializedName("pregunta") val pregunta: String,
    @SerializedName("estudianteId") val estudianteId: Int
)
