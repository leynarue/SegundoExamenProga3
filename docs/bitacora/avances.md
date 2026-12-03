# Avances por checkpoint

## Checkpoint 1 – Diseño de clases y base de datos (20 puntos)

**Fecha:** 2026-12-03

### Qué se hizo
- Proyecto Android (Kotlin + Jetpack Compose) creado en la carpeta del repositorio existente.
- Dependencias de Retrofit, Gson, corrutinas, Room (con KSP) y Coil.
- Permiso `INTERNET` en el `AndroidManifest.xml`.
- Diagrama de clases y diagrama de base de datos en `docs/diagrams/` (fuentes `.puml`).
- Bitácora y README inicial.

### Versiones y por qué KSP en lugar de kapt

| Herramienta | Versión |
|---|---|
| Gradle | 9.6.0 |
| Android Gradle Plugin (AGP) | 9.5.1 |
| Kotlin | 2.2.10 (Kotlin integrado en AGP 9) |
| KSP | 2.2.10-2.0.2 (misma versión de Kotlin) |
| Room | 2.8.5 |
| Retrofit / converter-gson | 2.11.0 |
| Corrutinas | 1.10.2 |
| Coil | 2.7.0 |

El manual usa Room 2.6.1 con **kapt** porque trabaja con Kotlin 1.9 y AGP 8.7. Android Studio
crea hoy los proyectos con **AGP 9**, que trae Kotlin integrado. Se probó aplicar kapt y Gradle
respondió:

> The 'org.jetbrains.kotlin.kapt' plugin is not compatible with built-in Kotlin support.

Por eso se usa **KSP** (*Kotlin Symbol Processing*). Cumple el mismo papel que kapt: lee las
anotaciones `@Entity`, `@Dao` y `@Database` y genera el código de Room. El único cambio para el
estudiante es escribir `ksp(libs.room.compiler)` en lugar de `kapt(...)`. Además, Room 2.6.1 no
está pensado para Kotlin 2.x, por eso se usa Room 2.8.5.

### Diseño acordado
- **Dos repositorios:** `MercadoRepository` (DummyJSON + Frankfurter) y
  `PublicacionesRepository` (JSONPlaceholder).
- **Base de datos `AppDatabase`** (archivo `mercado.db`) con tres tablas: `productos`,
  `tipos_cambio` y `publicaciones`.
- `tipos_cambio` usa **clave primaria compuesta** `(monedaBase, monedaCotizada)`: una fila por par
  USD-EUR y USD-BOB, que se reemplaza al actualizar.

### Comprobación
- `gradlew assembleDebug` → **BUILD SUCCESSFUL**.
- `kspDebugKotlin` se ejecuta correctamente (KSP queda listo para Room).

### Publicación
- Commits `4859ebd`, `79acef5`, `38ff39b` y `d816bf2` (PNG de los diagramas) publicados en
  `https://github.com/leynarue/SegundoExamenProga3` (rama `main`). Verificado con `git fetch`
  y con la API pública de GitHub: el commit local y el remoto son el mismo.

---

## Checkpoint 2 – Implementación de APIs (40 puntos)

**Fecha:** 2026-12-03

### Qué se hizo
| Capa | Archivos |
|---|---|
| DTO | `data/remote/Dtos.kt`: `ProductosResponse`, `ProductoDto`, `TipoCambioDto`, `PublicacionDto` |
| Servicios Retrofit | `DummyJsonService`, `FrankfurterService`, `JsonPlaceholderService` |
| Instancia de Retrofit | `FabricaRetrofit` (cliente HTTP con tiempos de espera) y `RetrofitClient` (una instancia por API) |
| Modelos | `Producto`, `TipoCambio` (con `convertir()`), `Publicacion` |
| Utilidades | `Resultado` (Exito / Error) y `llamarApi { }` |
| Mapeadores | `Mapeadores.kt`: DTO → modelo |
| Repositorios (2) | `MercadoRepository` (DummyJSON + Frankfurter) y `PublicacionesRepository` (JSONPlaceholder) |
| ViewModels | `MercadoViewModel` + `MercadoUiState`, `PublicacionesViewModel` + `PublicacionesUiState` |
| Pantallas | `MercadoScreen`, `PublicacionesScreen`, `MensajeDeError` y `MainActivity` con 2 pestañas |

### Decisiones
- Frankfurter v2 devuelve una **lista**, por eso el servicio retorna `List<TipoCambioDto>`.
- Los repositorios ya exponen las mismas funciones que tendrán con Room
  (`observar...()`, `hay...Guardados()`, `actualizar...()`). En este checkpoint guardan los datos
  en memoria con `MutableStateFlow`; en el Checkpoint 3 solo cambia el interior del repositorio
  (memoria → Room) y las pantallas no se modifican.
- Las pestañas usan `NavigationBar` de Material 3 con emojis como icono, para no agregar la
  librería de íconos ni la de navegación.

### Comprobación (emulador Pixel)
- `gradlew assembleDebug` → **BUILD SUCCESSFUL**.
- Mercado: se ven las cotizaciones (1 USD = 11.9523 BOB, 1 USD = 0.9202 EUR) y los productos con
  imagen y precio convertido (USD 9.99 → BOB 119.40 → EUR 9.19). Captura: `docs/capturas/cp2-mercado.png`.
- Publicaciones: se ven las 100 publicaciones. Captura: `docs/capturas/cp2-publicaciones.png`.
- Modo avión: se muestra "No hay conexión a internet..." con **Reintentar**.
  Captura: `docs/capturas/cp2-sin-internet.png`. Al cerrar la app los datos se pierden porque
  todavía no hay Room: eso es lo que resuelve el Checkpoint 3.
- Commits `d292695`, `ca3e20e`, `311a3d3` y `f6d6610` publicados y verificados en GitHub.

---

## Checkpoint 3 – Implementación de base de datos (40 puntos)

**Fecha:** 2026-12-03

### Qué se hizo
| Archivo | Para qué sirve |
|---|---|
| `data/local/ProductoEntity.kt` | Tabla `productos` (PK `id`) |
| `data/local/TipoCambioEntity.kt` | Tabla `tipos_cambio` (PK compuesta `monedaBase` + `monedaCotizada`) |
| `data/local/PublicacionEntity.kt` | Tabla `publicaciones` (PK `id`) |
| `ProductoDao`, `TipoCambioDao`, `PublicacionDao` | Lectura con `Flow`, inserción con `REPLACE`, `contar()` |
| `data/local/AppDatabase.kt` | `@Database` con las 3 tablas, singleton `obtener(context)`, archivo `mercado.db` |
| `data/Mapeadores.kt` | Se agregan modelo → entidad y entidad → modelo |
| `MercadoRepository`, `PublicacionesRepository` | Reciben sus DAO; leen de Room y guardan lo que llega de la API |
| `MercadoViewModel`, `PublicacionesViewModel` | Pasan a `AndroidViewModel` para abrir la base de datos |

Las pantallas no cambiaron: siguen observando el mismo `uiState`.

### Comprobación (emulador Pixel)
1. **Instalación limpia con internet:** se descargan los datos y se crea `databases/mercado.db`.
2. **Contenido real de las tablas** (copiado del emulador con `adb run-as` y leído con SQLite):
   - `productos`: 30 filas · `tipos_cambio`: 2 filas (USD-BOB 11.9523, USD-EUR 0.92022) ·
     `publicaciones`: 100 filas.
   - El SQL que generó Room coincide con el diagrama, por ejemplo:
     `CREATE TABLE tipos_cambio (monedaBase TEXT NOT NULL, monedaCotizada TEXT NOT NULL,
     tasa REAL NOT NULL, fecha TEXT NOT NULL, PRIMARY KEY(monedaBase, monedaCotizada))`.
3. **Cerrar la app y abrirla en modo avión:** productos, tipos de cambio y publicaciones se ven
   desde Room (capturas `cp3-mercado-sin-internet.png` y `cp3-publicaciones-sin-internet.png`).
4. **Actualizar sin internet:** la lista guardada sigue visible y aparece el error arriba
   (`cp3-actualizar-sin-internet.png`).
5. `gradlew assembleDebug` → **BUILD SUCCESSFUL** (KSP genera el código de Room).

### Diagramas
- Se quitó la nota del Checkpoint 2 del diagrama de clases y se agregaron los atributos privados
  reales (DAO y servicios de cada repositorio, `baseDeDatos` y `repositorio` de los ViewModels,
  `instancia` de `AppDatabase`, URL de `RetrofitClient`, `clienteHttp` de `FabricaRetrofit`).
- El diagrama de base de datos no cambió: coincide con el esquema generado por Room.

### Limitación conocida
Room guarda la URL de la imagen, no la imagen; sin internet las miniaturas no se ven.

### Publicación
- Commits `9d84168`, `d7964a9` y `51b548e` publicados en `main` y verificados en GitHub.

---

## Auditoría final

**Fecha:** 2026-12-03 · Sin cambios de código.

| Comprobación | Resultado |
|---|---|
| Las 3 APIs | Responden 200 y se ven en el emulador |
| 2 repositorios | `MercadoRepository` (DummyJSON + Frankfurter) y `PublicacionesRepository` (JSONPlaceholder); la UI no usa Retrofit |
| Room | Instalación limpia → 30 productos, 2 tipos de cambio, 100 publicaciones; se conservan tras cerrar la app dos veces y se ven en modo avión |
| `gradlew clean assembleDebug` | BUILD SUCCESSFUL (también en un clon nuevo desde GitHub) |
| Diagramas | Clases y miembros comparados con un script; tablas comparadas con el esquema real de Room: coinciden. Los PNG son idénticos a los generados desde los `.puml` |
| Git | Árbol limpio; `main` local = `origin/main` = GitHub; 0 commits sin subir |

**Observación honesta:** en el primer intento de la prueba de Room, la tabla `publicaciones`
quedó vacía porque el script cerró la app con un tiempo de espera fijo, probablemente antes de
que terminara la descarga (no se pudo confirmar la causa). Al repetir el ciclo esperando a que
la pantalla mostrara los datos, se guardaron las 100 publicaciones y se conservaron.
