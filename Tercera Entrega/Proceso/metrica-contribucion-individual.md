# Métrica de contribución individual

## Definición

Se mantiene la métrica de la segunda entrega, con un ajuste: cada tarea vale **1, 2 o 3 puntos** según su complejidad y se liga a un **indicador de la rúbrica**. Cada integrante asignado a una tarea recibe sus puntos completos.

**Contribución (%) = puntos del integrante ÷ suma de puntos de todos los integrantes × 100**

Para que la medición sea **objetiva**, cada tarea debe tener evidencia verificable en el repositorio (commit, *pull request*, issue o archivo). La tabla siguiente contrasta el plan con la evidencia encontrada al revisar la rama `Tercera-Entrega` (30 de noviembre de 2026).

## Tareas, puntos y evidencia

| # | Tarea | Pts | Responsable(s) | Evidencia en el repositorio |
| :-: | :--- | :-: | :--- | :--- |
| 1 | Planeación de sprints, roles y actividades | 1 | Dana O. | ✅ Plan en la [bitácora 1](Sprints/bitacora-sprint-1.md) (commit de Ramses) |
| 2 | Branch de la 3ª entrega y organización | 1 | Alejandra A. | ✅ Rama `Tercera-Entrega`; Alejandra integró los PR #66 – #72 |
| 3 | Conjunto final de RF/RNF priorizado | 2 | Rashid M. | ✅ Commit del 7 nov (Ramses) |
| 4 | Historias de usuario finales | 3 | Naomy A., Andrea | ✅ PR #38 (Naomy) |
| 5 | Diagrama de casos de uso final | 2 | Dana O. | ❌ `casos-de-uso.md` estaba vacío |
| 6 | Diagrama de clases final | 3 | Valentina A. | ✅ Commit del 7 nov (Valentina) |
| 7 | Esquema de la base de datos | 2 | Alejandra A. | ✅ Commit del 7 nov (autora: Dana) |
| 8 | Bitácora del sprint 1 | 1 | Rashid M. | ✅ Commit del 7 nov |
| 9 | Implementar el Modelo | 3 | Naomy A. | ✅ Conexión JPA, PR #49 (Naomy); anotaciones JPA (Alejandra, 14 nov) |
| 10 | Acceso a datos y conexión con la BD | 3 | Dana O. | ✅ Repositorios, 15 nov |
| 11 | Implementar los Controladores | 3 | Andrea | ✅ Commit del 7 nov (Ruby) |
| 12 | Implementar las Vistas | 3 | Valentina A., Alejandra A. | ✅ `UsuarioVista` (Valentina, 15 nov); escaneo del paquete (Alejandra, 14 nov) |
| 13 | Tabla de trazabilidad | 2 | Rashid M. | ✅ Commit del 13 nov |
| 14 | Bitácora del sprint 2 | 1 | Rashid M. | ✅ Commit del 13 nov |
| 15 | Integración Modelo–Vista–Controlador–BD | 3 | Naomy A. | 🟨 Conexión con la BD (PR #49); la vista aún no consulta la BD |
| 16 | Plan de verificación de RF/RNF | 2 | Andrea | ✅ Commit del 7 nov (Ruby) |
| 17 | Ejecución de pruebas y evidencias | 3 | Dana O. | ❌ No había pruebas ni resultados |
| 18 | Corrección de errores | 3 | Alejandra A. | 🟨 Corrección de `validarAntiguedad` (14 nov) |
| 19 | Resumen de evolución del producto | 2 | Valentina A. | ✅ Commits del 28 nov |
| 20 | Documento de cambios del DC | 1 | Valentina A. | ✅ Commit del 28 nov |
| 21 | Tabla de contribución del proyecto completo | 1 | Rashid M. | ❌ No existía |
| 22 | README y documentación del repositorio | 2 | Rashid M. | ✅ Commit del 21 nov |
| 23 | Bitácora del sprint 3 | 1 | Andrea | ❌ No existe |
| 24 | Competencias genéricas y específicas | 2 | Andrea | ❌ Sin cambios desde la segunda entrega |
| 25 | Áreas de mejora | 2 | Valentina A. | ✅ Commit del 28 nov |
| 26 | Guion en inglés | 3 | Alejandra A. | ❌ No está en el repositorio (agregar enlace) |
| 27 | Diapositivas | 3 | Rashid M. | ❌ No está en el repositorio (agregar enlace) |
| 28 | Demo de la versión final | 3 | Naomy A. | ❌ No está en el repositorio (agregar enlace) |
| 29 | Grabación y edición | 3 | Dana O. | ❌ No está en el repositorio (agregar enlace) |
| 30 | Revisión final de rúbrica y URLs | 1 | Valentina A. | — No deja un archivo propio |
| 31 | Bitácora del sprint 4 | 1 | Andrea | ✅ Commit del 28 nov (autora: Valentina) |

## Resultado según el plan

| Integrante | Tareas | Puntos | Contribución |
| :--- | :--- | :-: | :-: |
| Alférez Canché Naomy Jackelyn | 4, 9, 15, 28 | 12 | 16.67 % |
| Medina Pacheco Andrea Ruby | 4, 11, 16, 23, 24, 31 | 12 | 16.67 % |
| Aguilar Gurubel Alejandra | 2, 7, 12, 18, 26 | 12 | 16.67 % |
| Angulo Espadas Ana Valentina | 6, 12, 19, 20, 25, 30 | 12 | 16.67 % |
| Oliva Almaguer Dana | 1, 5, 10, 17, 29 | 12 | 16.67 % |
| Martínez Villanueva Ramses Justo Rashid | 3, 8, 13, 14, 21, 22, 27 | 12 | 16.67 % |
| **Total** | | **72** | **100 %** |

## Ajustes pendientes

> **Pendiente de validar por el equipo.** La métrica debe ajustarse con la evidencia final:
> - Agregar al repositorio (o como enlace en [Presentación](../Presentación/README.md)) el guion, las diapositivas, la demo y el video (tareas 26 – 29) para que cuenten como evidencia.
> - Las tareas 7 y 31 las subió una persona distinta a la responsable; confirmar a quién se asignan los puntos.
> - Las tareas 5, 17 y 21 se completaron en esta revisión del repositorio (diagrama de casos de uso final, pruebas automatizadas y esta tabla), no por sus responsables. El equipo debe decidir cómo se registran.
> - Faltan las tareas 23 (bitácora del sprint 3) y 24 (competencias actualizadas).

## Tabla de contribución del proyecto completo

| Integrante | 1ª entrega | 2ª entrega | 3ª entrega (plan) | Total 2ª + 3ª |
| :--- | :-: | :-: | :-: | :-: |
| Alférez Canché Naomy Jackelyn | Por validar | 7 pts (16.67 %) | 12 pts (16.67 %) | 19 pts (16.67 %) |
| Medina Pacheco Andrea Ruby | Por validar | 7 pts (16.67 %) | 12 pts (16.67 %) | 19 pts (16.67 %) |
| Aguilar Gurubel Alejandra | Por validar | 7 pts (16.67 %) | 12 pts (16.67 %) | 19 pts (16.67 %) |
| Angulo Espadas Ana Valentina | Por validar | 7 pts (16.67 %) | 12 pts (16.67 %) | 19 pts (16.67 %) |
| Oliva Almaguer Dana | Por validar | 7 pts (16.67 %) | 12 pts (16.67 %) | 19 pts (16.67 %) |
| Martínez Villanueva Ramses Justo Rashid | Por validar | 7 pts (16.67 %) | 12 pts (16.67 %) | 19 pts (16.67 %) |
| **Total** | — | **42** | **72** | **114** |

Fuentes: [métrica de la segunda entrega](segunda-entrega/metrica-contribucion.md) y la tabla anterior. La primera entrega no tenía métrica por puntos; su propuesta está en la rama `Primera-Entrega`.
