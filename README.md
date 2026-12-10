# Anna IA Aula

## Evaluación con un celular por USB

Inicia [el servidor y la base de demostración](https://github.com/ZharickCastro/annaia-project/tree/feature/acceso-aula-movil) en tu PC. Conecta el teléfono con depuración USB, autoriza el PC y abre en Android Studio la carpeta que contiene `settings.gradle.kts`. En PowerShell, desde la raíz de la aplicación:

```powershell
.\gradlew.bat installDebug "-PurlAula=http://127.0.0.1:3000/"
```

Abre **Anna IA Aula** en el teléfono. Para usar también el botón Run de Android Studio con USB, configura la propiedad `urlAula=http://127.0.0.1:3000/` en las propiedades de Gradle de tu usuario. El servidor enlaza el puerto del teléfono al PC con ADB. Si hay varios dispositivos, cierra los demás o selecciona uno con la variable `ANDROID_SERIAL` para el script del servidor y la instalación.

| Entrada | Datos de la base de demostración |
|---|---|
| Administrador de prueba (pestaña Docente) | Usuario `admin` · contraseña `admin` |
| Docente | Usuario `docente.demo` · contraseña `AnnaAula2026` |
| Estudiante | Selecciona **Ana Aula**, del grupo **Sexto A** |

El manual ilustrado está en [Manual de usuario](Manual-Anna-IA-Aula.pdf). Para demostrar el recorrido completo, abre el detalle de **Escuela del Sol**, revisa sus grupos y estudiantes, asigna una tarea al estudiante y consulta a Anna. Luego compara el historial del estudiante con el panel del docente.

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
│   ├── local/                  Sesión guardada en el dispositivo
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
│   └── usercase/               Un caso de uso por operación: Listar, Obtener, Crear, Actualizar, Eliminar
│
├── di/                         HILT (inyección de dependencias)
│   ├── NetworkModule.kt        Retrofit + OkHttp + una API por módulo (BASE_URL del servidor)
│   └── RepositoryModule.kt     Interfaz del repositorio -> su implementación
│
├── navigation/                 NAVEGACIÓN
│   ├── AppNavigation.kt        Mapa de pantallas (inicio + 7 módulos)
│   ├── NavegacionModulo.kt     Las 3 rutas de cada módulo: lista, detalle y formulario
│   └── Modulos.kt              Nombre, ruta y descripción de los 7 módulos
│
└── ui/                         CAPA DE PRESENTACIÓN (Jetpack Compose)
    ├── components/             Piezas reutilizables: barra superior, tarjetas, campos, selectores
    ├── screens/                InicioScreen, ListaScreen, DetalleScreen, FormularioScreen
    ├── state/                  Estados de pantalla, campos y registros relacionados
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

Al abrir la app se entra como **estudiante** (eligiendo su nombre) o como **docente** (usuario y contraseña).
Ver la sección *Seguridad: ingreso por roles*. Desde el menú ☰ del inicio se llega a:

| Pantalla | De dónde salen los datos | ViewModel |
|---|---|---|
| Ingreso | `GET /api/v1/auth/estudiantes`, `POST /auth/estudiante` o `POST /auth/login` | `SesionViewModel` (uno para toda la app) |
| Cuentas de docentes (administrador) | `GET/POST /api/v1/auth/usuarios`, `PUT /auth/usuarios/{id}/clave`, `DELETE` | `CuentasViewModel` |
| Cambiar contraseña (docente y administrador) | `PUT /api/v1/auth/clave` | `CambiarClaveViewModel` |
| Chat con Anna | `POST /api/v1/consultas`: cada pregunta queda guardada con la respuesta y sus fuentes | `ChatViewModel` |
| Mis tareas (estudiante) | `GET /api/v1/tareas` con la sesión del estudiante | `MisTareasViewModel` |
| Mis consultas (estudiante) | `GET /api/v1/consultas?estudianteId=` | `MisConsultasViewModel` |
| Biblioteca | `GET /api/v1/materias?q=`: las materias registradas en el módulo Materias | `BibliotecaViewModel` |
| Panel docente | `grupos?docenteId=` -> `estudiantes?grupoId=` -> `consultas?estudianteId=` | `PanelDocenteViewModel` |
| Configuración | `GET /health` (biblioteca y Anna encendidas) y tamaño de letra de toda la app | `ConfiguracionViewModel` |
| Ayuda | Preguntas frecuentes (texto fijo) | — |

El estado de `/health` sigue las mismas capas que los módulos: `ServidorApi` -> `ServidorRepositoryImpl` ->
`ConsultarEstadoServidorUseCase` -> `ConfiguracionViewModel`. El ícono de la app, el tejido wayúu
(`ui/components/Aula.kt` -> `Tejido`, `TarjetaAula`, `MenuAnna`) y los colores por materia vienen del diseño de Ronaldo.

## Seguridad: ingreso por roles (funciona sin internet)

La escuela no tiene internet, así que no hay correo de recuperación ni inicio con Google: todo vive en el
servidor del aula.

| Rol | Cómo entra | Qué puede hacer |
|---|---|---|
| Estudiante | Elige su nombre (sin contraseña, son niños) | Chat, Biblioteca, sus tareas y sus consultas. El servidor fuerza su `estudianteId`: no puede ver ni borrar las de otros |
| Docente | Usuario y contraseña | Todos los módulos, Panel docente, cambiar su contraseña |
| Administrador (rector) | Usuario y contraseña | Lo del docente + crear cuentas de docentes, restablecer contraseñas y eliminarlas |

Cómo se protege (en el servidor, `acceso.js`):
- **Contraseñas protegidas mediante derivación de clave**: `scrypt` con una **sal** aleatoria por usuario; se comparan con `timingSafeEqual`.
  Nunca se guardan ni viajan de vuelta tal cual.
- **Sesión con token**: al entrar el servidor entrega un token aleatorio que vence a las 8 horas.
  La app lo guarda en `SharedPreferences` (`data/local/SesionLocal.kt`), nunca la contraseña.
- **Bloqueo**: 5 contraseñas malas seguidas bloquean la cuenta 5 minutos.
- **Mismo mensaje** para usuario inexistente y contraseña mala (no se revela qué usuarios existen).
- **Todo pasa por el servidor**: aunque alguien modifique la app, el servidor responde 401 sin sesión y 403 si
  un estudiante intenta algo de docentes.

En la app:
- `data/remote/AutorizacionInterceptor.kt` agrega `Authorization: Bearer <token>` a cada petición; si el servidor
  responde 401 avisa por `SesionLocal.vencida` y `SesionViewModel` devuelve a la pantalla de ingreso.
- Al abrir la app se restaura la sesión guardada con `GET /auth/sesion` (`RestaurarSesionUseCase`).
- El menú y el inicio se arman según el rol (`MenuAnna`, `InicioScreen`): el estudiante no ve "Gestión del aula".
- Capas: `AuthApi` -> `AuthRepositoryImpl` -> casos de uso en `domain/usercase` -> ViewModels.

La primera cuenta de administrador se crea en el PC del servidor: `node cuentas.js crear-admin <usuario> <contraseña>`
(también `restablecer` y `listar`).

## Imágenes y diseño (lo visto en la clase de la galería de fotos)

Las ilustraciones son las mismas de la aplicación web de Anna IA (Anna, la ranchería y las materias) y están en
`app/src/main/res/drawable-nodpi/` (reducidas para que la app pese poco). Se usan respetando las capas:

| Qué | Dónde | Técnica de clase |
|---|---|---|
| Imagen e ícono de cada módulo | `navigation/Modulos.kt` (`InfoModulo.imagen`, `InfoModulo.icono`) | `R.drawable...`, íconos de Material |
| Imagen de cada registro (materias por su nombre real, consultas con la cara de Anna) | `ui/viewModel/Resumenes.kt` -> `Resumen.imagen` | |
| Imagen del registro abierto | `ui/state/CrudUiState.imagenDetalle` (la llena `CrudViewModel`) | |
| Menú en cuadrícula de 2 columnas | `ui/screens/InicioScreen.kt` | `LazyVerticalGrid`, `GridItemSpan` |
| Encabezado con imagen y degradado | `ui/components/Imagenes.kt` -> `EncabezadoImagen` | `Image`, `painterResource`, `ContentScale.Crop`, `Brush` |
| Avatares redondos en las listas | `ui/components/Imagenes.kt` -> `AvatarRegistro` | `clip(CircleShape)`, `border` |
| Respuesta de Anna como chat | `ui/components/Imagenes.kt` -> `BurbujaAnna` | `Surface` con `RoundedCornerShape` |
| Confirmar eliminar | `ui/components/Imagenes.kt` -> `HojaEliminar` | `ModalBottomSheet` (como las hojas de Compartir/Información) |

Las imágenes NO son datos inventados: la app elige la ilustración a partir de lo que de verdad está guardado en
el servidor (por ejemplo, una materia llamada "Matemáticas" muestra la ilustración de matemáticas; si no hay
ilustración para esa materia, se muestra su inicial).

## Cómo correrla

1. En el proyecto del servidor, ejecuta una vez `node cuentas.js crear-admin <usuario> <contraseña>` desde el directorio que contiene `server.js`. El administrador registra la escuela, el docente, el grupo y los estudiantes. Puede crear cuentas para docentes en el menú.
2. Para Wi-Fi, ejecuta `.\Iniciar-Gestion.ps1 -Wifi -Direccion <IPv4-del-PC>`. El script prepara el certificado público del aula en el proyecto Android. Compila después con `.\gradlew.bat assembleDebug "-PurlAula=https://<IPv4-del-PC>:3443/"`. Conecta el teléfono al mismo Wi-Fi.
3. Para el emulador, inicia `.\Iniciar-Gestion.ps1` en el servidor y usa la compilación predeterminada. Para USB, inicia `.\Iniciar-Gestion.ps1 -Usb` y compila con `-PurlAula=http://127.0.0.1:3000/`. El dispositivo debe autorizar la depuración.
4. En la cuenta del estudiante, el menú «Mis tareas» muestra estado, entrega y nota. En la cuenta del administrador, el panel reúne los grupos registrados.

## Ramas

- `main`: versión estable para entregar.
- `develop`: integración del equipo. Cada cambio va en su rama `feature/...` y entra a `develop` por pull request.
