# Prompts y respuestas relevantes

Registro cronológico de los prompts enviados a Claude y un resumen de lo que respondió o hizo.
Los prompts se copian tal como los escribí; las respuestas están resumidas.

---

## Prompt 1 – Instrucciones definitivas del segundo parcial

**Resumen del prompt:** adjunté el documento del examen (`FO.ES.F.01_Segundo_Parcial.docx`) y los
manuales `MANUAL-RETROFIT.pdf` y `MANUAL-PERSISTENCIA.pdf`. Indiqué que mi caso es solo el
**Grupo 1: Explorador de productos y mercado** (DummyJSON, Frankfurter y JSONPlaceholder), con
Kotlin, Jetpack Compose, Retrofit, Gson, corrutinas, Room y MVVM; exactamente **dos repositorios**
(`MercadoRepository` y `PublicacionesRepository`); diagramas de clases y de base de datos;
código sencillo; trabajo por checkpoints; commits pequeños; bitácora y README. Pedí que antes de
programar presente la arquitectura, las clases y los diagramas, y espere mi confirmación.

**Respuesta relevante:**
- Leyó el examen y los dos manuales, y probó las tres APIs. Detectó que Frankfurter v2 devuelve
  una **lista** de cotizaciones (no un objeto).
- Encontró que la carpeta del proyecto estaba vacía (solo `.git` y `.idea`, sin commits) y que el
  remoto configurado es `SegundoExamenProga3` (sin la "r").
- Propuso la arquitectura MVVM con Room como fuente única de verdad, las clases por capa, las
  tres tablas y los dos diagramas iniciales, y el plan por checkpoints.

## Prompt 2 – Ajustes a la propuesta

**Prompt (resumen fiel):**
1. El diagrama de clases final debe incluir todas las clases reales (DTO, modelos, Entity, DAO,
   Database, Services, Repositories, ViewModels y pantallas) con relaciones iguales al código.
2. En `tipos_cambio`, diferenciar moneda base USD de la moneda cotizada EUR o BOB, con una clave
   primaria coherente.
3. Renombrar `MercadoDatabase` a `AppDatabase`.
4. Conservar exactamente los dos repositorios.
5. Mostrar `git remote -v` antes de configurar GitHub; no cambiar el remoto ni hacer push sin verificar.
6. Preparar `docs/bitacora/` y explicar cómo conservar el historial original de Claude Desktop.
7. Revisar compatibilidad de Kotlin, Gradle, Room y kapt; si kapt no es compatible, usar KSP y explicarlo.

## Prompt 3 – Estructura del proyecto

**Prompt (resumen fiel):** en Android Studio la carpeta solo mostraba `.idea`. Pedí comprobar la
estructura, verificar el repositorio y el remoto sin borrar `.git`, crear la estructura Android
(Kotlin + Compose) dentro de esta misma carpeta, comprobar que compile y luego hacer el Checkpoint 1.

**Respuesta relevante (Checkpoint 1):**
- Confirmó que la carpeta solo tenía `.git` (sin commits) y `.idea`. El remoto
  `https://github.com/leynarue/SegundoExamenProga3.git` existe en GitHub y está vacío;
  `SegundoExamenProgra3` (con "r") **no existe**.
- Creó el proyecto Android en la misma carpeta, con las mismas versiones que genera Android Studio
  (AGP 9.5.1, Kotlin 2.2.10, Gradle 9.6.0, compileSdk 37). No tocó `.git` ni el remoto.
- Probó kapt: falla con *"The 'org.jetbrains.kotlin.kapt' plugin is not compatible with built-in
  Kotlin support"*. Por eso se usa **KSP** con Room 2.8.5 (ver [avances.md](avances.md)).
- Escribió los diagramas en PlantUML, esta bitácora y el README.
