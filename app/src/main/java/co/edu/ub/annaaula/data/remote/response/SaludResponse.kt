package co.edu.ub.annaaula.data.remote.response

/** JSON de GET /health: { "kiwix": true, "ollama": true } */
data class SaludResponse(
    val kiwix: Boolean?,   // biblioteca offline (Wikipedia en Kiwix)
    val ollama: Boolean?   // el modelo de Anna IA
)
