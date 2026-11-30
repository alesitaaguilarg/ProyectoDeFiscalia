# Correspondencia del diagrama de clases con los requisitos

Esta tabla permite verificar que cada requisito funcional (RF) y los principales requisitos no funcionales (RNF) están cubiertos por al menos una clase del [diagrama de clases](diagrama-de-clases.md).

## Requisitos funcionales

| RF | Requisito | Clase(s) | Atributos / métodos que lo atienden |
|---|---|---|---|
| RF 01 | Registro y administración de usuarios | Administrador, Usuario | `registrarUsuario()`, `modificarUsuario()`, `eliminarUsuario()`, `consultarUsuario()`; atributos `codigoEmpleado`, `rfc`, `cargo`, `puesto`, `areaAdscripcion` |
| RF 02 | Autenticación y control de acceso | Usuario, TipoUsuario | `iniciarSesion()`, `cerrarSesion()`, `tipoUsuario`, `contrasenaHash` |
| RF 03 | Aplicación de evaluación de desempeño | Evaluacion, Usuario (jefeInmediato), Respuesta, Indicador | `obtenerEvaluacionesAsignadas()`, `guardarAvance()`, `enviar()`, asociación reflexiva `jefeInmediato` |
| RF 04 | Aplicación de autoevaluación | Evaluacion, TipoEvaluacion | `tipo = AUTOEVALUACION`, `enviar()` |
| RF 05 | Validación de antigüedad | Usuario | `fechaIngreso`, `cumpleAntiguedad()` |
| RF 06 | Control del periodo de evaluación | PeriodoEvaluacion, Administrador, Evaluacion | `definirPeriodo()`, `validarDuracion()`, `estaVigente()`, `estaBloqueada()` |
| RF 07 | Almacenamiento de respuestas e historial | Respuesta, Evaluacion, PeriodoEvaluacion | Composición Evaluacion–Respuesta; agregación Periodo–Evaluacion; `fechaEnvio`, `estado` |
| RF 08 | Consulta de resultados | Resultado, Administrador | `consultarResultados()`, `calcular()`, `diferenciaAutoevaluacion` |
| RF 09 | Generación de reportes | Reporte | `generarPDF()`, `generarExcel()` |
| RF 10 | Impresión y exportación | Reporte | `imprimir()`, `formato` |
| RF 11 | Recuperación de credenciales | Usuario | `recuperarContrasena()` |
| RF 12 | Mensajes de error y validaciones | Respuesta, PeriodoEvaluacion, Usuario | `validar()`, `validarDuracion()`, `cumpleAntiguedad()` (los mensajes se mostrarán en la capa de vista) |

## Requisitos no funcionales

| RNF | Clase(s) / decisión de diseño | Cómo se atiende |
|---|---|---|
| RNF 04 – Control de acceso | Usuario, TipoUsuario | El rol determina las funciones disponibles. |
| RNF 05 – Contraseñas cifradas | Usuario | Se guarda `contrasenaHash`, nunca la contraseña en claro. |
| RNF 08 – Integridad | Evaluacion, EstadoEvaluacion | Una evaluación `ENVIADA` queda bloqueada (`estaBloqueada()`). |
| RNF 14 – Mantenibilidad | Diseño general | Separación en clases de dominio para implementar después un patrón MVC. |
