package co.edu.ub.annaaula.navigation

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.MenuBook
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.Assignment
import androidx.compose.material.icons.filled.Groups
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.School
import androidx.compose.material.icons.filled.Badge
import co.edu.ub.annaaula.R

/**
 * Los 7 módulos de la app (mismo orden y rutas que la API del servidor).
 * Cada uno tiene su ilustración (R.drawable...) y su ícono de Material, como en la galería
 * de fotos vista en clase: las imágenes viven en res/drawable-nodpi y se muestran con
 * Image(painterResource(...)).
 */
object Modulos {
    val escuelas = InfoModulo(
        ruta = "escuelas", titulo = "Escuelas", singular = "escuela",
        descripcion = "Centros etnoeducativos de La Guajira",
        imagen = R.drawable.img_rancheria, icono = Icons.Filled.School, femenino = true
    )
    val docentes = InfoModulo(
        ruta = "docentes", titulo = "Docentes", singular = "docente",
        descripcion = "Docentes y la escuela donde trabajan",
        imagen = R.drawable.img_historia, icono = Icons.Filled.Badge
    )
    val grupos = InfoModulo(
        ruta = "grupos", titulo = "Grupos", singular = "grupo",
        descripcion = "Cursos por escuela, jornada y director",
        imagen = R.drawable.img_geografia, icono = Icons.Filled.Groups
    )
    val estudiantes = InfoModulo(
        ruta = "estudiantes", titulo = "Estudiantes", singular = "estudiante",
        descripcion = "Estudiantes y su grupo",
        imagen = R.drawable.img_literatura, icono = Icons.Filled.Person
    )
    val materias = InfoModulo(
        ruta = "materias", titulo = "Materias", singular = "materia",
        descripcion = "Áreas de estudio",
        imagen = R.drawable.img_ciencias, icono = Icons.AutoMirrored.Filled.MenuBook, femenino = true
    )
    val tareas = InfoModulo(
        ruta = "tareas", titulo = "Tareas", singular = "tarea",
        descripcion = "Tareas de cada estudiante por materia",
        imagen = R.drawable.img_matematicas, icono = Icons.Filled.Assignment, femenino = true
    )
    val consultas = InfoModulo(
        ruta = "consultas", titulo = "Consultas a Anna", singular = "consulta",
        descripcion = "Pregúntale a Anna IA: responde con la biblioteca offline de la escuela",
        imagen = R.drawable.anna_avatar, icono = Icons.Filled.AutoAwesome, femenino = true
    )

    val todos = listOf(escuelas, docentes, grupos, estudiantes, materias, tareas, consultas)

    /** Busca un módulo por su ruta ("docentes" -> Modulos.docentes). */
    fun porRuta(ruta: String) = todos.first { it.ruta == ruta }
}
