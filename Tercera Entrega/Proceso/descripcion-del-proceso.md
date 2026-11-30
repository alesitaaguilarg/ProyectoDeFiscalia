# Descripción del proceso — Tercera entrega

**Metodología:** Scrum adaptado · **Duración:** 4 sprints de una semana (2 – 28 de noviembre de 2026) · **Tamaño:** 31 tareas, 66 puntos (72 contando por persona las 2 tareas compartidas).

El plan se acordó en la reunión del 3 de noviembre tras una retrospectiva de la segunda entrega ([bitácora del sprint 1](Sprints/bitacora-sprint-1.md)). Cada tarea tiene un **indicador de la rúbrica**, **puntos** (1 a 3 según complejidad), un **responsable** y un **issue** en GitHub.

## Roles

| Integrante | Rol del proyecto | Responsabilidades principales en la tercera entrega |
| :--- | :--- | :--- |
| Alférez Canché Naomy Jackelyn | Project Manager | Historias de usuario, Modelo, integración MVC + BD y demo. |
| Medina Pacheco Andrea Ruby | Business Analyst | Historias de usuario, Controladores, plan de verificación, competencias y bitácoras 3 y 4. |
| Aguilar Gurubel Alejandra | Software Architect | Rama de la entrega, esquema de BD, Vistas, corrección de errores y guion en inglés. |
| Angulo Espadas Ana Valentina | UI/UX Designer | Diagrama de clases final, Vistas, evolución del producto, cambios del DC, áreas de mejora y revisión final. |
| Oliva Almaguer Dana | Software Tester | Planeación de sprints, diagrama de casos de uso, acceso a datos, ejecución de pruebas y video. |
| Martínez Villanueva Ramses Justo Rashid | Technical Writer | Requisitos finales, bitácoras 1 y 2, trazabilidad, tabla de contribución, README y diapositivas. |

## Planeación de los sprints

| Sprint | Fechas | Objetivo | Tareas | Puntos |
| :--- | :--- | :--- | :---: | :---: |
| 1 | 2 – 7 nov | Planeación y artefactos (requisitos, historias, casos de uso, DC, esquema de BD) | 1 – 8 | 15 |
| 2 | 9 – 14 nov | Implementación (Modelo, acceso a datos, Controladores, Vistas, trazabilidad) | 9 – 14 | 15 |
| 3 | 16 – 21 nov | Integración y verificación (integración MVC + BD, plan y ejecución de pruebas, correcciones, evolución) | 15 – 23 | 18 |
| 4 | 23 – 28 nov | Cierre y presentación (competencias, áreas de mejora, guion en inglés, diapositivas, demo, video) | 24 – 31 | 18 |
| **Total** | | | **31** | **66** |

El detalle de cada tarea (indicador, puntos y responsable) está en la [bitácora del sprint 1](Sprints/bitacora-sprint-1.md#2-planificación-de-sprints-y-asignación-de-tareas).

## Resultados por sprint

| Sprint | Resultado | Evidencia |
| :--- | :--- | :--- |
| 1 | Requisitos finales, historias con excepciones, DC v2, esquema de BD y plan de verificación integrados por PR #66 – #70. | [RF](../Requerimientos/05-requisitos-funcionales.md), [HU](../Requerimientos/historias-de-usuario.md), [DC v2](../Diseño/diagrama-de-clases.md), [Esquema](../Diseño/esquema-de-bd.md) |
| 2 | Conexión a MySQL con JPA, entidades, repositorios, controladores, vista de inicio de sesión y trazabilidad (PR #72). | [`src/main/java`](../../src/main/java), [Uso de MVC](../Diseño/uso-de-mvc.md) |
| 3 | README de la entrega (21 nov). No hay bitácora ni commits de integración o pruebas en estas fechas. | [Gestión del proceso](gestion-del-proceso.md#sprint-3) |
| 4 | Evolución del producto, cambios del DC, áreas de mejora y bitácora 4; integración de ramas por PR #73 – #76 (29 de noviembre). | [Evolución](../Producto/evolucion-del-producto.md), [Áreas de mejora](../Reflexión/areas-de-mejora.md) |

## Flujo de trabajo

```mermaid
flowchart LR
    I[Issue con responsable<br/>y puntos] --> R[Rama personal<br/>RamsesTE, ValeTE,<br/>dana-tercera-entrega,<br/>Ruby-Tercera-Entrega, rama-naomy]
    R --> PR[Pull request a<br/>Tercera-Entrega]
    PR --> V{Revisión}
    V -- cambios --> R
    V -- aprobado --> M[Merge e issue cerrado]
```
