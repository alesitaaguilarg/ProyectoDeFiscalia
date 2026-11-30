# Correspondencia del diagrama de clases con los RF y RNF

Verifica que cada requisito funcional ([RF 01 – RF 09](../Requerimientos/05-requisitos-funcionales.md)) y no funcional ([RNF 01 – RNF 11](../Requerimientos/06-requisitos-no-funcionales.md)) esté cubierto por al menos una clase del [diagrama de clases v2](diagrama-de-clases.md). La correspondencia con el código y las pruebas está en la [tabla de trazabilidad](Verificación/trazabilidad.md).

| Clase | Atributos / métodos | RF | RNF | Correspondencia |
| :--- | :--- | :--- | :--- | :--- |
| **Administrador** | `registrarUsuario()`, `modificarUsuario()`, `eliminarUsuario()` | RF 01 | RNF 03 | Alta, baja y modificación de servidores públicos. |
| **Administrador** | `establecerPeriodoEvaluacion()` | RF 05 | — | Fechas de inicio y cierre (máximo 30 días). |
| **Usuario** | `iniciarSesion()`, `cerrarSesion()`, `contrasena`, `tipoUsuario` | RF 02 | RNF 03, RNF 04 | Autenticación y control de acceso por rol; contraseña guardada como hash. |
| **Usuario** | `codigoEmpleado`, `rfc`, `fechaIngreso`, `validarAntigüedad()` | RF 01, RF 03, RF 04 | — | Datos obligatorios y antigüedad mínima de 6 meses. |
| **Usuario** | `recuperarContrasena()` | RF 09 | RNF 03 | Restablecimiento de contraseña tras validar la identidad. |
| **ServidorPublico** | `realizarAutoevaluacion()`, `consultarEvaluacionPropia()` | RF 04 | — | Autoevaluación y consulta de su estado. |
| **Evaluacion** | `guardarBorrador()`, `enviarEvaluacion()`, `estado`; relaciones *emite* / *recibe* | RF 03, RF 04 | RNF 04 | Evaluaciones y autoevaluaciones; bloqueo tras el envío. |
| **PeriodoEvaluacion** | `fechaInicio`, `fechaFin`, `activo`, `verificarVigencia()` | RF 05 | RNF 08 | Disponibilidad de las evaluaciones solo dentro del periodo. |
| **Indicador** y **Respuesta** | `criterio`, `calificacion`, `ponderacion`, `valorRespuesta`, `observaciones` | RF 03, RF 06 | RNF 06, RNF 07 | Respuestas persistentes, sin pérdidas ni duplicados, conservadas en el historial. |
| **DirectoraAdministracion** | `consultarResultados()`, `generarReporte()` | RF 07, RF 08 | RNF 03 | Solo la Directora consulta resultados y genera reportes. |
| **Reporte** | `generarReporte()`, `exportar()`, `imprimir()`, `formato` | RF 08 | RNF 01, RNF 11 | Reportes en PDF y Excel dentro de los tiempos establecidos. |
| *(Arquitectura)* | Paquetes `modelo`, `vista`, `controlador`, `repositorio` | — | RNF 10, RNF 11 | Separación en capas MVC (ver [uso de MVC](uso-de-mvc.md)). |
