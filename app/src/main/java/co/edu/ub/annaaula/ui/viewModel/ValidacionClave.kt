package co.edu.ub.annaaula.ui.viewModel

/*
 * Las mismas reglas que valida el servidor (acceso.js). Se revisan también en la app para
 * avisar antes de enviar; pero quien decide es el servidor.
 */
const val CLAVE_MINIMA = 8
private val USUARIO_VALIDO = Regex("^[a-z0-9._-]{3,30}$")

fun errorDeClave(clave: String, confirmar: String? = null): String? = when {
    clave.length < CLAVE_MINIMA -> "La contraseña debe tener al menos $CLAVE_MINIMA caracteres"
    clave.length > 128 -> "La contraseña admite hasta 128 caracteres"
    confirmar != null && clave != confirmar -> "Las contraseñas no coinciden"
    else -> null
}

fun errorDeUsuario(usuario: String): String? =
    if (USUARIO_VALIDO.matches(usuario.trim().lowercase())) null
    else "El usuario debe tener de 3 a 30 letras minúsculas, números, punto, guion o guion bajo"
