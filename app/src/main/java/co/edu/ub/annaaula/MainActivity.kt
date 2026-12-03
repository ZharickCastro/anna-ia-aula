package co.edu.ub.annaaula

import android.graphics.Color
import android.os.Bundle
import androidx.activity.SystemBarStyle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import co.edu.ub.annaaula.navigation.AppNavigation
import co.edu.ub.annaaula.ui.theme.MyApplicationTheme
import dagger.hilt.android.AndroidEntryPoint

/**
 * Única pantalla (Activity) de la app: aplica el tema de Anna IA y le entrega el control
 * a AppNavigation, que decide qué pantalla de Compose se ve.
 * @AndroidEntryPoint permite que Hilt entregue los ViewModels a las pantallas.
 */
@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        // Íconos de la barra de estado en blanco, porque la barra superior de la app es naranja.
        enableEdgeToEdge(statusBarStyle = SystemBarStyle.dark(Color.TRANSPARENT))
        setContent {
            // Siempre en modo claro: el diseño del aula usa fondos de arena y tarjetas blancas.
            MyApplicationTheme(darkTheme = false) {
                AppNavigation()
            }
        }
    }
}
