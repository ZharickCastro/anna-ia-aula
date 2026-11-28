# Anna IA Aula

App Android (Kotlin + Jetpack Compose) para gestionar el aula de los centros etnoeducativos de La Guajira.
Es parte del proyecto **Ecosistema Anna IA** y usa el mismo servidor local de la escuela
([annaia-project](https://github.com/ZharickCastro/annaia-project)), sin internet.

## Módulos (CRUD completo, datos reales en SQLite)

| Módulo | Se relaciona con |
|---|---|
| Escuelas | tiene docentes y grupos |
| Docentes | pertenece a una escuela |
| Grupos | pertenece a una escuela y tiene un docente director |
| Estudiantes | pertenece a un grupo |
| Materias | se usa en las tareas |
| Tareas | pertenece a un estudiante, una materia y un docente |
| Consultas a Anna | pertenece a un estudiante; el servidor le pregunta a Anna IA y guarda la respuesta |

Cada módulo tiene un endpoint por operación en el servidor (`GET /api/v1/<modulo>`, `GET /api/v1/<modulo>/{id}`,
`POST`, `PUT` y `DELETE`) y en la app: lista con búsqueda, detalle con sus registros relacionados, formulario
para crear y editar, y eliminar (el servidor no deja borrar algo que esté en uso).

## Arquitectura

Igual que CampusApp: capas `data` / `domain` / `ui`, Hilt, Retrofit y casos de uso. Cada módulo vive en
`modulos/<modulo>/` con su modelo, repositorio, los 5 casos de uso (Listar, Obtener, Crear, Actualizar,
Eliminar), API, DTOs, mapper, módulo de Hilt y ViewModel. Lo común está en `core/`.

## Cómo correrla

1. Encender el servidor de Anna IA en el PC (`node server.js`, puerto 3000).
2. Abrir este proyecto en Android Studio y correrlo en el emulador: la app usa `http://10.0.2.2:3000/`.
3. En un celular físico: cambiar `BASE_URL` en `core/network/NetworkModule.kt` por la IP del PC y agregarla
   en `res/xml/network_security_config.xml`.

## Ramas

- `main`: versión estable para entregar.
- `develop`: integración del equipo. Cada cambio va en su rama `feature/...` y entra a `develop` por pull request.
