package co.edu.ub.annaaula.ui.viewModel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import co.edu.ub.annaaula.data.remote.mensajeUsuario
import co.edu.ub.annaaula.ui.state.EstadoMisTareas
import co.edu.ub.annaaula.domain.usercase.ListarTareasUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject



@HiltViewModel
class MisTareasViewModel @Inject constructor(private val listar: ListarTareasUseCase) : ViewModel() {
    private val datos = MutableStateFlow(EstadoMisTareas())
    val estado = datos.asStateFlow()

    fun cargar(id: Int) = viewModelScope.launch {
        datos.value = EstadoMisTareas()
        datos.value = try {
            EstadoMisTareas(listar(mapOf("estudianteId" to id.toString())), cargando = false)
        } catch (e: Exception) {
            EstadoMisTareas(cargando = false, error = e.mensajeUsuario())
        }
    }
}
