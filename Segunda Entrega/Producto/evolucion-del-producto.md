# Evolución del producto (primera → segunda entrega)

Resumen de los cambios más significativos del **SEDFGEY** entre la primera y la segunda entrega. Cada cambio enlaza a su evidencia en el repositorio.

| Área | Primera entrega | Segunda entrega | Evidencia |
| :--- | :--- | :--- | :--- |
| **Requisitos funcionales** | 20 RE y 12 RF con reglas repetidas. | 9 RF agrupados por proceso del cliente. | [RF 01 – RF 09](../Requerimientos/05-requisitos-funcionales.md) |
| **Requisitos no funcionales** | Mantenibilidad y portabilidad en texto narrativo. | 11 RNF con categoría y métrica de verificación. | [RNF 01 – RNF 11](../Requerimientos/06-requisitos-no-funcionales.md) |
| **Priorización** | Etiqueta Alta/Media/Baja por requisito. | MoSCoW con dependencias y 3 fases de implementación. | [Priorización](../Requerimientos/07-priorizacion-requisitos.md) |
| **Artefactos** | Historias sin criterios; casos de uso vacíos. | 9 historias con criterios de aceptación y excepciones; diagrama y especificación de 9 casos de uso. | [Historias](../Requerimientos/historias-de-usuario.md), [Casos de uso](../Requerimientos/casos-de-uso.md) |
| **Diseño** | Sin diagrama de clases formal. | Diagrama de clases v1 con 7 clases y tabla de correspondencia con RF/RNF. | [Diagrama de clases](../Diseño/diagrama-de-clases.md), [Correspondencia](../Diseño/correspondencia-requisitos.md) |
| **Código** | Solo `pom.xml` (Java 21 + Maven). | Paquete `modelo` con las 7 clases del diagrama (primera capa del patrón MVC). | [`src/main/java/modelo`](../../src/main/java/modelo), [Uso de MVC](../Diseño/uso-de-mvc.md) |
| **Proceso** | Trabajo por secciones del documento, integradas por *pull request*. | Scrum en 4 sprints semanales, tablero de GitHub Projects, issues por tarea, bitácoras y métrica de contribución por puntos. | [Proceso](../Proceso/README.md) |
| **Repositorio** | Carpeta `docs/` con la especificación. | Rama `Segunda-Entrega` con carpetas por criterio de la rúbrica. | [README](../README.md) |

## Cambios más significativos

1. **Requisitos más claros y trazables:** cada RF tiene la misma numeración que su historia de usuario y su caso de uso (RF 03 ↔ HU 03 ↔ CU 03).
2. **Del documento al diseño:** los requisitos se tradujeron a un diagrama de clases y este, a clases Java.
3. **Proceso medible:** las tareas tienen responsable, issue y puntos, lo que permite calcular la contribución individual.

## Evidencias

- Estructura del paquete `modelo`: ![Paquete modelo](../Evidencias/sprint-02/imagenes/codigo.png)
- Commits y *pull requests* del sprint: ver [Evidencias del sprint 02](../Evidencias/sprint-02/README.md).
