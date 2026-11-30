# Diagrama de clases (versión 1)

Versión del diagrama de clases que se implementó en el paquete `src/main/java/modelo` durante la segunda entrega. La correspondencia con cada requisito está en [correspondencia-requisitos.md](correspondencia-requisitos.md).

```mermaid
classDiagram
    class Usuario {
        -idUsuario
        -nombre
        -codigoEmpleado
        -rfc
        -cargo
        -puesto
        -areaAdscripcion
        -fechaIngreso
        -nombreUsuario
        -contrasena
        -tipoUsuario
        +iniciarSesion()
        +cerrarSesion()
        +recuperarContrasena()
    }
    class Administrador {
        +registrarUsuario()
        +modificarUsuario()
        +eliminarUsuario()
        +establecerPeriodoEvaluacion()
    }
    class Evaluacion {
        -idEvaluacion
        -tipo
        -fechaRealizacion
        -estado
        -periodoInicio
        -periodoFin
        +guardarBorrador()
        +enviarEvaluacion()
        +validarAntigüedad()
    }
    class PeriodoEvaluacion {
        -idPeriodo
        -fechaInicio
        -fechaFin
        -activo
        +verificarVigencia()
    }
    class Indicador {
        -idIndicador
        -descripcion
        -criterio
        -calificacion
    }
    class Respuesta {
        -idRespuesta
        -valorRespuesta
        -observaciones
    }
    class Reporte {
        -idReporte
        -tipoReporte
        -formato
        -fechaGeneracion
        +generarReporte()
        +exportar()
        +imprimir()
    }

    Usuario <|-- Administrador
    Usuario "1" -- "*" Evaluacion : realiza
    PeriodoEvaluacion "1" -- "*" Evaluacion : rige
    Evaluacion "1" *-- "*" Indicador : contiene
    Indicador "1" -- "1" Respuesta : recibe
    Administrador "1" -- "*" Reporte : genera
```

## Clases

| Clase | Responsabilidad | Archivo en el código |
| :--- | :--- | :--- |
| **Usuario** | Datos del servidor público, credenciales, tipo de usuario y operaciones de sesión. | [`Usuario.java`](../../src/main/java/modelo/Usuario.java) |
| **Administrador** | Especialización de Usuario: gestiona usuarios y establece el periodo de evaluación. | [`Administrador.java`](../../src/main/java/modelo/Administrador.java) |
| **Evaluacion** | Evaluación o autoevaluación (atributo `tipo`) con su estado, borrador y envío. | [`Evaluacion.java`](../../src/main/java/modelo/Evaluacion.java) |
| **PeriodoEvaluacion** | Fechas de inicio y fin del proceso y verificación de vigencia. | [`PeriodoEvaluacion.java`](../../src/main/java/modelo/PeriodoEvaluacion.java) |
| **Indicador** | Aspecto del desempeño que se califica. | [`Indicador.java`](../../src/main/java/modelo/Indicador.java) |
| **Respuesta** | Valor y observaciones que se registran para un indicador. | [`Respuesta.java`](../../src/main/java/modelo/Respuesta.java) |
| **Reporte** | Generación, exportación e impresión de resultados. | [`Reporte.java`](../../src/main/java/modelo/Reporte.java) |

## Relaciones

| Relación | Tipo | Significado |
| :--- | :--- | :--- |
| Usuario ◁— Administrador | Herencia | El administrador es un usuario con operaciones de gestión adicionales. |
| Usuario 1 — * Evaluacion (*realiza*) | Asociación | Un usuario realiza varias evaluaciones o autoevaluaciones. |
| PeriodoEvaluacion 1 — * Evaluacion (*rige*) | Asociación | Cada evaluación pertenece a un periodo. |
| Evaluacion 1 ◆— * Indicador (*contiene*) | Composición | Los indicadores forman parte de la evaluación (`List<Indicador>` en el código). |
| Indicador 1 — 1 Respuesta (*recibe*) | Asociación | Cada indicador recibe una respuesta. |
| Administrador 1 — * Reporte (*genera*) | Asociación | El administrador genera los reportes. |

## Cambios respecto a la primera entrega

En la primera entrega se identificaron las clases candidatas a partir de los sustantivos de los requisitos. En esta versión:

- Se **ajustó el modelo al código**: cada clase del diagrama tiene su archivo `.java` en el paquete `modelo`.
- La evaluación y la autoevaluación se representan con **una sola clase** (`Evaluacion`) diferenciada por el atributo `tipo`.
- Se agregó la **composición** Evaluacion–Indicador y la asociación con `PeriodoEvaluacion`.
- La **generación de reportes** quedó a cargo de `Administrador`.

**Pendientes detectados para la siguiente versión:** la asociación *realiza* no distingue al evaluador del evaluado, y la Directora de Administración no está separada del administrador técnico. Ambos puntos se resuelven en la versión 2 del diagrama (tercera entrega).
