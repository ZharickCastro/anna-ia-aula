package co.edu.ub.annaaula.modulos

import co.edu.ub.annaaula.core.ui.InfoModulo

/** Los 7 módulos de la app (mismo orden y rutas que la API del servidor). */
object Modulos {
    val escuelas = InfoModulo(ruta = "escuelas", titulo = "Escuelas", singular = "escuela", descripcion = "Centros etnoeducativos de La Guajira", femenino = true)
    val docentes = InfoModulo(ruta = "docentes", titulo = "Docentes", singular = "docente", descripcion = "Docentes y la escuela donde trabajan")
    val grupos = InfoModulo(ruta = "grupos", titulo = "Grupos", singular = "grupo", descripcion = "Cursos por escuela, jornada y director")
    val estudiantes = InfoModulo(ruta = "estudiantes", titulo = "Estudiantes", singular = "estudiante", descripcion = "Estudiantes y su grupo")
    val materias = InfoModulo(ruta = "materias", titulo = "Materias", singular = "materia", descripcion = "Áreas de estudio", femenino = true)
    val tareas = InfoModulo(ruta = "tareas", titulo = "Tareas", singular = "tarea", descripcion = "Tareas de cada estudiante por materia", femenino = true)
    val consultas = InfoModulo(ruta = "consultas", titulo = "Consultas a Anna", singular = "consulta", descripcion = "Preguntas a Anna IA y sus respuestas", femenino = true)

    val todos = listOf(escuelas, docentes, grupos, estudiantes, materias, tareas, consultas)
}
