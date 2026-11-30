# Métrica de contribución individual

## Definición de la métrica

La entrega completa equivale al **100 %**. Cada tarea recibe un valor según su complejidad:

| Puntos | Complejidad | Ejemplo |
|:-:|---|---|
| 1 | Baja: ajuste o revisión puntual | Revisar una sección, configurar un archivo |
| 2 | Media: redacción de una sección completa | Requisitos no funcionales, historias de usuario |
| 3 | Alta: artefacto extenso o que requiere análisis | Requisitos específicos/funcionales, casos de uso, video |

Si varias personas comparten una tarea, sus puntos se **dividen en partes iguales**.

**Contribución (%) = puntos del integrante ÷ puntos totales de la entrega × 100**

Cada tarea debe tener una **evidencia verificable**: un commit, un *pull request* o un archivo en las carpetas de evidencias.

## Tareas, puntos y evidencias

| # | Tarea | Puntos | Responsable(s) | Evidencia |
|---|---|:-:|---|---|
| 1 | Crear repositorio y proyecto Maven | 1 | Naomy | Commits `620e514`, `9d894f4` |
| 2 | Primera versión de la ERS (Word) | 3 | *Por validar* | Documento "Requerimientos POO" (autora de la ficha: Andrea) |
| 3 | Conducir la revisión de requisitos con el cliente | 2 | Andrea | [Videollamada](../Evidencias/sprint-01/imagenes/Videollamada.png) |
| 4 | Migrar la ERS a Markdown por secciones | 2 | Naomy | Commit `ae1e4e1` |
| 5 | Corregir los requisitos específicos | 3 | Ramses | PR #1, `deb862f` |
| 6 | Reformatear los RF y vincularlos con los RE | 3 | Ana Valentina | PR #2, `777f6e5` |
| 7 | Renombrar RF → RE | 1 | Naomy | PR #3, `0cdaa51` |
| 8 | Historias de usuario | 2 | Naomy | PR #4, `723eeed` |
| 9 | RNF de mantenibilidad y portabilidad | 2 | Alejandra | PR #5, `93ebc12` |
| 10 | Revisión de la introducción | 1 | Andrea | PR #6, `7ff306e` |
| 11 | Presentación (diapositivas PDF) | 2 | *Por validar* | [PDF](../Presentación/README.md) |
| 12 | Grabación y edición del video | 3 | *Por validar* (video alojado en la cuenta de Dana) | [Video](../Presentación/README.md) |
| 13 | README y organización del repositorio | 1 | Naomy | PR #7, `420b064` |

## Resultado

> **Pendiente de validar por el equipo.** Las tareas 2, 11 y 12 no tienen un responsable comprobable en el repositorio. El porcentaje final debe calcularse cuando el equipo confirme quién las realizó, para que la métrica refleje el trabajo real de cada integrante.

| Integrante | Tareas | Puntos | Contribución |
|---|---|:-:|:-:|
| Alférez Canché Naomy Jackelyn | 1, 4, 7, 8, 13 | | |
| Medina Pacheco Andrea Ruby | 3, 10 | | |
| Aguilar Gurubel Alejandra | 9 | | |
| Angulo Espadas Ana Valentina | 6 | | |
| Olivar Almaguer Dana | | | |
| Martínez Villanueva Ramses Justo Rashid | 5 | | |
| **Total** | | **26** | **100 %** |

## Evidencia complementaria: commits por autor en la rama `Primera-Entrega`

Datos obtenidos con `git log --no-merges --format='%an' | sort | uniq -c`. Los commits miden actividad en el repositorio, no el esfuerzo total, por eso se usan como evidencia y no como métrica.

| Autor en Git | Integrante | Commits (sin merges) |
|---|---|:-:|
| NaomyAlferez | Naomy | 7 |
| RamsesMartínez | Ramses | 1 |
| Vlaae | Ana Valentina | 1 |
| Alejandra Aguilar | Alejandra | 1 |
| iRubys | Andrea | 1 |
