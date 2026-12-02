package co.edu.ub.annaaula.ui.viewModel

import co.edu.ub.annaaula.domain.model.Escuela
import co.edu.ub.annaaula.domain.model.EscuelaInput
import co.edu.ub.annaaula.domain.usecase.docentes.ListarDocentesUseCase
import co.edu.ub.annaaula.domain.usecase.escuelas.ActualizarEscuelaUseCase
import co.edu.ub.annaaula.domain.usecase.escuelas.CrearEscuelaUseCase
import co.edu.ub.annaaula.domain.usecase.escuelas.EliminarEscuelaUseCase
import co.edu.ub.annaaula.domain.usecase.escuelas.ListarEscuelasUseCase
import co.edu.ub.annaaula.domain.usecase.escuelas.ObtenerEscuelaUseCase
import co.edu.ub.annaaula.domain.usecase.grupos.ListarGruposUseCase
import co.edu.ub.annaaula.state.CampoForm
import co.edu.ub.annaaula.state.SeccionRelacionada
import co.edu.ub.annaaula.state.TipoCampo
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject

/**
 * ViewModel del módulo Escuelas: CRUD completo contra /api/v1/escuelas.
 * Hereda de CrudViewModel (la lógica común de cargar, buscar, guardar y eliminar)
 * y aquí solo se dice lo propio de este módulo.
 */
@HiltViewModel
class EscuelasViewModel @Inject constructor(
    private val listarEscuelas: ListarEscuelasUseCase,
    private val obtenerEscuela: ObtenerEscuelaUseCase,
    private val crearEscuela: CrearEscuelaUseCase,
    private val actualizarEscuela: ActualizarEscuelaUseCase,
    private val eliminarEscuela: EliminarEscuelaUseCase,
    private val listarDocentes: ListarDocentesUseCase,
    private val listarGrupos: ListarGruposUseCase
) : CrudViewModel<Escuela>() {

    // 1) Campos del formulario de crear / editar (qué se pide y de qué tipo).
    override val campos = listOf(
        CampoForm("nombre", "Nombre", TipoCampo.TEXTO, requerido = true),
        CampoForm("municipio", "Municipio", TipoCampo.OPCION, requerido = true, opciones = listOf("Uribia", "Manaure", "Maicao", "Riohacha", "Otro")),
        CampoForm("rancheria", "Ranchería", TipoCampo.TEXTO)
    )

    // 2) Las 5 operaciones CRUD: cada una llama a su caso de uso (y este a la API).
    override suspend fun listar(busqueda: String) =
        listarEscuelas(if (busqueda.isBlank()) emptyMap() else mapOf("q" to busqueda))

    override suspend fun obtener(id: Int) = obtenerEscuela(id)

    override suspend fun crear(valores: Map<String, String>) = crearEscuela(aInput(valores))

    override suspend fun actualizar(id: Int, valores: Map<String, String>) = actualizarEscuela(id, aInput(valores))

    override suspend fun eliminarRegistro(id: Int) = eliminarEscuela(id)

    // 3) Pasa lo escrito en el formulario (texto) al modelo que se envía al servidor.
    private fun aInput(valores: Map<String, String>) = EscuelaInput(
        nombre = valores.texto("nombre"),
        municipio = valores.texto("municipio"),
        rancheria = valores.textoONulo("rancheria")
    )

    // 4) Cómo se muestra un registro: en la lista, en el título y en las filas del detalle.
    override fun idDe(item: Escuela) = item.id
    override fun resumen(item: Escuela) = item.resumen()
    override fun tituloDe(item: Escuela) = item.nombre

    override fun filas(item: Escuela) = listOf(
        "Nombre" to item.nombre,
        "Municipio" to item.municipio,
        "Ranchería" to item.rancheria.orEmpty(),
        "Creado" to item.creadoEn.soloFecha(),
        "Actualizado" to item.actualizadoEn.soloFecha()
    )

    // 5) Al editar: llena el formulario con los datos que ya tiene el registro.
    override fun valoresDe(item: Escuela) = mapOf(
        "nombre" to item.nombre,
        "municipio" to item.municipio,
        "rancheria" to item.rancheria.orEmpty()
    )

    // Lo que depende de este registro (por eso el servidor no deja borrarlo mientras exista).
    override suspend fun relacionados(id: Int) = listOf(
        SeccionRelacionada("Docentes", "docentes", listarDocentes(mapOf("escuelaId" to id.toString())).map { it.resumen() }),
        SeccionRelacionada("Grupos", "grupos", listarGrupos(mapOf("escuelaId" to id.toString())).map { it.resumen() })
    )
}
