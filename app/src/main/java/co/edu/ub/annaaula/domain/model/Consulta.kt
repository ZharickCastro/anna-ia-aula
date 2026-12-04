package co.edu.ub.annaaula.domain.model

/** Registro del módulo consultas, tal como lo guarda el servidor (tabla consultas). */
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

/** Lo que se envía al crear o editar (POST y PUT). */
data class ConsultaInput(
    val pregunta: String,
    val estudianteId: Int
)
