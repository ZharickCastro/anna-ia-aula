package co.edu.ub.annaaula

import android.app.Application
import dagger.hilt.android.HiltAndroidApp

/**
 * Clase que arranca primero al abrir la app. @HiltAndroidApp enciende Hilt, el que
 * "conecta" las piezas: API -> repositorio -> casos de uso -> ViewModel.
 * Se registra en AndroidManifest.xml (android:name=".AnnaAulaApplication").
 */
@HiltAndroidApp
class AnnaAulaApplication : Application()
