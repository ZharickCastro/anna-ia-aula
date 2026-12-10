package co.edu.ub.annaaula.data.local

import android.content.Context
import dagger.hilt.android.qualifiers.ApplicationContext
import javax.inject.Inject
import javax.inject.Singleton
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.asSharedFlow

@Singleton
class SesionLocal @Inject constructor(@ApplicationContext context: Context) {

    private val preferencias = context.getSharedPreferences("sesion_anna", Context.MODE_PRIVATE)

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
