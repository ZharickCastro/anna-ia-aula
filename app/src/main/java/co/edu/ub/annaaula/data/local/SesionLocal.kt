package co.edu.ub.annaaula.data.local

import android.content.Context
import dagger.hilt.android.qualifiers.ApplicationContext
import javax.inject.Inject
import javax.inject.Singleton
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.asSharedFlow

/**
 * Guarda en el celular el token de la sesión (SharedPreferences), para no pedir la contraseña
 * cada vez que se abre la app. Solo se guarda el token, NUNCA la contraseña.
 * Si el servidor responde 401 (sesión vencida o cerrada), se borra y se avisa por [vencida].
 */
@Singleton
class SesionLocal @Inject constructor(@ApplicationContext context: Context) {

    private val preferencias = context.getSharedPreferences("sesion_anna", Context.MODE_PRIVATE)

    // Copia en memoria: el interceptor la lee en cada petición.
    @Volatile
    var token: String? = preferencias.getString(CLAVE_TOKEN, null)
        private set

    private val _vencida = MutableSharedFlow<Unit>(extraBufferCapacity = 1)
    val vencida = _vencida.asSharedFlow()

    @Synchronized
    fun guardar(nuevo: String) {
        token = nuevo
        preferencias.edit().putString(CLAVE_TOKEN, nuevo).apply()
    }

    @Synchronized
    fun retirarToken(): String? {
        val anterior = token
        token = null
        preferencias.edit().remove(CLAVE_TOKEN).apply()
        return anterior
    }

    /** El servidor rechazó el token: se borra y la app vuelve a la pantalla de ingreso. */
    @Synchronized
    fun marcarVencida(tokenRechazado: String) {
        if (token != tokenRechazado) return
        retirarToken()
        _vencida.tryEmit(Unit)
    }

    private companion object {
        const val CLAVE_TOKEN = "token"
    }
}
