# Casos de uso

Los casos de uso describen cómo interactúan los actores con el SEDFGEY para cumplir los requisitos funcionales de la segunda entrega. El diagrama resume el conjunto de requisitos; después se especifica cada caso con su flujo principal, flujos alternos y excepciones. La numeración de los casos de uso (CU) coincide con la de los RF y las historias de usuario (HU).

## Actores

| Actor | Tipo | Descripción |
| :--- | :--- | :--- |
| **Administrador** (Directora de Administración) | Principal | Gestiona usuarios y periodos, consulta resultados y genera reportes. Corresponde a la clase `Administrador` del [diagrama de clases](../Diseño/diagrama-de-clases.md). |
| **Evaluador** (director o jefe de área) | Principal | Evalúa al personal asignado según la jerarquía. También es servidor público, por lo que hereda sus casos de uso. |
| **Servidor público** | Principal | Usuario con antigüedad ≥ 6 meses; realiza su autoevaluación. |
| **Base de datos institucional** | Secundario | Almacena usuarios, evaluaciones, respuestas e historial. |

## Diagrama de casos de uso

```mermaid
flowchart LR
    ADM(["👤 Administrador<br/>(Directora de Administración)"])
    EVA(["👤 Evaluador<br/>(director / jefe de área)"])
    SP(["👤 Servidor público"])
    BD[("Base de datos<br/>institucional")]

    subgraph SEDFGEY["Sistema SEDFGEY — 2ª entrega"]
        direction TB
        CU02(["CU 02 Iniciar sesión"])
        CU09(["CU 09 Recuperar credenciales"])
        CU01(["CU 01 Gestionar usuarios"])
        CU05(["CU 05 Definir periodo de evaluación"])
        CU03(["CU 03 Evaluar desempeño"])
        CU04(["CU 04 Realizar autoevaluación"])
        CU06(["CU 06 Almacenar respuestas e historial"])
        CU07(["CU 07 Consultar resultados"])
        CU08(["CU 08 Generar reportes PDF / Excel"])
        VA(["Validar antigüedad"])
        VP(["Verificar vigencia del periodo"])
        GB(["Guardar borrador"])
        GR(["Ver gráficas y comparativos"])
    end

    ADM --- CU02
    ADM --- CU01
    ADM --- CU05
    ADM --- CU07
    ADM --- CU08
    SP --- CU02
    SP --- CU09
    SP --- CU04
    EVA --- CU03
    EVA -. "generalización" .-> SP

    CU01 -. "«include»" .-> VA
    CU03 -. "«include»" .-> VP
    CU04 -. "«include»" .-> VP
    CU04 -. "«include»" .-> VA
    CU03 -. "«include»" .-> CU06
    CU04 -. "«include»" .-> CU06
    GB -. "«extend»" .-> CU03
    GB -. "«extend»" .-> CU04
    GR -. "«extend»" .-> CU07
    CU08 -. "«extend»" .-> CU07
    CU06 --- BD
```

**Lectura del diagrama:** el evaluador es un servidor público con permisos adicionales (generalización). Evaluar y autoevaluarse **incluyen** siempre la verificación del periodo y el almacenamiento de respuestas; guardar borrador y ver gráficas son **extensiones** opcionales.

## Especificación de casos de uso

### CU 01 — Gestionar usuarios (RF 01, HU 01)

| Campo | Detalle |
| :--- | :--- |
| **Actor** | Administrador |
| **Precondición** | El administrador inició sesión. |
| **Flujo principal** | 1. Selecciona "Usuarios" → "Registrar".<br>2. Captura nombre, código de empleado, RFC sin homoclave, cargo, puesto, área y fecha de ingreso.<br>3. El sistema valida formatos y antigüedad (incluye *Validar antigüedad*).<br>4. El sistema guarda y confirma. |
| **Flujos alternos** | **1a.** Modificar, consultar o dar de baja a un usuario existente. |
| **Excepciones** | **3a.** Código no numérico o RFC inválido: mensaje de error.<br>**3b.** RFC o código duplicado: se rechaza el registro.<br>**3c.** Antigüedad < 6 meses: se registra, pero no participa en el proceso. |
| **Postcondición** | Padrón actualizado. |

### CU 02 — Iniciar sesión (RF 02, HU 02)

| Campo | Detalle |
| :--- | :--- |
| **Actores** | Administrador, Servidor público |
| **Precondición** | Usuario registrado y activo; equipo en la red de la Fiscalía. |
| **Flujo principal** | 1. Captura usuario y contraseña.<br>2. El sistema valida campos obligatorios y credenciales.<br>3. Muestra el menú según el rol. |
| **Excepciones** | **2a.** Campos vacíos o credenciales incorrectas: alerta y no hay acceso.<br>**2b.** Usuario dado de baja: acceso denegado. |
| **Postcondición** | Sesión activa con los permisos del rol. |

### CU 03 — Evaluar desempeño (RF 03, HU 03)

| Campo | Detalle |
| :--- | :--- |
| **Actor** | Evaluador |
| **Precondición** | Sesión activa, periodo vigente y personal asignado. |
| **Flujo principal** | 1. Abre "Evaluaciones".<br>2. El sistema verifica el periodo (incluye *Verificar vigencia*) y lista solo al personal asignado.<br>3. Elige a un evaluado y responde los indicadores.<br>4. Envía; el sistema guarda (incluye *CU 06*), bloquea y confirma. |
| **Flujos alternos** | **3a.** *(extend)* Guardar borrador y continuar después. |
| **Excepciones** | **2a.** Periodo cerrado: aviso, sin acceso al formulario.<br>**3b.** Evaluado no asignado: acceso denegado.<br>**4a.** Indicadores sin responder: no permite enviar.<br>**4b.** Evaluación ya enviada: solo lectura. |
| **Postcondición** | Evaluación registrada y bloqueada. |

### CU 04 — Realizar autoevaluación (RF 04, HU 04)

| Campo | Detalle |
| :--- | :--- |
| **Actor** | Servidor público |
| **Precondición** | Sesión activa y periodo vigente. |
| **Flujo principal** | 1. Abre "Mi autoevaluación".<br>2. El sistema verifica antigüedad y periodo.<br>3. Responde el cuestionario y envía.<br>4. El sistema guarda, bloquea y confirma. |
| **Flujos alternos** | **3a.** *(extend)* Guardar borrador. |
| **Excepciones** | **2a.** Fuera del periodo o antigüedad insuficiente: aviso.<br>**3b.** Segundo envío: rechazado. |
| **Postcondición** | Autoevaluación registrada y bloqueada. |

### CU 05 — Definir periodo de evaluación (RF 05, HU 05)

| Campo | Detalle |
| :--- | :--- |
| **Actor** | Administrador |
| **Precondición** | Sesión activa como administrador. |
| **Flujo principal** | 1. Captura fecha de inicio y de cierre.<br>2. El sistema valida que no exceda 30 días.<br>3. Guarda y activa el periodo. |
| **Excepciones** | **2a.** Cierre anterior al inicio o más de 30 días: error. |
| **Postcondición** | Evaluaciones disponibles solo dentro del periodo. |

### CU 06 — Almacenar respuestas e historial (RF 06, HU 06)

| Campo | Detalle |
| :--- | :--- |
| **Actores** | Sistema (incluido por CU 03 y CU 04), Base de datos |
| **Flujo principal** | 1. Recibe las respuestas con evaluador, evaluado, tipo y fecha.<br>2. Las guarda en una transacción.<br>3. Conserva el registro en el historial. |
| **Excepciones** | **2a.** Falla de conexión: no se marca como enviada, se informa y se permite reintentar. |
| **Postcondición** | Respuestas persistentes y auditables. |

### CU 07 — Consultar resultados (RF 07, HU 07)

| Campo | Detalle |
| :--- | :--- |
| **Actor** | Administrador |
| **Precondición** | Existen evaluaciones enviadas. |
| **Flujo principal** | 1. Abre "Resultados" y filtra por periodo, área o persona.<br>2. El sistema muestra tablas y sábanas de resultados. |
| **Flujos alternos** | **2a.** *(extend)* Ver gráficas de barras/pastel y comparativos.<br>**2b.** *(extend)* Generar reporte (CU 08). |
| **Excepciones** | **1a.** Periodo sin datos: mensaje "Sin datos".<br>**E1.** Usuario sin rol de administrador: acceso denegado. |

### CU 08 — Generar reportes PDF / Excel (RF 08, HU 08)

| Campo | Detalle |
| :--- | :--- |
| **Actor** | Administrador |
| **Precondición** | Consulta de resultados abierta (CU 07). |
| **Flujo principal** | 1. Elige formato PDF o Excel.<br>2. El sistema genera el archivo sin alterar los datos originales.<br>3. El administrador lo descarga o imprime. |
| **Excepciones** | **2a.** Error al generar: aviso para intentar de nuevo. |

### CU 09 — Recuperar credenciales (RF 09, HU 09)

| Campo | Detalle |
| :--- | :--- |
| **Actor** | Servidor público |
| **Flujo principal** | 1. Selecciona "¿Olvidaste tu contraseña?".<br>2. Captura código de empleado y RFC.<br>3. El sistema valida su identidad.<br>4. Define una nueva contraseña. |
| **Excepciones** | **3a.** Datos que no coinciden: no permite continuar.<br>**3b.** Enlace o token caducado: debe iniciar de nuevo. |

## Trazabilidad

| CU | RF | HU | Clase(s) del diagrama de clases |
| :--- | :--- | :--- | :--- |
| CU 01 | RF 01 | HU 01 | `Administrador`, `Usuario` |
| CU 02 | RF 02 | HU 02 | `Usuario` |
| CU 03 | RF 03 | HU 03 | `Evaluacion`, `Indicador`, `Respuesta` |
| CU 04 | RF 04 | HU 04 | `Evaluacion` |
| CU 05 | RF 05 | HU 05 | `Administrador`, `PeriodoEvaluacion` |
| CU 06 | RF 06 | HU 06 | `Respuesta`, `Evaluacion` |
| CU 07 | RF 07 | HU 07 | `Reporte` |
| CU 08 | RF 08 | HU 08 | `Reporte` |
| CU 09 | RF 09 | HU 09 | `Usuario` |
