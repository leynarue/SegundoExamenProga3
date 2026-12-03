# Explorador de productos y mercado

Segundo parcial de Programación 3 – **Grupo 1**. App Android que consume tres APIs públicas
y guarda sus datos en el teléfono con Room.

> Estado: **Checkpoint 1** terminado (diseño y estructura del proyecto). Las APIs se
> implementan en el Checkpoint 2 y la base de datos en el Checkpoint 3.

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
| 2. Implementación de APIs | 40 | Pendiente |
| 3. Implementación de base de datos | 40 | Pendiente |

El detalle de cada avance y los prompts usados están en [`docs/bitacora/`](docs/bitacora/).
