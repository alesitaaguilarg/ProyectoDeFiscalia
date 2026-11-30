# Tabla de trazabilidad de requisitos

Conecta cada requisito con su historia de usuario, caso de uso, clases del diseño, código implementado y prueba de verificación. El estado se determinó revisando el código de la rama `Tercera-Entrega` y ejecutando `mvn test` (ver [resultados](resultados-de-verificacion.md)).

**Estados:** ✅ implementado y verificado · 🟨 parcial (validaciones implementadas y probadas; falta pantalla o flujo completo) · ⬜ pendiente.

## Requisitos funcionales

| RF | HU / CU | Clases (diseño) | Código | Prueba | Estado |
| :--- | :--- | :--- | :--- | :--- | :---: |
| **RF 01** Registro y administración de usuarios | HU 01 / CU 01 | `Administrador`, `Usuario` | [`UsuarioControlador`](../../../src/main/java/controlador/UsuarioControlador.java): `validarDatosRegistro()`, `validarCodigoEmpleado()`, `validarRFC()`, `validarModificarUsuario()`, `validarEliminarUsuario()`; [`UsuarioRepository`](../../../src/main/java/repositorio/UsuarioRepository.java): `existsByRfc()`, `existsByCodigoEmpleado()` | `UsuarioControladorTest` | 🟨 |
| **RF 02** Autenticación y control de acceso | HU 02 / CU 02 | `Usuario` | [`UsuarioVista`](../../../src/main/java/vista/UsuarioVista.java): `mostrarLogin()`, `procesarLogin()`; `UsuarioControlador.validarCredenciales()`, `validarAdministrarUsuarios()`; [`login.html`](../../../src/main/resources/templates/login.html) | `UsuarioControladorTest`, `UsuarioVistaTest` | 🟨 |
| **RF 03** Evaluación de desempeño | HU 03 / CU 03 | `Evaluacion`, `Indicador`, `Respuesta` | [`EvaluacionControlador`](../../../src/main/java/controlador/EvaluacionControlador.java): `validarAsignacion()`, `validarAntiguedad()`, `validarEvaluacionUnica()`, `validarModificacion()`, `validarEnvio()` | `EvaluacionControladorTest` | 🟨 |
| **RF 04** Autoevaluación | HU 04 / CU 04 | `ServidorPublico`, `Evaluacion` | `EvaluacionControlador.validarAutoEvaluacion()`, `validarAntiguedad()` | `EvaluacionControladorTest` | 🟨 |
| **RF 05** Control del periodo | HU 05 / CU 05 | `PeriodoEvaluacion` | [`PeriodoEvaluacionControlador`](../../../src/main/java/controlador/PeriodoEvaluacionControlador.java): `validarPeriodo()`, `validarFechaActual()`; `PeriodoEvaluacionRepository` | `PeriodoEvaluacionControladorTest` | 🟨 |
| **RF 06** Almacenamiento e historial | HU 06 / CU 06 | `Evaluacion`, `Indicador`, `Respuesta` | Entidades JPA en [`modelo`](../../../src/main/java/modelo); repositorios en [`repositorio`](../../../src/main/java/repositorio); tablas en [`esquema-de-bd.sql`](../esquema-de-bd.sql) | Revisión del esquema | ✅ |
| **RF 07** Consulta de resultados | HU 07 / CU 07 | `DirectoraAdministracion`, `Reporte` | [`ReporteControlador`](../../../src/main/java/controlador/ReporteControlador.java): `validarAccesoResultados()`, `validarDatosGrafica()`, `validarComparacion()`, `validarResultadoHistorico()` | `ReporteControladorTest` | 🟨 |
| **RF 08** Reportes PDF / Excel | HU 08 / CU 08 | `Reporte` | `Reporte` (entidad); `ReporteRepository` | — | ⬜ |
| **RF 09** Recuperación de credenciales | HU 09 / CU 09 | `Usuario` | `Usuario.recuperarContrasena()` (método vacío) | — | ⬜ |

## Requisitos no funcionales

| RNF | Evidencia en el diseño o el código | Verificación | Estado |
| :--- | :--- | :--- | :---: |
| RNF 01 Tiempos de respuesta | — | Requiere el sistema desplegado. | ⬜ |
| RNF 02 Concurrencia | — | Requiere el sistema desplegado. | ⬜ |
| RNF 03 Control de acceso | Validaciones por rol en `UsuarioControlador` y `ReporteControlador`. | Pruebas automatizadas de acceso por rol. | 🟨 |
| RNF 04 Integridad | Bloqueo tras el envío (`validarModificacion()`); columna `contrasena_hash` en el esquema. | Pruebas de bloqueo. Falta cifrar la contraseña en `Usuario` (hoy es un `String` sin hash). | 🟨 |
| RNF 05 Usabilidad | Plantilla `login.html` con Bootstrap y mensajes de error. | Revisión informal pendiente con usuarios. | ⬜ |
| RNF 06 Tolerancia a fallos | Llaves foráneas y `ON DELETE CASCADE` en el esquema. | Requiere pruebas con base de datos. | ⬜ |
| RNF 07 Historial | Tabla `evaluacion` ligada a `periodo_evaluacion`. | Revisión del esquema. | 🟨 |
| RNF 08 Disponibilidad | — | Requiere monitoreo en producción. | ⬜ |
| RNF 09 Recuperación | — | Requiere el sistema desplegado. | ⬜ |
| RNF 10 Mantenibilidad | Paquetes `modelo`, `vista`, `controlador`, `repositorio`; dependencias con Maven. | Revisión de la estructura del código. | ✅ |
| RNF 11 Portabilidad | Spring Boot (multiplataforma), HTML5 y Bootstrap. | Falta probar en Chrome, Edge y Firefox. | 🟨 |

## Resumen

| Estado | RF | RNF |
| :--- | :---: | :---: |
| ✅ Implementado y verificado | 1 | 1 |
| 🟨 Parcial | 6 | 4 |
| ⬜ Pendiente | 2 | 6 |
