# Descripción del proceso

## Metodología

El equipo trabaja con una **metodología ágil basada en Scrum, adaptada** a un equipo académico de seis integrantes y a las fechas de entrega del curso.

### ¿Por qué es ágil?

| Principio ágil | Cómo se aplica en el proyecto |
|---|---|
| **Entregas incrementales** | El proyecto se divide en entregas (requisitos → diseño e implementación → pruebas); cada una amplía la anterior. |
| **Iteraciones cortas (sprints)** | Cada entrega se planea en sprints con objetivo, tareas, responsables y producto resultante. |
| **Colaboración con el cliente** | Los requisitos se revisaron con el cliente en una videollamada (24/09/2026) y se ajustaron según su retroalimentación. |
| **Respuesta al cambio** | Tras la revisión se modificaron requisitos y se ajustó el alcance (ver [comparación antes/después](../Evidencias/sprint-01/README.md)). |
| **Mejora continua** | Al cierre de cada entrega se revisa qué funcionó y qué mejorar en la siguiente. |

### Adaptaciones de Scrum

| Elemento de Scrum | Adaptación del equipo |
|---|---|
| Product Owner | La **Business Analyst** representa al cliente y prioriza los requisitos. |
| Scrum Master | La **Project Manager** coordina, elimina bloqueos y vigila las fechas. |
| Equipo de desarrollo | Los seis integrantes, cada uno con un rol de especialidad. |
| Product Backlog | Lista de requisitos específicos (RE 01 – RE 20) priorizados ([priorización](../Requerimientos/07-priorizacion-requisitos.md)). |
| Sprint Planning | Reparto de las secciones del documento de requisitos según el rol de cada integrante. |
| Daily Scrum | Sustituido por seguimiento asíncrono de ramas y *pull requests*, porque el equipo no coincide diariamente. |
| Sprint Review | Revisión de requisitos con el cliente y presentación del avance en video. |
| Incremento | Documento de requisitos en el repositorio, integrado mediante *pull requests*. |

## Organización del equipo

| Integrante | Rol | Responsabilidades en la primera entrega |
|---|---|---|
| Alférez Canché Naomy Jackelyn | Project Manager (Scrum Master) | Coordinar el sprint, crear el repositorio y el proyecto Maven, migrar el documento a Markdown, integrar *pull requests* y organizar el README. |
| Medina Pacheco Andrea Ruby | Business Analyst (Product Owner) | Comunicación con el cliente, redacción y revisión de la introducción y ficha del documento de requisitos. |
| Aguilar Gurubel Alejandra | Software Architect | Requisitos no funcionales de mantenibilidad y portabilidad. |
| Angulo Espadas Ana Valentina | UI/UX Designer | Formato de los requisitos funcionales y su vínculo con los requisitos específicos. |
| Olivar Almaguer Dana | Software Tester | Video de la presentación del avance. |
| Martínez Villanueva Ramses Justo Rashid | Technical Writer | Corrección y redacción de los requisitos específicos. |

## Planeación del Sprint 1 — Análisis y definición de requisitos

- **Periodo:** 19 de septiembre – 2 de octubre de 2026
- **Objetivo:** especificar los requisitos del SEDFGEY y validarlos con el cliente.
- **Entrega:** 1 de octubre de 2026 (ver [README principal](../../README.md#entregas-del-proyecto)).

| Fecha | Actividad | Responsable(s) | Producto | Evidencia |
|---|---|---|---|---|
| 19/09 | Crear repositorio y configurar proyecto Java 21 con Maven | Naomy | `pom.xml`, `.gitignore` | Commits `620e514`, `9d894f4` |
| 13/09 – 24/09 | Redactar la primera versión de la ERS en Word | Equipo (autora de la ficha: Andrea) | Documento "Requerimientos POO" | [Evidencias](../Evidencias/sprint-01/README.md) |
| 24/09 | Revisión de requisitos con el cliente (videollamada) | Todo el equipo | Requisitos ajustados | [Captura de la reunión](../Evidencias/sprint-01/imagenes/Videollamada.png) |
| 29/09 | Migrar la ERS a Markdown, dividida por secciones | Naomy | `Requerimientos/01` a `07` | Commit `ae1e4e1` |
| 30/09 | Corregir los requisitos específicos | Ramses | `03-requisitos-especificos.md` | PR #1, commit `deb862f` |
| 01/10 | Reformatear los RF y vincularlos con los RE | Ana Valentina | `05-requisitos-funcionales.md` | PR #2, commit `777f6e5` |
| 01/10 | Renombrar RF → RE en requisitos específicos | Naomy | `03-requisitos-especificos.md` | PR #3, commit `0cdaa51` |
| 01/10 | Redactar historias de usuario | Naomy | `historias-de-usuario.md` | Commit `723eeed` |
| 01/10 | Revisar RNF de mantenibilidad y portabilidad | Alejandra | `06-requisitos-no-funcionales.md` | PR #5, commit `93ebc12` |
| 01/10 | Revisar la introducción | Andrea | `01-introduccion.md` | PR #6, commit `7ff306e` |
| 01/10 | Presentación y video del avance | Equipo | PDF y video | [Presentación](../Presentación/README.md) |
| 02/10 | Documentar entregas en el README | Naomy | `README.md` | PR #7, commit `420b064` |

## Flujo de trabajo en el repositorio

```mermaid
flowchart LR
    A[Tarea asignada] --> B[Rama personal<br/>Naomy, Ramses, Ana, Alejandra, Ruby]
    B --> C[Commit con el avance]
    C --> D[Pull request a la rama de la entrega]
    D --> E{Revisión}
    E -- Cambios --> B
    E -- Aprobado --> F[Merge en Primera-Entrega]
```
