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

## Arquitectura: estructura por carpetas (capas)

Usa la misma estructura de carpetas que vimos en clase (proyecto Academia, COM29): el código se separa por
**capas** y dentro de cada capa hay un archivo por módulo. Paquete base: `co.edu.ub.annaaula`.

```
co/edu/ub/annaaula/
├── AnnaAulaApplication.kt      Arranca Hilt (@HiltAndroidApp)
├── MainActivity.kt             Única Activity: aplica el tema y abre AppNavigation
│
├── data/                       CAPA DE DATOS: habla con el servidor de Anna IA
│   ├── remote/                 APIs de Retrofit (EscuelaApi, DocenteApi...) y Errores.kt
│   │   ├── request/            JSON que la app ENVÍA (POST / PUT): EscuelaRequest...
│   │   └── response/           JSON que el servidor DEVUELVE: EscuelaResponse...
│   ├── mapper/
│   │   ├── request/            Modelo de la app -> Request (toRequest)
│   │   └── response/           Response -> modelo de la app (toDomain)
│   └── repository/             EscuelaRepositoryImpl...: usan la API y los mappers
│
├── domain/                     CAPA DE DOMINIO: reglas de la app, sin Android ni Retrofit
│   ├── model/                  Escuela, EscuelaInput, Docente... (los datos que usa la app)
│   ├── repository/             Interfaces: QUÉ operaciones hay (EscuelaRepository...)
│   └── usecase/<modulo>/       Un caso de uso por operación: Listar, Obtener, Crear, Actualizar, Eliminar
│
├── di/                         HILT (inyección de dependencias)
│   ├── NetworkModule.kt        Retrofit + OkHttp + una API por módulo (BASE_URL del servidor)
│   └── RepositoryModule.kt     Interfaz del repositorio -> su implementación
│
├── state/                      ESTADO de las pantallas
│   ├── CrudUiState.kt          Todo lo que una pantalla necesita para dibujarse
│   └── ModelosPantalla.kt      CampoForm, Resumen, SeccionRelacionada...
│
├── navigation/                 NAVEGACIÓN
│   ├── AppNavigation.kt        Mapa de pantallas (inicio + 7 módulos)
│   ├── NavegacionModulo.kt     Las 3 rutas de cada módulo: lista, detalle y formulario
│   └── Modulos.kt              Nombre, ruta y descripción de los 7 módulos
│
└── ui/                         CAPA DE PRESENTACIÓN (Jetpack Compose)
    ├── components/             Piezas reutilizables: barra superior, tarjetas, campos, selectores
    ├── screens/                InicioScreen, ListaScreen, DetalleScreen, FormularioScreen
    ├── theme/                  Colores de Anna IA (naranja y verde), tipografía
    └── viewModel/              CrudViewModel (lógica común) + un ViewModel por módulo
```

### Recorrido de un dato (ej. crear una escuela)

1. **Pantalla** (`FormularioScreen`): la persona llena el formulario y toca *Guardar*.
2. **ViewModel** (`EscuelasViewModel` / `CrudViewModel`): valida los campos, cambia el estado a
   "guardando" y llama al caso de uso.
3. **Caso de uso** (`CrearEscuelaUseCase`): representa la acción "crear escuela" y le pide al repositorio.
4. **Repositorio** (`EscuelaRepository` -> `EscuelaRepositoryImpl`): convierte el modelo con `toRequest()`
   y llama a la API.
5. **API** (`EscuelaApi`, Retrofit): hace `POST /api/v1/escuelas` al servidor de Anna IA, que lo guarda en SQLite.
6. **Mapper** (`toDomain()`): convierte la respuesta (`EscuelaResponse`) en el modelo `Escuela`.
7. El ViewModel actualiza el **estado** (`CrudUiState`) y Compose vuelve a dibujar la pantalla con el detalle.

**Hilt** conecta todas estas piezas solo: nadie hace `new`/constructor a mano (ver `di/`).

### Por qué hay un CrudViewModel y pantallas comunes

Los 7 módulos hacen lo mismo (listar, buscar, ver detalle, crear, editar y eliminar). Para no repetir 7 veces
la misma lógica, `CrudViewModel` la tiene una sola vez y cada ViewModel de módulo solo dice lo suyo, en el
mismo orden (secciones numeradas en el código):

1. campos del formulario, 2. las 5 operaciones CRUD, 3. formulario -> modelo, 4. cómo se muestra,
5. valores para editar, 6. opciones de las llaves foráneas (los selectores de escuela, docente, grupo...).

Las relaciones entre módulos se ven en el detalle: por ejemplo, una escuela muestra sus docentes y grupos, y el
servidor no deja borrarla mientras los tenga.

## Pantallas del aula (diseño de Ronaldo, con datos reales)

Al abrir la app se entra como **estudiante** o **docente**, eligiendo el nombre de la lista real del servidor.
Desde el menú ☰ del inicio se llega a:

| Pantalla | De dónde salen los datos | ViewModel |
|---|---|---|
| Ingreso | `GET /api/v1/estudiantes` o `/docentes` | `SesionViewModel` (uno para toda la app) |
| Chat con Anna | `POST /api/v1/consultas`: cada pregunta queda guardada con la respuesta y sus fuentes | `ChatViewModel` |
| Mis consultas (estudiante) | `GET /api/v1/consultas?estudianteId=` | `MisConsultasViewModel` |
| Biblioteca | `GET /api/v1/materias?q=`: las materias registradas en el módulo Materias | `BibliotecaViewModel` |
| Panel docente | `grupos?docenteId=` -> `estudiantes?grupoId=` -> `consultas?estudianteId=` | `PanelDocenteViewModel` |
| Configuración | `GET /health` (biblioteca y Anna encendidas) y tamaño de letra de toda la app | `ConfiguracionViewModel` |
| Ayuda | Preguntas frecuentes (texto fijo) | — |

El estado de `/health` sigue las mismas capas que los módulos: `ServidorApi` -> `ServidorRepositoryImpl` ->
`ConsultarEstadoServidorUseCase` -> `ConfiguracionViewModel`. El ícono de la app, el tejido wayúu
(`ui/components/Aula.kt` -> `Tejido`, `TarjetaAula`, `MenuAnna`) y los colores por materia vienen del diseño de Ronaldo.

## Imágenes y diseño (lo visto en la clase de la galería de fotos)

Las ilustraciones son las mismas de la aplicación web de Anna IA (Anna, la ranchería y las materias) y están en
`app/src/main/res/drawable-nodpi/` (reducidas para que la app pese poco). Se usan respetando las capas:

| Qué | Dónde | Técnica de clase |
|---|---|---|
| Imagen e ícono de cada módulo | `navigation/Modulos.kt` (`InfoModulo.imagen`, `InfoModulo.icono`) | `R.drawable...`, íconos de Material |
| Imagen de cada registro (materias por su nombre real, consultas con la cara de Anna) | `ui/viewModel/Resumenes.kt` -> `Resumen.imagen` | |
| Imagen del registro abierto | `state/CrudUiState.imagenDetalle` (la llena `CrudViewModel`) | |
| Menú en cuadrícula de 2 columnas | `ui/screens/InicioScreen.kt` | `LazyVerticalGrid`, `GridItemSpan` |
| Encabezado con imagen y degradado | `ui/components/Imagenes.kt` -> `EncabezadoImagen` | `Image`, `painterResource`, `ContentScale.Crop`, `Brush` |
| Avatares redondos en las listas | `ui/components/Imagenes.kt` -> `AvatarRegistro` | `clip(CircleShape)`, `border` |
| Respuesta de Anna como chat | `ui/components/Imagenes.kt` -> `BurbujaAnna` | `Surface` con `RoundedCornerShape` |
| Confirmar eliminar | `ui/components/Imagenes.kt` -> `HojaEliminar` | `ModalBottomSheet` (como las hojas de Compartir/Información) |

Las imágenes NO son datos inventados: la app elige la ilustración a partir de lo que de verdad está guardado en
el servidor (por ejemplo, una materia llamada "Matemáticas" muestra la ilustración de matemáticas; si no hay
ilustración para esa materia, se muestra su inicial).

## Cómo correrla

1. Encender el servidor de Anna IA en el PC (`node server.js`, puerto 3000).
2. Abrir este proyecto en Android Studio y correrlo en el emulador: la app usa `http://10.0.2.2:3000/`.
3. En un celular físico: cambiar `BASE_URL` en `di/NetworkModule.kt` por la IP del PC y agregarla
   en `res/xml/network_security_config.xml`.

## Ramas

- `main`: versión estable para entregar.
- `develop`: integración del equipo. Cada cambio va en su rama `feature/...` y entra a `develop` por pull request.
