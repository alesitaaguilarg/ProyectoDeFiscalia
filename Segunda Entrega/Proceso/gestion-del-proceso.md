# Bitácoras de Reuniones

## Herramientas de monitoreo y seguimiento

| Herramienta | Para qué se usó |
| :--- | :--- |
| **Grupo de mensajería del equipo** | Canal de todas las reuniones: acuerdos, dudas, revisión de avances y recordatorios de entrega. |
| **GitHub Issues (`ProyectoDeFiscalia`)** | Cada actividad de los sprints tiene su issue con responsable asignado, de modo que se ve qué está pendiente y qué ya se cerró. |
| **Ramas (branches) y pull requests** | Cada integrante trabajó en su rama y los cambios se integraron por pull request. |
| **Descripción del proceso (`descripcion-del-proceso.md`)** | Planeación y seguimiento de los 4 sprints: actividades, responsables y entregables. |
| **Bitácoras de reuniones (`gestion-del-proceso.md`)** | Registro de acuerdos, resolución de conflictos, tareas, responsables y productos de cada sprint. |

---

## Bitácora – Primer Sprint

| Reunión (virtual, por mensajes) | Acuerdos y resolución de conflictos | Tareas realizadas y responsables | Productos resultantes |
| :--- | :--- | :--- | :--- |
| **Reunión inicial** | Se acordó trabajar con Scrum en sprints semanales y repartir los roles según el perfil de cada integrante. Se quedó en trabajar directamente en el repositorio de GitHub, sin documentos sueltos en otras plataformas, y en que Dana armara la descripción del proceso mientras Naomy creaba las ramas y organizaba las carpetas. | • **Dana:** Elaboró la estructura base de la descripción del proceso con la planeación del ciclo inicial.<br>• **Naomy:** Creó las ramas de trabajo, estructuró las carpetas y documentó el README. | `descripcion-del-proceso.md` y rama Segunda Entrega. |
| **Seguimiento de requisitos e historias** | Se acordó que Alejandra y Ana reorganizaran los requisitos separando los funcionales de los no funcionales, que Andrea y Ramses redactaran las historias de usuario con sus criterios de aceptación y que Alejandra hiciera el diagrama de casos de uso. Las dudas sobre cómo usar el repositorio se resolvieron por mensajes. | • **Alejandra y Ana:** Reorganizaron los requisitos (RF y RNF).<br>• **Andrea y Ramses:** Redactaron las historias de usuario con criterios de aceptación y casos de excepción.<br>• **Alejandra:** Elaboró el diagrama de casos de uso.<br>• **Dana:** Registró la reunión inicial, los acuerdos y las tareas. | [`07-priorizacion-requisitos.md`](../Requerimientos/07-priorizacion-requisitos.md), `historias-de-usuario.md`, `casos-de-uso.md` y `gestion-del-proceso.md`. |

---

## Bitácora – Segundo Sprint

| Reunión (virtual, por mensajes) | Acuerdos y resolución de conflictos | Tareas realizadas y responsables | Productos resultantes |
| :--- | :--- | :--- | :--- |
| **Revisión del sprint anterior y diseño** | Se acordó partir de los requisitos reorganizados que Alejandra y Ana actualizaran el diagrama de clases. Dana registrara los avances y las dudas que fueran surgiendo durante el sprint. | • **Alejandra y Ana:** Actualizaron el diagrama de clases con relaciones, atributos y definición de clases.<br>• **Dana:** Registró los avances, dudas y acuerdos. | `Diagrama-de-clases.md` (nueva versión) y `gestion-del-proceso.md`. |
| **Integración y trazabilidad** | Se acordó que Naomy elaborara la tabla de correspondencia entre requisitos y clases para comprobar que todos los requisitos estuvieran cubiertos, y que Alejandra y Ana ajustaran el diagrama si faltaba alguna clase. Dana actualizaría la documentación del sprint con los avances del diseño. | • **Naomy:** Elaboró la tabla de correspondencia entre requisitos y clases.<br>• **Alejandra y Ana:** Ajustaron el diagrama.<br>• **Dana:** Actualizó la documentación del sprint con los avances del diseño y la trazabilidad de componentes. | `Correspondencia_Requisitos.md` y `descripcion-del-proceso.md` |

---

## Bitácora – Tercer Sprint

| Reunión (virtual, por mensajes) | Acuerdos y resolución de conflictos | Tareas realizadas y responsables | Productos resultantes |
| :--- | :--- | :--- | :--- |
| **Planeación de la implementación** | Se acordó implementar el MVC por paquetes (Modelo, Vista y Controlador) a partir del diagrama de clases, y que Naomy, Andrea y Dana se repartieran los paquetes. Se definió el tamaño del sprint y las actividades de implementación, y se quedó en que Naomy hiciera el comparativo de evolución del producto. | • **Naomy, Andrea y Dana:** Programaron y estructuraron los paquetes base y las clases del sistema.<br>• **Naomy:** Elaboró el comparativo de evolución del producto entre la primera y la segunda entrega.<br>• **Dana:** Documentó la planeación y el tamaño del sprint. | Estructura base del MVC en la rama de trabajo y `descripcion-del-proceso.md`  |
| **Seguimiento del tablero y presentación** | Se revisó el tablero de issues y se listaron los pendientes para la recta final. Se quedó en que Ana y Ramses terminaran el guion y las diapositivas con un discurso claro y no demasiado técnico, y en que Naomy, Andrea y Dana siguieran con el MVC. | • **Naomy, Andrea y Dana:** Continuaron con la implementación del MVC.<br>• **Ana y Ramses:** Redactaron el guion estructurado y diseñaron las diapositivas.<br>• **Dana:** Registró los acuerdos, el seguimiento del tablero y los pendientes. | Código MVC en la rama de trabajo, [`evolucion-del-producto.md`](../Producto/evolucion-del-producto.md), borrador de Presentación y `gestion-del-proceso.md`. |

---

## Bitácora – Cuarto Sprint 

| Reunión (virtual, por mensajes) | Acuerdos y resolución de conflictos | Tareas realizadas y responsables | Productos resultantes |
| :--- | :--- | :--- | :--- |
| **Organización del cierre** | Se acordó el orden de participación en el video  | • **Ramses:** Coordinó la grabación y la edición del video.<br>• **Andrea y Ramses:** Redactaron las competencias genéricas y específicas.<br>• **Alejandra:** Calculó la métrica de contribución individual. | Guion final, orden de intervención y borrador de `relacion-competencias.md`. |
| **Revisión final** | Cada integrante envió su parte grabada a Ramses y, con el video editado, se revisó que quedara completo y claro. También se revisó que la métrica reflejara el trabajo de cada integrante y que los entregables estuvieran en el repositorio. | • **Ramses:** Realizó la edición final del video.<br>• **Alejandra:** Verificó la métrica con las evidencias del repositorio.<br>• **Dana:** Integró y completó la evidencia de sprints y registró los acuerdos finales.<br>• **Naomy:** Verificó los issues cerrados y las ramas. | `Presentación` , `relacion-competencias.md`, [`metrica-contribucion-individual.md`](metrica-contribucion-individual.md), `descripcion-del-proceso.md` y `gestion-del-proceso.md`. |

---

## Evidencia de mejor coordinación de la gestión y del proceso

| Aspecto | Al inicio (Sprint 1) | Al cierre (Sprint 4) |
| :--- | :--- | :--- |
| **Uso del repositorio** | Reparto de ramas y carpetas, y dudas sobre cómo usar el repositorio. | Todos trabajan en su rama y los cambios se integran por pull request. |
| **Asignación de tareas** | Reparto general de roles y descripción del proceso. | Cada reunión deja tareas con responsable, y cada una tiene su issue. |
