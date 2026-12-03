# Explorador de productos y mercado

Segundo parcial de Programación 3 – **Grupo 1**. App Android que consume tres APIs públicas
y guarda sus datos en el teléfono con Room.

> Estado: **los tres checkpoints están terminados**. Las tres APIs funcionan y sus datos
> se guardan en Room, por lo que la app se puede usar sin internet.

## Tecnologías

- Android Studio, **Kotlin** y **Jetpack Compose** (Material 3)
- **Retrofit** + **Gson** para consumir las APIs
- **Corrutinas** (`suspend`, `viewModelScope`, `Flow`)
- **Room** sobre SQLite, con **KSP** como procesador de anotaciones
- Patrón **MVVM**, siguiendo `MANUAL-RETROFIT` y `MANUAL-PERSISTENCIA`
- Coil para mostrar la miniatura de cada producto

## APIs

| API | Endpoint | Uso en la app |
|---|---|---|
| DummyJSON | `https://dummyjson.com/products` | Productos: nombre, descripción, categoría, precio e imagen |
| Frankfurter | `https://api.frankfurter.dev/v2/rates?base=USD&quotes=EUR,BOB` | Tipos de cambio USD → EUR y USD → BOB |
| JSONPlaceholder | `https://jsonplaceholder.typicode.com/posts` | Publicaciones con título y contenido |

### Funcionalidad de las APIs

- **Pestaña Mercado:** muestra los tipos de cambio de Frankfurter (1 USD = x EUR y 1 USD = x BOB)
  y la lista de productos de DummyJSON con su imagen, categoría y precio en **USD, EUR y BOB**.
  La conversión la hace `TipoCambio.convertir(montoUsd)` = `montoUsd * tasa`.
- **Pestaña Publicaciones:** lista las publicaciones de JSONPlaceholder (título, contenido,
  número de publicación y usuario).
- Botón **Actualizar** en cada pestaña. Si no hay internet se muestra un mensaje de error con
  el botón **Reintentar**.

Flujo de una llamada (por ejemplo, productos):

```
MercadoScreen → MercadoViewModel.actualizar() → MercadoRepository.actualizarProductos()
   → llamarApi { DummyJsonService.obtenerProductos() }  → ProductoDto.aModelo() → Producto
```

`llamarApi` (en `util/Resultado.kt`) atrapa las excepciones y devuelve `Resultado.Exito` o
`Resultado.Error`, igual que en el `MANUAL-RETROFIT`. La usan los dos repositorios.

| Mercado | Publicaciones | Sin internet |
|---|---|---|
| ![Mercado](docs/capturas/cp2-mercado.png) | ![Publicaciones](docs/capturas/cp2-publicaciones.png) | ![Sin internet](docs/capturas/cp2-sin-internet.png) |

## Arquitectura

```
Pantalla (Compose) → ViewModel → Repositorio → Room (SQLite)
                                      ↓
                              Retrofit → Internet
```

Existen **exactamente dos repositorios** para las tres APIs:

| Repositorio | APIs | Tablas Room |
|---|---|---|
| `MercadoRepository` | DummyJSON + Frankfurter | `productos`, `tipos_cambio` |
| `PublicacionesRepository` | JSONPlaceholder | `publicaciones` |

### Diagrama de clases

![Diagrama de clases](docs/diagrams/diagrama-clases.png)

### Diagrama de base de datos

![Diagrama de base de datos](docs/diagrams/diagrama-base-datos.png)

Las fuentes de los diagramas están en `docs/diagrams/*.puml` (PlantUML). Para regenerar las imágenes:

```
java -jar plantuml.jar -tpng docs/diagrams/*.puml
```

## Funcionamiento de Room

La base de datos `AppDatabase` (archivo `mercado.db`, versión 1) tiene **tres tablas
independientes**. Cada tabla tiene su `@Entity` y su `@Dao`:

| Tabla | Entity | DAO | Clave primaria |
|---|---|---|---|
| `productos` | `ProductoEntity` | `ProductoDao` | `id` |
| `tipos_cambio` | `TipoCambioEntity` | `TipoCambioDao` | `(monedaBase, monedaCotizada)` |
| `publicaciones` | `PublicacionEntity` | `PublicacionDao` | `id` |

**Fuente única de verdad** (Etapa 2 de `MANUAL-PERSISTENCIA`):

```
API --llena--> Room --Flow--> Repositorio --> ViewModel --> Pantalla
```

1. Las pantallas **siempre muestran lo que hay en Room**. Los DAO devuelven `Flow`, así que
   cuando una tabla cambia, la pantalla se vuelve a dibujar sola.
2. Al abrir la app, el ViewModel pregunta si hay datos (`hayProductosGuardados()`). Si los hay,
   se muestran al instante sin llamar a la API; si la tabla está vacía, se descargan.
3. **Actualizar** descarga de la API y guarda con `@Insert(onConflict = REPLACE)`: las filas con
   el mismo id (o el mismo par de monedas) se reemplazan por las nuevas.
4. Si falla la red, los datos guardados siguen visibles y se muestra el error arriba de la lista.

`tipos_cambio` usa una clave compuesta: hay una fila para USD-EUR y otra para USD-BOB, y cada
actualización deja solo la cotización más reciente.

Los ViewModels son `AndroidViewModel` porque necesitan el contexto de la app para abrir la base de
datos con `AppDatabase.obtener(application)` (una sola instancia para toda la app).

**Comprobación:** con datos descargados se cerró la app, se activó el modo avión y se volvió a
abrir. Productos, tipos de cambio y publicaciones se ven desde Room. Para ver las tablas:
*View > Tool Windows > App Inspection > Database Inspector*, base `mercado.db`.

| Mercado sin internet | Publicaciones sin internet | Actualizar sin internet |
|---|---|---|
| ![](docs/capturas/cp3-mercado-sin-internet.png) | ![](docs/capturas/cp3-publicaciones-sin-internet.png) | ![](docs/capturas/cp3-actualizar-sin-internet.png) |

> Limitación: Room guarda la **URL** de la imagen, no la imagen. Sin internet, las miniaturas de
> los productos no se muestran (el resto de los datos sí).

## Cómo ejecutar

1. Clonar el repositorio y abrir la carpeta en Android Studio.
2. Esperar a que termine el *Gradle Sync* (JDK 17 o superior).
3. Ejecutar la configuración `app` en un emulador o teléfono con internet.

Desde la terminal: `gradlew assembleDebug`.

## Historial de checkpoints

| Checkpoint | Puntos | Estado |
|---|---|---|
| 1. Diseño de clases y base de datos | 20 | Terminado |
| 2. Implementación de APIs | 40 | Terminado |
| 3. Implementación de base de datos | 40 | Terminado |

El detalle de cada avance y los prompts usados están en [`docs/bitacora/`](docs/bitacora/).
