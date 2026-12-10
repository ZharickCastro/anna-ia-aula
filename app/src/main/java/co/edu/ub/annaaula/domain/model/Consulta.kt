package co.edu.ub.annaaula.domain.model

data class Consulta(
    val id: Int,
    val pregunta: String,
    val estudianteId: Int,
    val estudianteNombre: String?,
    val respuesta: String?,
    val fuentes: List<String>,
    val creadoEn: String,
    val actualizadoEn: String
) {
    val sinRespuesta: Boolean
        get() = respuesta.isNullOrBlank() || respuesta.startsWith("No encuentro esa información", true) ||
            respuesta.startsWith("La biblioteca no está disponible", true)
}

data class ConsultaInput(
    val pregunta: String,
    val estudianteId: Int
)
