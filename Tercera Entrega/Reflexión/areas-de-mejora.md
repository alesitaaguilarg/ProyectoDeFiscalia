# Áreas de Mejora y Retrospectiva Constructiva del Curso

**Proyecto:** Sistema de Evaluación del Desempeño de la Fiscalía General del Estado de Yucatán (SEDFGEY)  
**Equipo de Desarrollo:** Alférez Canché Naomy, Medina Pacheco Andrea, Angulo Espadas Ana Valentina, Aguilar Gurubel Alejandra, Martínez Villanueva Ramses, Oliva Almaguer Dana  

---

## 1. Introducción

A lo largo del desarrollo de las tres entregas del sistema **SEDFGEY**, el curso permitió aplicar de manera práctica el ciclo de vida de la ingeniería de software: desde el levantamiento de especificaciones (SRS) y el modelado orientado a objetos, hasta la implementación bajo el patrón **Modelo-Vista-Controlador (MVC)**, el diseño de persistencia relacional y la gestión ágil mediante **Scrum y GitHub**.

---

## 2. Áreas de Mejora Identificadas y Propuestas Alternativas

### 2.1 Transición abrupta entre el análisis documental (SRS) y la arquitectura de código
* **Situación observada:** En la **Primera Entrega**, el enfoque se centró exclusivamente en una Especificación de Requisitos de Software (SRS) muy extensa (20 requisitos específicos, 12 funcionales y múltiples subsecciones normativas) sin validación arquitectónica temprana. Al llegar a la **Segunda Entrega**, el equipo tuvo que reestructurar por completo el repositorio, sintetizar los requisitos a la mitad, priorizar con MoSCoW y diseñar desde cero los diagramas UML y las clases base en Java en un lapso reducido.
* **Impacto en el proyecto:** Generó retrabajo documental significativo y provocó que las primeras decisiones de modelado (como tener un solo rol especializado de `Administrador` o una relación genérica en `Evaluacion`) tuvieran que rediseñarse en la Tercera Entrega al aterrizar la base de datos y los controladores.
* **Propuesta alternativa:**
  * Integrar un **prototipo de baja fidelidad (wireframes)** y un **diagrama de casos de uso preliminar** desde la Primera Entrega, reduciendo la extensión narrativa repetitiva del SRS.
  * Introducir la técnica de priorización **MoSCoW** desde el levantamiento inicial para que el equipo identifique el Producto Mínimo Viable (MVP) antes de comenzar a diseñar clases.

---

### 2.2 Secuencia entre el Diagrama de Clases, el Esquema de Base de Datos y la Codificación MVC
* **Situación observada:** La codificación de las clases en Java (`src/main/java/modelo`) arrancó en la Segunda Entrega antes de contar con un esquema formal de base de datos relacional (`Esquema-de-BD.sql`), el cual se elaboró hasta la Tercera Entrega.
* **Impacto en el proyecto:** Al construir la persistencia posteriormente, fue necesario ajustar atributos, tipos de datos (como `contrasena_hash` y `ponderacion`) y llaves foráneas (`id_usuario_emisor` e `id_usuario_receptor`) que no estaban contemplados en la primera versión del modelo en Java.
* **Propuesta alternativa:**
  * Vincular el diseño del **Diagrama de Clases** y el **Modelo Entidad-Relación (ER)** como un mismo hito indivisible antes de iniciar la programación de las capas de acceso a datos y controladores.
  * Proporcionar una plantilla o guía breve de buenas prácticas sobre cómo mapear herencia y relaciones muchos-a-muchos/dobles asociaciones entre UML, SQL y Java.

---

### 2.3 Sobrecarga administrativa en la documentación de gestión y métricas
* **Situación observada:** Durante la Segunda y Tercera Entrega se solicitó mantener simultáneamente múltiples registros de seguimiento: tablero Kanban en GitHub Projects, Issues individuales, ramas y Pull Requests, bitácoras detalladas por reunión (`Gestión-del-proceso.md`), evidencia de sprints (`Descripción-del-proceso.md`), tablas de trazabilidad duplicadas y matrices de contribución individual por puntos.
* **Impacto en el proyecto:** En momentos críticos de desarrollo (como la integración de controladores, vistas y pruebas de verificación), gran parte del tiempo del equipo se destinó a redactar y sincronizar documentos administrativos repetitivos entre carpetas en lugar de invertirlo en pruebas funcionales, conexión real a la base de datos y pulido de la interfaz gráfica.
* **Propuesta alternativa:**
  * Unificar las **Bitácoras de Reuniones** y la **Evidencia de Sprints** en un solo artefacto ligero por iteración, aprovechando directamente los reportes nativos de GitHub (historial de commits, Pull Requests cerrados y tableros automatizados) como evidencia principal de participación, sin requerir capturas o tablas manuales redundantes.

---

### 2.4 Formato y tiempos de las entregas finales (Demo, documentación y video)
* **Situación observada:** En el Sprint 4 de la Tercera Entrega confluyeron simultáneamente el cierre técnico del sistema (integración de MVC, pruebas de verificación y corrección de errores) con la elaboración de múltiples documentos reflexivos, la traducción y ensayo de un guion en inglés de 10 minutos, la grabación y edición de video y la revisión de URLs.
* **Impacto en el proyecto:** La concentración de entregables audiovisuales y documentales en la última semana reduce el margen disponible para ejecutar pruebas integrales de sistema y resolver conflictos de integración en las ramas de GitHub (`Pull Requests`).
* **Propuesta alternativa:**
  * Establecer un **congelamiento de código (code freeze)** al menos 3 días antes de la entrega audiovisual, o dividir la evaluación final en dos momentos: primero la entrega técnica del repositorio funcional y posteriormente la defensa/presentación del producto.

---

## 3. Conclusión General

A pesar de los retos de coordinación enfrentados inicialmente —especialmente durante la Segunda Entrega—, la estructura iterativa del curso permitió que el equipo desarrollara resiliencia, adoptara flujos reales de control de versiones mediante ramas y *Pull Requests*, y comprendiera la importancia de la trazabilidad entre requisitos, diseño y código. Implementar los ajustes propuestos permitiría equilibrar aún mejor la carga documental frente al desarrollo técnico, maximizando la calidad del software resultante.