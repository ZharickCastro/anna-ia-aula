package co.edu.ub.annaaula.ui.viewModel

import co.edu.ub.annaaula.domain.model.Materia
import co.edu.ub.annaaula.domain.model.MateriaInput
import co.edu.ub.annaaula.domain.usecase.materias.ActualizarMateriaUseCase
import co.edu.ub.annaaula.domain.usecase.materias.CrearMateriaUseCase
import co.edu.ub.annaaula.domain.usecase.materias.EliminarMateriaUseCase
import co.edu.ub.annaaula.domain.usecase.materias.ListarMateriasUseCase
import co.edu.ub.annaaula.domain.usecase.materias.ObtenerMateriaUseCase
import co.edu.ub.annaaula.domain.usecase.tareas.ListarTareasUseCase
import co.edu.ub.annaaula.state.CampoForm
import co.edu.ub.annaaula.state.SeccionRelacionada
import co.edu.ub.annaaula.state.TipoCampo
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject

/**
 * ViewModel del módulo Materias: CRUD completo contra /api/v1/materias.
 * Hereda de CrudViewModel (la lógica común de cargar, buscar, guardar y eliminar)
 * y aquí solo se dice lo propio de este módulo.
 */
@HiltViewModel
class MateriasViewModel @Inject constructor(
    private val listarMaterias: ListarMateriasUseCase,
    private val obtenerMateria: ObtenerMateriaUseCase,
    private val crearMateria: CrearMateriaUseCase,
    private val actualizarMateria: ActualizarMateriaUseCase,
    private val eliminarMateria: EliminarMateriaUseCase,
    private val listarTareas: ListarTareasUseCase
) : CrudViewModel<Materia>() {

    // 1) Campos del formulario de crear / editar (qué se pide y de qué tipo).
    override val campos = listOf(
        CampoForm("nombre", "Nombre", TipoCampo.TEXTO, requerido = true),
        CampoForm("descripcion", "Descripción", TipoCampo.TEXTO_LARGO)
    )

    // 2) Las 5 operaciones CRUD: cada una llama a su caso de uso (y este a la API).
    override suspend fun listar(busqueda: String) =
        listarMaterias(if (busqueda.isBlank()) emptyMap() else mapOf("q" to busqueda))

    override suspend fun obtener(id: Int) = obtenerMateria(id)

    override suspend fun crear(valores: Map<String, String>) = crearMateria(aInput(valores))

    override suspend fun actualizar(id: Int, valores: Map<String, String>) = actualizarMateria(id, aInput(valores))

    override suspend fun eliminarRegistro(id: Int) = eliminarMateria(id)

    // 3) Pasa lo escrito en el formulario (texto) al modelo que se envía al servidor.
    private fun aInput(valores: Map<String, String>) = MateriaInput(
        nombre = valores.texto("nombre"),
        descripcion = valores.textoONulo("descripcion")
    )

    // 4) Cómo se muestra un registro: en la lista, en el título y en las filas del detalle.
    override fun idDe(item: Materia) = item.id
    override fun resumen(item: Materia) = item.resumen()
    override fun tituloDe(item: Materia) = item.nombre

    override fun filas(item: Materia) = listOf(
        "Nombre" to item.nombre,
        "Descripción" to item.descripcion.orEmpty(),
        "Creado" to item.creadoEn.soloFecha(),
        "Actualizado" to item.actualizadoEn.soloFecha()
    )

    // 5) Al editar: llena el formulario con los datos que ya tiene el registro.
    override fun valoresDe(item: Materia) = mapOf(
        "nombre" to item.nombre,
        "descripcion" to item.descripcion.orEmpty()
    )

    // Lo que depende de este registro (por eso el servidor no deja borrarlo mientras exista).
    override suspend fun relacionados(id: Int) = listOf(
        SeccionRelacionada("Tareas", "tareas", listarTareas(mapOf("materiaId" to id.toString())).map { it.resumen() })
    )
}
