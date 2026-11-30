# Casos de uso

Los casos de uso describen cómo interactúan los actores con el SEDFGEY para cumplir los requisitos funcionales. El diagrama resume el conjunto de requisitos; después se especifica cada caso con su flujo principal, flujos alternos y excepciones.

## Actores

| Actor | Descripción |
|---|---|
| **Directora de Administración** | Administra usuarios y periodos; único actor que consulta y exporta resultados. |
| **Evaluador** | Director de área o jefe de área que evalúa al personal asignado. Generaliza a *Servidor público*. |
| **Servidor público** | Cualquier usuario registrado con antigüedad ≥ 6 meses; realiza su autoevaluación. |

## Diagrama de casos de uso

```mermaid
flowchart LR
    DA(["👤 Directora de<br/>Administración"])
    EV(["👤 Evaluador<br/>(director / jefe de área)"])
    SP(["👤 Servidor público"])

    subgraph SEDFGEY["Sistema SEDFGEY"]
        CU01(["CU 01 Iniciar sesión"])
        CU02(["CU 02 Gestionar usuarios"])
        CU03(["CU 03 Definir periodo de evaluación"])
        CU04(["CU 04 Evaluar desempeño"])
        CU05(["CU 05 Realizar autoevaluación"])
        CU06(["CU 06 Consultar resultados"])
        CU07(["CU 07 Generar y exportar reportes"])
        CU08(["CU 08 Recuperar credenciales"])
        INC1(["Validar antigüedad"])
        INC2(["Validar periodo vigente"])
        INC3(["Validar datos"])
        EXT1(["Ver gráficas y comparativos"])
    end

    DA --- CU01
    DA --- CU02
    DA --- CU03
    DA --- CU06
    DA --- CU07
    EV --- CU04
    SP --- CU01
    SP --- CU05
    SP --- CU08
    EV -. "es un" .-> SP

    CU02 -. "«include»" .-> INC3
    CU04 -. "«include»" .-> INC1
    CU04 -. "«include»" .-> INC2
    CU05 -. "«include»" .-> INC1
    CU05 -. "«include»" .-> INC2
    EXT1 -. "«extend»" .-> CU06
    CU07 -. "«include»" .-> CU06
```

> El evaluador hereda los casos de uso del servidor público (iniciar sesión, autoevaluarse y recuperar credenciales).

## Especificación de casos de uso

### CU 01 — Iniciar sesión

| Campo | Detalle |
|---|---|
| **Actores** | Directora de Administración, Servidor público |
| **Requisitos** | RF 02 (RE 03, RE 04), RF 12 (RE 19) |
| **Precondición** | El usuario está registrado y su equipo está conectado a la red de la Fiscalía. |
| **Flujo principal** | 1. El usuario abre el sistema.<br>2. Captura usuario y contraseña.<br>3. El sistema valida que ambos campos tengan datos.<br>4. El sistema verifica las credenciales.<br>5. El sistema identifica el rol y muestra la página principal con las opciones permitidas. |
| **Flujos alternos** | **3a.** Falta un campo: el sistema indica cuál y regresa al paso 2. |
| **Excepciones** | **4a.** Credenciales incorrectas: muestra "Usuario o contraseña incorrectos". Tras 5 intentos, bloquea temporalmente.<br>**E1.** Equipo fuera de la red institucional: el sistema no es accesible. |
| **Postcondición** | El usuario tiene una sesión activa con los permisos de su rol. |

### CU 02 — Gestionar usuarios

| Campo | Detalle |
|---|---|
| **Actor** | Directora de Administración |
| **Requisitos** | RF 01 (RE 01, RE 02, RE 05, RE 18), RF 12 |
| **Precondición** | La Directora inició sesión. |
| **Flujo principal** | 1. Selecciona "Administración de usuarios".<br>2. Elige registrar un usuario.<br>3. Captura nombre, código de empleado, RFC sin homoclave, cargo, puesto, área, fecha de ingreso, jefe inmediato y tipo de usuario.<br>4. El sistema valida datos (incluye *Validar datos*).<br>5. El sistema guarda y muestra confirmación. |
| **Flujos alternos** | **2a.** Modificar: busca al usuario, edita y guarda.<br>**2b.** Eliminar: busca al usuario, confirma y el sistema lo da de baja.<br>**2c.** Consultar: busca y visualiza los datos. |
| **Excepciones** | **4a.** Código no numérico, RFC inválido o campo vacío: se marca el error y no se guarda.<br>**4b.** Código de empleado duplicado: se avisa y no se registra.<br>**5a.** Error de almacenamiento: se informa que la operación no se completó. |
| **Postcondición** | El padrón de usuarios queda actualizado. |

### CU 03 — Definir periodo de evaluación

| Campo | Detalle |
|---|---|
| **Actor** | Directora de Administración |
| **Requisitos** | RF 06 (RE 10, RE 11) |
| **Precondición** | La Directora inició sesión y no hay otro periodo activo. |
| **Flujo principal** | 1. Selecciona "Periodo de evaluación".<br>2. Captura fecha de inicio y fecha de fin.<br>3. El sistema valida que la duración no exceda 30 días.<br>4. El sistema registra el periodo y lo activa en la fecha de inicio. |
| **Flujos alternos** | **2a.** Modificar un periodo aún no iniciado. |
| **Excepciones** | **3a.** Más de 30 días o fecha de fin anterior al inicio: muestra error.<br>**E1.** Ya existe un periodo activo: no permite crear otro. |
| **Postcondición** | Las evaluaciones están disponibles solo dentro del periodo. |

### CU 04 — Evaluar desempeño

| Campo | Detalle |
|---|---|
| **Actor** | Evaluador (director o jefe de área) |
| **Requisitos** | RF 03 (RE 06, RE 08), RF 05 (RE 09), RF 06 (RE 10, RE 11), RF 07 (RE 12) |
| **Precondición** | El evaluador inició sesión, hay un periodo vigente y tiene personal asignado. |
| **Flujo principal** | 1. Selecciona "Evaluaciones".<br>2. El sistema muestra al personal asignado según la jerarquía con antigüedad ≥ 6 meses (incluye *Validar antigüedad* y *Validar periodo vigente*).<br>3. Elige a un evaluado.<br>4. Responde todos los indicadores.<br>5. Selecciona "Enviar" y confirma.<br>6. El sistema guarda las respuestas, marca la evaluación como enviada y muestra confirmación. |
| **Flujos alternos** | **5a.** "Guardar avance": el sistema guarda un borrador y el evaluador puede continuar después dentro del periodo. |
| **Excepciones** | **2a.** Periodo no vigente: muestra "El periodo de evaluación no está activo".<br>**3a.** La evaluación ya fue enviada: se muestra solo lectura y no se puede modificar.<br>**4a.** Indicadores sin responder: no permite enviar.<br>**6a.** Error de almacenamiento: informa y no marca la evaluación como enviada. |
| **Postcondición** | La evaluación queda registrada y bloqueada. |

### CU 05 — Realizar autoevaluación

| Campo | Detalle |
|---|---|
| **Actor** | Servidor público |
| **Requisitos** | RF 04 (RE 07), RF 05 (RE 09), RF 06, RF 07 |
| **Precondición** | El usuario inició sesión y hay un periodo vigente. |
| **Flujo principal** | 1. Selecciona "Mi autoevaluación".<br>2. El sistema verifica antigüedad y periodo.<br>3. Muestra los indicadores.<br>4. El usuario responde y envía.<br>5. El sistema guarda, bloquea y confirma. |
| **Flujos alternos** | **4a.** Guardar avance y continuar después. |
| **Excepciones** | **2a.** Antigüedad < 6 meses: informa que no cumple las condiciones.<br>**2b.** Fuera del periodo: informa que no está disponible.<br>**2c.** Autoevaluación ya enviada: solo lectura. |
| **Postcondición** | La autoevaluación queda registrada y bloqueada. |

### CU 06 — Consultar resultados

| Campo | Detalle |
|---|---|
| **Actor** | Directora de Administración |
| **Requisitos** | RF 08 (RE 13, RE 14, RE 15, RE 17), RF 07 (RE 16) |
| **Precondición** | La Directora inició sesión y existen evaluaciones enviadas. |
| **Flujo principal** | 1. Selecciona "Resultados".<br>2. Filtra por proceso, área o servidor público.<br>3. El sistema muestra la tabla de resultados. |
| **Flujos alternos** | **3a.** *(extend)* Ver gráficas de barras o de pastel.<br>**3b.** *(extend)* Comparar evaluación vs. autoevaluación.<br>**2a.** Consultar procesos anteriores (historial). |
| **Excepciones** | **E1.** Un usuario sin rol de Directora intenta acceder: "Acceso denegado".<br>**3c.** Sin resultados para el filtro: mensaje informativo. |
| **Postcondición** | Ninguna; la consulta no modifica datos. |

### CU 07 — Generar y exportar reportes

| Campo | Detalle |
|---|---|
| **Actor** | Directora de Administración |
| **Requisitos** | RF 09 (RE 13, RE 14), RF 10 (RE 13, RE 17) |
| **Precondición** | La Directora está consultando resultados (CU 06). |
| **Flujo principal** | 1. Selecciona "Generar reporte".<br>2. Elige formato PDF o Excel.<br>3. El sistema genera el archivo y lo descarga. |
| **Flujos alternos** | **2a.** Imprimir directamente. |
| **Excepciones** | **3a.** Error al generar: informa y no modifica los registros originales. |
| **Postcondición** | Reporte guardado o impreso; los datos originales no cambian. |

### CU 08 — Recuperar credenciales

| Campo | Detalle |
|---|---|
| **Actor** | Servidor público |
| **Requisitos** | RF 11 (RE 03, RE 19) |
| **Precondición** | El usuario está registrado. |
| **Flujo principal** | 1. Selecciona "¿Olvidaste tu contraseña?".<br>2. Captura su código de empleado y RFC sin homoclave.<br>3. El sistema valida su identidad.<br>4. El usuario define una nueva contraseña.<br>5. El sistema la guarda cifrada y confirma. |
| **Flujos alternos** | **1a.** El usuario solicita a la Directora que restablezca su contraseña. |
| **Excepciones** | **3a.** Datos que no coinciden: no permite continuar. |
| **Postcondición** | El usuario puede iniciar sesión con su nueva contraseña. |

## Trazabilidad casos de uso – requisitos funcionales

| | RF 01 | RF 02 | RF 03 | RF 04 | RF 05 | RF 06 | RF 07 | RF 08 | RF 09 | RF 10 | RF 11 | RF 12 |
|---|:-:|:-:|:-:|:-:|:-:|:-:|:-:|:-:|:-:|:-:|:-:|:-:|
| CU 01 | | ✔ | | | | | | | | | | ✔ |
| CU 02 | ✔ | | | | | | | | | | | ✔ |
| CU 03 | | | | | | ✔ | | | | | | ✔ |
| CU 04 | | | ✔ | | ✔ | ✔ | ✔ | | | | | ✔ |
| CU 05 | | | | ✔ | ✔ | ✔ | ✔ | | | | | ✔ |
| CU 06 | | | | | | | ✔ | ✔ | | | | |
| CU 07 | | | | | | | | | ✔ | ✔ | | |
| CU 08 | | | | | | | | | | | ✔ | ✔ |
