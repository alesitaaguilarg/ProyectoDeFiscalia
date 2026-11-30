# Diagrama de clases (versión 2, final)

Versión final del diagrama de clases. Los cambios respecto a la versión 1 (segunda entrega) se explican en [cambios-diagrama-de-clases.md](cambios-diagrama-de-clases.md) y su traducción a tablas, en el [esquema de base de datos](esquema-de-bd.md).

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
        +validarAntigüedad()
    }
    class Administrador {
        +registrarUsuario()
        +modificarUsuario()
        +eliminarUsuario()
        +establecerPeriodoEvaluacion()
    }
    class DirectoraAdministracion {
        +consultarResultados()
        +generarReporte()
    }
    class ServidorPublico {
        +realizarAutoevaluacion()
        +consultarEvaluacionPropia()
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
        -ponderacion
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
    Usuario <|-- DirectoraAdministracion
    Usuario <|-- ServidorPublico
    Usuario "1" -- "*" Evaluacion : emite
    Usuario "1" -- "*" Evaluacion : recibe
    PeriodoEvaluacion "1" -- "*" Evaluacion : rige
    Evaluacion "1" *-- "*" Indicador : contiene
    Indicador "1" -- "1" Respuesta : recibe
    DirectoraAdministracion "1" -- "*" Reporte : genera
```

## Relaciones

| Relación | Tipo | Significado |
| :--- | :--- | :--- |
| Usuario ◁— Administrador, DirectoraAdministracion, ServidorPublico | Herencia | Los tres roles comparten datos de acceso y métodos de sesión. |
| Usuario 1 — * Evaluacion (*emite*) | Asociación | Quien evalúa. |
| Usuario 1 — * Evaluacion (*recibe*) | Asociación | Quien es evaluado; en la autoevaluación coincide con el emisor. |
| PeriodoEvaluacion 1 — * Evaluacion (*rige*) | Asociación | Cada evaluación pertenece a un periodo. |
| Evaluacion 1 ◆— * Indicador (*contiene*) | Composición | Los indicadores no existen sin su evaluación. |
| Indicador 1 — 1 Respuesta (*recibe*) | Asociación | Cada indicador recibe una respuesta. |
| DirectoraAdministracion 1 — * Reporte (*genera*) | Asociación | Solo la Directora genera reportes. |

## Diferencias con el código entregado

| Elemento del diagrama | Estado en `src/main/java/modelo` |
| :--- | :--- |
| `DirectoraAdministracion` y `ServidorPublico` | No existen como clases; el rol se distingue con el atributo `tipoUsuario` de `Usuario`. |
| Relaciones *emite* / *recibe* | Definidas en el esquema SQL (`id_usuario_emisor`, `id_usuario_receptor`); aún no son atributos en `Evaluacion.java`. |
| `ponderacion` en `Indicador` | Definida en el esquema SQL; pendiente en `Indicador.java`. |

Estas diferencias son los siguientes pasos para alinear por completo el modelo con el diseño.
