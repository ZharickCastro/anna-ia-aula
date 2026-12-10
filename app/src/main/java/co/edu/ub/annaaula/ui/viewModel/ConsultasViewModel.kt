package co.edu.ub.annaaula.ui.viewModel

import co.edu.ub.annaaula.domain.model.Consulta
import co.edu.ub.annaaula.domain.model.ConsultaInput
import co.edu.ub.annaaula.domain.usercase.ActualizarConsultaUseCase
import co.edu.ub.annaaula.domain.usercase.CrearConsultaUseCase
import co.edu.ub.annaaula.domain.usercase.EliminarConsultaUseCase
import co.edu.ub.annaaula.domain.usercase.ListarConsultasUseCase
import co.edu.ub.annaaula.domain.usercase.ObtenerConsultaUseCase
import co.edu.ub.annaaula.domain.usercase.ListarEstudiantesUseCase
import co.edu.ub.annaaula.ui.state.CampoForm
import co.edu.ub.annaaula.ui.state.Opcion
import co.edu.ub.annaaula.ui.state.TipoCampo
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject

@HiltViewModel
class ConsultasViewModel @Inject constructor(
    private val listarConsultas: ListarConsultasUseCase,
    private val obtenerConsulta: ObtenerConsultaUseCase,
    private val crearConsulta: CrearConsultaUseCase,
    private val actualizarConsulta: ActualizarConsultaUseCase,
    private val eliminarConsulta: EliminarConsultaUseCase,
    private val listarEstudiantes: ListarEstudiantesUseCase
) : CrudViewModel<Consulta>() {

    override val campos = listOf(
        CampoForm("pregunta", "Pregunta", TipoCampo.TEXTO_LARGO, requerido = true),
        CampoForm("estudianteId", "Estudiante", TipoCampo.FK, requerido = true)
    )

    override val textoGuardando = "Anna está buscando en la biblioteca y escribiendo la respuesta... puede tardar hasta un minuto."

    override suspend fun listar(busqueda: String) =
        listarConsultas(if (busqueda.isBlank()) emptyMap() else mapOf("q" to busqueda))

    override suspend fun obtener(id: Int) = obtenerConsulta(id)

    override suspend fun crear(valores: Map<String, String>) = crearConsulta(aInput(valores))

    override suspend fun actualizar(id: Int, valores: Map<String, String>) = actualizarConsulta(id, aInput(valores))

    override suspend fun eliminarRegistro(id: Int) = eliminarConsulta(id)

    private fun aInput(valores: Map<String, String>) = ConsultaInput(
        pregunta = valores.texto("pregunta"),
        estudianteId = valores.entero("estudianteId")
    )

    override fun idDe(item: Consulta) = item.id
    override fun resumen(item: Consulta) = item.resumen()
    override fun tituloDe(item: Consulta) = item.pregunta

    override fun filas(item: Consulta) = listOf(
        "Pregunta" to item.pregunta,
        "Estudiante" to item.estudianteNombre.orEmpty(),
        "Respuesta de Anna" to item.respuesta.orEmpty(),
        "Fuentes" to item.fuentes.joinToString(", ").ifEmpty { "Sin fuentes" },
        "Creado" to item.creadoEn.soloFecha(),
        "Actualizado" to item.actualizadoEn.soloFecha()
    )

    override fun valoresDe(item: Consulta) = mapOf(
        "pregunta" to item.pregunta,
        "estudianteId" to item.estudianteId.toString()
    )

    override suspend fun opcionesFormulario() = mapOf(
        "estudianteId" to listarEstudiantes().map { Opcion(it.id, it.nombre) }
    )
}
