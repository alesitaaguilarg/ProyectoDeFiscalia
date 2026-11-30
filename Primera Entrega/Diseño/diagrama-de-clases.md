# Diagrama de clases (versión inicial)

Esta primera versión se obtuvo identificando los **sustantivos** de los requisitos (usuario, evaluación, periodo, indicador, respuesta, reporte) como candidatos a clase y los **verbos** (registrar, evaluar, enviar, consultar, exportar) como métodos. La correspondencia con cada requisito está en [correspondencia-requisitos.md](correspondencia-requisitos.md).

```mermaid
classDiagram
    direction LR

    class TipoUsuario {
        <<enumeration>>
        ADMINISTRADOR
        DIRECTOR_AREA
        JEFE_AREA
        PERSONAL
    }
    class TipoEvaluacion {
        <<enumeration>>
        EVALUACION
        AUTOEVALUACION
    }
    class EstadoEvaluacion {
        <<enumeration>>
        PENDIENTE
        EN_PROGRESO
        ENVIADA
    }

    class Usuario {
        -idUsuario: int
        -nombre: String
        -codigoEmpleado: String
        -rfc: String
        -cargo: String
        -puesto: String
        -areaAdscripcion: String
        -fechaIngreso: LocalDate
        -nombreUsuario: String
        -contrasenaHash: String
        -tipoUsuario: TipoUsuario
        +iniciarSesion(usuario, contrasena) boolean
        +cerrarSesion() void
        +recuperarContrasena(codigo, rfc) boolean
        +cumpleAntiguedad() boolean
        +obtenerEvaluacionesAsignadas() List~Evaluacion~
    }

    class Administrador {
        +registrarUsuario(u: Usuario) void
        +modificarUsuario(u: Usuario) void
        +eliminarUsuario(id: int) void
        +consultarUsuario(id: int) Usuario
        +definirPeriodo(inicio, fin) PeriodoEvaluacion
        +consultarResultados(filtro) List~Resultado~
    }

    class PeriodoEvaluacion {
        -idPeriodo: int
        -fechaInicio: LocalDate
        -fechaFin: LocalDate
        -activo: boolean
        +estaVigente() boolean
        +validarDuracion() boolean
    }

    class Evaluacion {
        -idEvaluacion: int
        -tipo: TipoEvaluacion
        -estado: EstadoEvaluacion
        -fechaEnvio: LocalDateTime
        +guardarAvance() void
        +enviar() void
        +estaBloqueada() boolean
    }

    class Indicador {
        -idIndicador: int
        -descripcion: String
        -criterio: String
        -escalaMaxima: int
    }

    class Respuesta {
        -idRespuesta: int
        -valor: int
        -observaciones: String
        +validar() boolean
    }

    class Resultado {
        -promedio: double
        -diferenciaAutoevaluacion: double
        +calcular(evaluaciones) void
    }

    class Reporte {
        -idReporte: int
        -formato: String
        -fechaGeneracion: LocalDateTime
        +generarPDF() File
        +generarExcel() File
        +imprimir() void
    }

    Usuario <|-- Administrador : herencia
    Usuario --> TipoUsuario
    Usuario "0..1" -- "*" Usuario : jefeInmediato
    Usuario "1" -- "*" Evaluacion : evaluador
    Usuario "1" -- "*" Evaluacion : evaluado
    PeriodoEvaluacion "1" o-- "*" Evaluacion : agrupa
    Evaluacion --> TipoEvaluacion
    Evaluacion --> EstadoEvaluacion
    Evaluacion "1" *-- "*" Respuesta : contiene
    Respuesta "*" --> "1" Indicador : responde a
    Administrador "1" ..> "*" Resultado : consulta
    Resultado "*" --> "*" Evaluacion : se calcula de
    Reporte "1" o-- "*" Resultado : presenta
    Administrador "1" ..> "*" Reporte : genera
```

## Clases

| Clase | Responsabilidad |
|---|---|
| **Usuario** | Representa a un servidor público: datos personales, credenciales, rol y jefe inmediato. Calcula si cumple la antigüedad mínima. |
| **Administrador** | Especialización de Usuario para la Directora de Administración: gestiona usuarios y periodos y consulta resultados. |
| **PeriodoEvaluacion** | Proceso de evaluación con fechas de inicio y fin (máximo 30 días). |
| **Evaluacion** | Evaluación o autoevaluación entre un evaluador y un evaluado dentro de un periodo; controla su estado y el bloqueo tras el envío. |
| **Indicador** | Aspecto del desempeño a calificar, definido por la institución. |
| **Respuesta** | Calificación que el evaluador asigna a un indicador dentro de una evaluación. |
| **Resultado** | Información consolidada (promedios y comparativos) calculada a partir de las evaluaciones. |
| **Reporte** | Presentación de resultados exportable a PDF o Excel. |

## Relaciones

| Relación | Tipo | Significado |
|---|---|---|
| Administrador → Usuario | **Herencia** | La Directora es un usuario con permisos adicionales. |
| Usuario → Usuario (jefeInmediato) | **Asociación reflexiva** | Modela la jerarquía director → jefe de área → personal (RE 08). |
| Usuario – Evaluacion | **Asociación** (dos roles) | Un usuario participa como evaluador y como evaluado. En la autoevaluación ambos roles son la misma persona. |
| PeriodoEvaluacion ◇– Evaluacion | **Agregación** | El periodo agrupa evaluaciones; las evaluaciones se conservan en el historial (RE 16). |
| Evaluacion ◆– Respuesta | **Composición** | Las respuestas no existen sin su evaluación. |
| Respuesta → Indicador | **Asociación dirigida** | Cada respuesta califica un indicador. |
| Reporte ◇– Resultado | **Agregación** | Un reporte presenta varios resultados. |
| Administrador ··> Resultado / Reporte | **Dependencia** | La Directora usa estas clases para consultar y exportar. |
