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
