# Casos de uso (versión final)

Versión refinada del diagrama y la especificación de casos de uso de la [segunda entrega](https://github.com/proyectofiscalia/ProyectoDeFiscalia/blob/Segunda-Entrega/Segunda%20Entrega/Requerimientos/casos-de-uso.md). La numeración de los casos de uso (CU) coincide con la de los RF y las historias de usuario (HU). Los actores corresponden a las clases del [diagrama de clases v2](../Diseño/diagrama-de-clases.md).

## Cambios respecto a la segunda entrega

| Cambio | Motivo |
| :--- | :--- |
| El actor *Administrador* se divide en **Administrador del sistema** y **Directora de Administración** (que hereda del primero). | Refleja las clases `Administrador` y `DirectoraAdministracion` del diagrama de clases v2: la Directora conserva la gestión de usuarios (como valida `UsuarioControlador`) y además es la única que consulta resultados y genera reportes. |
| El *Servidor público* se relaciona con la clase `ServidorPublico`; el *Evaluador* lo especializa. | Las relaciones *emite* / *recibe* de `Evaluacion` distinguen a quien evalúa de quien es evaluado. |
| Nuevos casos: **Cerrar sesión**, **Consultar estado de mis evaluaciones**, **Calcular resultado ponderado**, **Comparar evaluación vs. autoevaluación** y **Consultar historial**. | Surgen de los métodos `cerrarSesion()`, `consultarEvaluacionPropia()`, del atributo `ponderacion` de `Indicador` y de las validaciones de `ReporteControlador`. |
| La base de datos se identifica como **MySQL (`sedfgey`)**. | Se diseñó el [esquema de base de datos](../Diseño/esquema-de-bd.md) y se conectó con JPA. |
| Cada caso muestra su **estado de implementación**. | Permite contrastar el diseño con el código entregado (ver [trazabilidad](../Diseño/Verificación/trazabilidad.md)). |

## Actores

| Actor | Clase | Tipo | Descripción |
| :--- | :--- | :--- | :--- |
| **Administrador del sistema** | `Administrador` | Principal | Gestiona usuarios y define el periodo de evaluación. |
| **Directora de Administración** | `DirectoraAdministracion` | Principal | Especializa al administrador: además consulta resultados, compara, revisa el historial y genera reportes. |
| **Servidor público** | `ServidorPublico` | Principal | Inicia sesión, realiza su autoevaluación y consulta el estado de sus evaluaciones. |
| **Evaluador** (director o jefe de área) | `ServidorPublico` que *emite* evaluaciones | Principal | Especializa al servidor público: evalúa al personal a su cargo. |
| **Base de datos MySQL** | Repositorios JPA | Secundario | Persiste usuarios, periodos, evaluaciones, indicadores, respuestas y reportes. |

## Diagrama de casos de uso

```mermaid
flowchart LR
    ADM(["👤 Administrador<br/>del sistema"])
    DIR(["👤 Directora de<br/>Administración"])
    SP(["👤 Servidor público"])
    EVA(["👤 Evaluador<br/>(director / jefe de área)"])
    BD[("Base de datos<br/>MySQL sedfgey")]

    subgraph SEDFGEY["Sistema SEDFGEY — versión final"]
        direction TB
        CU02(["CU 02 Iniciar sesión"])
        CS(["Cerrar sesión"])
        CU09(["CU 09 Recuperar credenciales"])
        CU01(["CU 01 Gestionar usuarios"])
        CU05(["CU 05 Definir periodo de evaluación"])
        CU03(["CU 03 Evaluar desempeño"])
        CU04(["CU 04 Realizar autoevaluación"])
        EST(["Consultar estado de<br/>mis evaluaciones"])
        CU06(["CU 06 Almacenar respuestas e historial"])
        CU07(["CU 07 Consultar resultados"])
        CU08(["CU 08 Generar reportes PDF / Excel"])
        VA(["Validar antigüedad ≥ 6 meses"])
        VP(["Verificar vigencia del periodo"])
        VF(["Validar formatos<br/>(código, RFC)"])
        GB(["Guardar borrador"])
        POND(["Calcular resultado ponderado"])
        CMP(["Comparar evaluación<br/>vs. autoevaluación"])
        HIS(["Consultar historial"])
        GR(["Ver gráficas"])
    end

    ADM --- CU02
    ADM --- CU01
    ADM --- CU05
    DIR -. "generalización" .-> ADM
    DIR --- CU07
    DIR --- CU08
    SP --- CU02
    SP --- CS
    SP --- CU09
    SP --- CU04
    SP --- EST
    EVA -. "generalización" .-> SP
    EVA --- CU03

    CU01 -. "«include»" .-> VF
    CU01 -. "«include»" .-> VA
    CU02 -. "«include»" .-> VF
    CU03 -. "«include»" .-> VP
    CU03 -. "«include»" .-> VA
    CU04 -. "«include»" .-> VP
    CU04 -. "«include»" .-> VA
    CU03 -. "«include»" .-> CU06
    CU04 -. "«include»" .-> CU06
    GB -. "«extend»" .-> CU03
    GB -. "«extend»" .-> CU04
    CU07 -. "«include»" .-> POND
    CMP -. "«extend»" .-> CU07
    HIS -. "«extend»" .-> CU07
    GR -. "«extend»" .-> CU07
    CU08 -. "«extend»" .-> CU07
    CU06 --- BD
    CU01 --- BD

    classDef hecho fill:#d3f9d8,stroke:#2b8a3e,color:#1b4332
    classDef parcial fill:#fff3bf,stroke:#e67700,color:#5c3c00
    classDef pendiente fill:#f1f3f5,stroke:#868e96,color:#343a40,stroke-dasharray: 4 3
    class CU06,VA,VP,VF,CMP,GR hecho
    class CU01,CU02,CU03,CU04,CU05,CU07,HIS parcial
    class CU08,CU09,CS,EST,GB,POND pendiente
```

**Leyenda:** 🟩 implementado y verificado con pruebas · 🟨 parcial (lógica de validación implementada y probada; falta completar la pantalla o el flujo con la base de datos) · ⬜ pendiente (modelado en el diagrama de clases, sin implementación).

## Especificación de casos de uso

| CU | Actor | Precondición | Flujo principal | Alternos (A) y excepciones (E) | Estado | Implementación |
| :--- | :--- | :--- | :--- | :--- | :---: | :--- |
| **CU 01** Gestionar usuarios (RF 01) | Administrador, Directora | Sesión activa con rol de Directora de Administración. | 1. Captura los datos del servidor público. 2. Se validan formatos y antigüedad. 3. Se guarda y confirma. | **A:** modificar, consultar o dar de baja. **E:** código no numérico, RFC inválido, campo vacío, RFC o código duplicado, rol sin permiso. | 🟨 | `UsuarioControlador.validarDatosRegistro()`, `validarModificarUsuario()`, `validarEliminarUsuario()`; `UsuarioRepository.existsByRfc()` y `existsByCodigoEmpleado()`. |
| **CU 02** Iniciar sesión (RF 02) | Todos | Usuario registrado; equipo en la red institucional. | 1. Captura RFC y contraseña en `login.html`. 2. Se validan formato y campos obligatorios. 3. Se comparan con la BD. 4. Se muestra el menú del rol. | **E:** RFC inválido, campos vacíos, credenciales incorrectas, usuario inactivo. | 🟨 | `UsuarioVista.procesarLogin()`, `UsuarioControlador.validarRFC()`; falta el paso 3 (`UsuarioRepository.findByRfc()`). |
| **CU 03** Evaluar desempeño (RF 03) | Evaluador | Periodo vigente; evaluado asignado con antigüedad ≥ 6 meses. | 1. Elige a un evaluado asignado. 2. Responde los indicadores. 3. Envía; se guarda y se bloquea. | **A:** guardar borrador. **E:** evaluarse a sí mismo, evaluado no asignado, indicadores vacíos, evaluación ya enviada, periodo cerrado. | 🟨 | `EvaluacionControlador.validarAsignacion()`, `validarEnvio()`, `validarEvaluacionUnica()`, `validarModificacion()`. |
| **CU 04** Realizar autoevaluación (RF 04) | Servidor público | Periodo vigente; antigüedad ≥ 6 meses. | 1. Abre su autoevaluación. 2. Responde. 3. Envía; se guarda y se bloquea. | **A:** guardar borrador. **E:** fuera del periodo, segundo envío, autoevaluación de otra persona. | 🟨 | `EvaluacionControlador.validarAutoEvaluacion()`, `validarAntiguedad()`. |
| **CU 05** Definir periodo (RF 05) | Administrador, Directora | Sesión activa. | 1. Captura inicio y fin. 2. Se valida ≤ 30 días. 3. Se activa el periodo. | **E:** fin anterior al inicio, más de 30 días, fecha actual fuera del periodo. | 🟨 | `PeriodoEvaluacionControlador.validarPeriodo()`, `validarFechaActual()`; `PeriodoEvaluacionRepository`. |
| **CU 06** Almacenar respuestas e historial (RF 06) | Sistema, BD | Evaluación enviada. | 1. Se guarda la evaluación con emisor, receptor y periodo. 2. Se guardan indicadores y respuestas. | **E:** falla de conexión: no se marca como enviada. | 🟩 | Entidades JPA en `modelo`, repositorios en `repositorio`, tablas en [`esquema-de-bd.sql`](../Diseño/esquema-de-bd.sql). |
| **CU 07** Consultar resultados (RF 07) | Directora | Existen evaluaciones enviadas. | 1. Filtra por periodo, área o persona. 2. Se calcula el resultado ponderado. 3. Se muestran tablas. | **A:** gráficas, comparación, historial. **E:** rol sin permiso, periodo sin datos, datos no válidos para graficar. | 🟨 | `ReporteControlador.validarAccesoResultados()`, `validarDatosGrafica()`, `validarComparacion()`, `validarResultadoHistorico()`. |
| **CU 08** Generar reportes (RF 08) | Directora | Consulta de resultados abierta. | 1. Elige PDF o Excel. 2. Se genera sin alterar los datos. 3. Se descarga o imprime. | **E:** error al generar. | ⬜ | Modelado en `Reporte` (`generarReporte()`, `exportar()`, `imprimir()`); sin implementación. |
| **CU 09** Recuperar credenciales (RF 09) | Servidor público | Usuario registrado. | 1. Captura código y RFC. 2. Se valida identidad. 3. Define nueva contraseña. | **E:** datos que no coinciden, token caducado. | ⬜ | Modelado en `Usuario.recuperarContrasena()`; enlace visible en `login.html`, sin implementación. |

## Trazabilidad

| CU | RF | HU | Clases (diagrama v2) | Pruebas |
| :--- | :--- | :--- | :--- | :--- |
| CU 01 | RF 01 | HU 01 | `Administrador`, `Usuario` | `UsuarioControladorTest` |
| CU 02 | RF 02 | HU 02 | `Usuario` | `UsuarioControladorTest`, `UsuarioVistaTest` |
| CU 03 | RF 03 | HU 03 | `ServidorPublico`, `Evaluacion`, `Indicador`, `Respuesta` | `EvaluacionControladorTest` |
| CU 04 | RF 04 | HU 04 | `ServidorPublico`, `Evaluacion` | `EvaluacionControladorTest` |
| CU 05 | RF 05 | HU 05 | `Administrador`, `PeriodoEvaluacion` | `PeriodoEvaluacionControladorTest` |
| CU 06 | RF 06 | HU 06 | `Evaluacion`, `Indicador`, `Respuesta` | Revisión del esquema y de los repositorios |
| CU 07 | RF 07 | HU 07 | `DirectoraAdministracion`, `Reporte` | `ReporteControladorTest` |
| CU 08 | RF 08 | HU 08 | `DirectoraAdministracion`, `Reporte` | — |
| CU 09 | RF 09 | HU 09 | `Usuario` | — |
