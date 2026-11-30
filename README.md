# Sistema de Evaluación del Desempeño de la Fiscalía General del Estado de Yucatán (SEDFGEY)

## Equipo 4 — Programación Orientada a Objetos

## Tercera entrega

Esta rama contiene la versión final del sistema: código en Java bajo el patrón **Modelo–Vista–Controlador** con base de datos MySQL, pruebas automatizadas y la documentación final.

### Código fuente

| Elemento | Descripción |
| :--- | :--- |
| [`src/main/java/modelo`](src/main/java/modelo) | Entidades JPA del dominio. |
| [`src/main/java/vista`](src/main/java/vista) + [`templates`](src/main/resources/templates) | Vista de inicio de sesión. |
| [`src/main/java/controlador`](src/main/java/controlador) | Validaciones de negocio (usuarios, evaluaciones, periodo, reportes). |
| [`src/main/java/repositorio`](src/main/java/repositorio) | Acceso a datos con Spring Data JPA. |
| [`src/test/java`](src/test/java) | 21 pruebas automatizadas (JUnit 5). |
| [`pom.xml`](pom.xml) | Maven, Java 21, Spring Boot 3. |

Para compilar y probar:

```bash
mvn test
```

### Documentación

Toda la documentación está en [`Tercera Entrega/`](Tercera%20Entrega/README.md), organizada por criterio de la lista de cotejo:

| Carpeta | Descripción |
| :--- | :--- |
| [Producto](Tercera%20Entrega/Producto/README.md) | Evolución del producto en las tres entregas. |
| [Requerimientos](Tercera%20Entrega/Requerimientos/README.md) | RF y RNF finales, priorización, historias de usuario y diagrama de casos de uso final. |
| [Diseño](Tercera%20Entrega/Dise%C3%B1o/README.md) | Diagrama de clases v2, esquema de BD, uso de MVC y verificación de requisitos. |
| [Proceso](Tercera%20Entrega/Proceso/README.md) | Sprints, bitácoras y métrica de contribución del proyecto completo. |
| [Evidencias](Tercera%20Entrega/Evidencias/README.md) | Capturas por periodo. |
| [Presentación](Tercera%20Entrega/Presentaci%C3%B3n/README.md) | Material de la presentación final. |
| [Reflexión](Tercera%20Entrega/Reflexi%C3%B3n/README.md) | Competencias y áreas de mejora. |

### Ramas por entrega

| Rama | Contenido |
| :--- | :--- |
| `Primera-Entrega` | Análisis y especificación de requisitos. |
| `Segunda-Entrega` | Diseño e inicio del desarrollo (capa Modelo). |
| `Tercera-Entrega` | Implementación MVC, base de datos y verificación (esta rama). |
