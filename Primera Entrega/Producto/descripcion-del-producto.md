# Descripción del producto

## ¿Qué es?

El **Sistema de Evaluación del Desempeño de la Fiscalía General del Estado de Yucatán (SEDFGEY)** es una aplicación web, de uso interno, que permite aplicar, registrar y consultar las evaluaciones de desempeño laboral de los servidores públicos de la Fiscalía.

## Objetivo del producto

### Objetivo general

Medir y evaluar el rendimiento laboral de los servidores públicos de la Fiscalía General del Estado de Yucatán con base en los estándares y objetivos de desempeño establecidos por la institución.

### Objetivos específicos

- Facilitar la administración, medición y registro de los resultados de las evaluaciones de desempeño laboral.
- Proveer un mecanismo de consulta y seguimiento continuo de los resultados para los usuarios autorizados del sistema.
- Garantizar que las funcionalidades del sistema se adapten a las necesidades del personal institucional (entre 20 y 60 años) dentro del alcance delimitado por los requerimientos del proyecto.

## Usuarios del producto

| Usuario | Qué hace en el sistema |
|---|---|
| **Directora de Administración** (administrador) | Registra y administra usuarios, define el periodo de evaluación y es la única que consulta, imprime y exporta resultados. |
| **Directores de área** | Evalúan a los jefes de área a su cargo y realizan su autoevaluación. |
| **Jefes de área** | Evalúan al personal administrativo y operativo a su cargo y realizan su autoevaluación. |
| **Personal administrativo y operativo** | Realiza su autoevaluación. |

## Alcance

El sistema **incluye**:

1. **Gestión de usuarios:** registro, modificación, baja y consulta de servidores públicos (nombre, código de empleado, RFC sin homoclave, cargo, puesto y área de adscripción).
2. **Autenticación y control de acceso por rol:** inicio de sesión con usuario y contraseña; cada rol solo ve sus funciones.
3. **Evaluación de desempeño jerárquica:** directores evalúan a jefes de área; jefes de área evalúan al personal a su cargo.
4. **Autoevaluación** de cada servidor público.
5. **Reglas del proceso:** antigüedad mínima de 6 meses, una sola evaluación por persona asignada, bloqueo tras el envío y periodo de aplicación de máximo 30 días.
6. **Almacenamiento e historial** de respuestas asociadas a evaluador, evaluado y proceso.
7. **Consulta de resultados** en tablas, gráficas de barras y de pastel, comparativos evaluación vs. autoevaluación, y **reportes en PDF y Excel**.

El detalle completo está en la [Especificación de Requisitos](../Requerimientos/README.md).

## Limitaciones

- **Solo red institucional:** el sistema únicamente es accesible desde equipos conectados a la red de la Fiscalía; no habrá acceso desde Internet ni aplicación móvil.
- **Solo evaluación del desempeño:** no cubre nómina, control de asistencia, expedientes de personal ni otros procesos de recursos humanos.
- **Sin integración inicial** con otros sistemas o bases de datos institucionales; los datos del personal se capturan en el propio sistema.
- **Indicadores definidos por la institución:** el sistema aplica los indicadores y criterios que proporcione la Fiscalía; no los diseña.
- **Resultados restringidos:** los evaluados y evaluadores no pueden consultar resultados; solo la Directora de Administración.
- **Fuera del alcance inicial** (posibles mejoras): notificaciones y recordatorios, nuevos roles, análisis de tendencias y reportes automatizados (ver [Evolución previsible](../Requerimientos/02-descripcion-general.md#26-evolución-previsible-del-sistema)).
