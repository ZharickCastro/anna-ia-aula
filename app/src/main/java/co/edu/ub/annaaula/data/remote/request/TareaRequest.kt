package co.edu.ub.annaaula.data.remote.request

import com.google.gson.annotations.SerializedName

/** Cuerpo (JSON) que la app envía en POST y PUT /api/v1/tareas. */
data class TareaRequest(
    @SerializedName("titulo") val titulo: String,
    @SerializedName("descripcion") val descripcion: String?,
    @SerializedName("fechaEntrega") val fechaEntrega: String,
    @SerializedName("estado") val estado: String,
    @SerializedName("nota") val nota: Double?,
    @SerializedName("estudianteId") val estudianteId: Int,
    @SerializedName("materiaId") val materiaId: Int,
    @SerializedName("docenteId") val docenteId: Int
)
