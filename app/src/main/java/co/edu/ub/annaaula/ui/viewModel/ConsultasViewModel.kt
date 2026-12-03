package co.edu.ub.annaaula.ui.viewModel

import co.edu.ub.annaaula.domain.model.Consulta
import co.edu.ub.annaaula.domain.model.ConsultaInput
import co.edu.ub.annaaula.domain.usecase.consultas.ActualizarConsultaUseCase
import co.edu.ub.annaaula.domain.usecase.consultas.CrearConsultaUseCase
import co.edu.ub.annaaula.domain.usecase.consultas.EliminarConsultaUseCase
import co.edu.ub.annaaula.domain.usecase.consultas.ListarConsultasUseCase
import co.edu.ub.annaaula.domain.usecase.consultas.ObtenerConsultaUseCase
import co.edu.ub.annaaula.domain.usecase.estudiantes.ListarEstudiantesUseCase
import co.edu.ub.annaaula.state.CampoForm
import co.edu.ub.annaaula.state.Opcion
import co.edu.ub.annaaula.state.TipoCampo
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject

/**
 * ViewModel del módulo Consultas a Anna: CRUD completo contra /api/v1/consultas.
 * Hereda de CrudViewModel (la lógica común de cargar, buscar, guardar y eliminar)
 * y aquí solo se dice lo propio de este módulo.
 */
@HiltViewModel
class ConsultasViewModel @Inject constructor(
    private val listarConsultas: ListarConsultasUseCase,
    private val obtenerConsulta: ObtenerConsultaUseCase,
    private val crearConsulta: CrearConsultaUseCase,
    private val actualizarConsulta: ActualizarConsultaUseCase,
    private val eliminarConsulta: EliminarConsultaUseCase,
    private val listarEstudiantes: ListarEstudiantesUseCase
) : CrudViewModel<Consulta>() {

    // 1) Campos del formulario de crear / editar (qué se pide y de qué tipo).
    override val campos = listOf(
        CampoForm("pregunta", "Pregunta", TipoCampo.TEXTO_LARGO, requerido = true),
        CampoForm("estudianteId", "Estudiante", TipoCampo.FK, requerido = true)
    )

    override val textoGuardando = "Anna está buscando en la biblioteca y escribiendo la respuesta... puede tardar hasta un minuto."

    // 2) Las 5 operaciones CRUD: cada una llama a su caso de uso (y este a la API).
    override suspend fun listar(busqueda: String) =
        listarConsultas(if (busqueda.isBlank()) emptyMap() else mapOf("q" to busqueda))

    override suspend fun obtener(id: Int) = obtenerConsulta(id)

    override suspend fun crear(valores: Map<String, String>) = crearConsulta(aInput(valores))

    override suspend fun actualizar(id: Int, valores: Map<String, String>) = actualizarConsulta(id, aInput(valores))

    override suspend fun eliminarRegistro(id: Int) = eliminarConsulta(id)

    // 3) Pasa lo escrito en el formulario (texto) al modelo que se envía al servidor.
    private fun aInput(valores: Map<String, String>) = ConsultaInput(
        pregunta = valores.texto("pregunta"),
        estudianteId = valores.entero("estudianteId")
    )

    // 4) Cómo se muestra un registro: en la lista, en el título y en las filas del detalle.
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

    // 5) Al editar: llena el formulario con los datos que ya tiene el registro.
    override fun valoresDe(item: Consulta) = mapOf(
        "pregunta" to item.pregunta,
        "estudianteId" to item.estudianteId.toString()
    )

    // Selectores: registros reales de los otros módulos.
    // 6) Opciones de los selectores de llave foránea, leídas de los otros módulos.
    override suspend fun opcionesFormulario() = mapOf(
        "estudianteId" to listarEstudiantes().map { Opcion(it.id, it.nombre) }
    )
}
