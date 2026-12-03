# Explorador de productos y mercado

Segundo parcial de Programación 3 – **Grupo 1**. App Android que consume tres APIs públicas
y guarda sus datos en el teléfono con Room.

> Estado: **Checkpoint 2** terminado (las tres APIs funcionan). La base de datos Room se
> implementa en el Checkpoint 3.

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

> En el Checkpoint 2 los repositorios guardan los datos en memoria; el paquete `data.local`
> (Room) del diagrama se implementa en el Checkpoint 3. El diagrama lo indica con una nota.

![Diagrama de clases](docs/diagrams/diagrama-clases.png)

### Diagrama de base de datos

![Diagrama de base de datos](docs/diagrams/diagrama-base-datos.png)

Las fuentes de los diagramas están en `docs/diagrams/*.puml` (PlantUML). Para regenerar las imágenes:

```
java -jar plantuml.jar -tpng docs/diagrams/*.puml
```

## Funcionamiento de Room

*(Se completa en el Checkpoint 3.)* La base de datos `AppDatabase` (archivo `mercado.db`)
tendrá tres tablas independientes. La pantalla siempre leerá de Room y la API solo servirá para
llenarla, de modo que los datos se conservan al cerrar la app y se ven sin internet.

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
| 3. Implementación de base de datos | 40 | Pendiente |

El detalle de cada avance y los prompts usados están en [`docs/bitacora/`](docs/bitacora/).
