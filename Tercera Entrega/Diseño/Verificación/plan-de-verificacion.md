# Plan de verificación de requisitos funcionales y no funcionales

### 1. Introducción

El presente documento establece el plan de verificación de los requisitos funcionales (RF) y no funcionales (RNF) del Sistema de Evaluación del Desempeño de la Fiscalía General del Estado de Yucatán.

Su propósito es definir los métodos y procedimientos que se utilizarán para comprobar que el sistema cumple con las funcionalidades solicitadas y con los atributos de calidad establecidos.

Para ello, se utilizarán métodos de verificación formales e informales, de acuerdo con la naturaleza de cada requisito, estableciendo criterios que permitan determinar si se cumple con lo especificado.

------

### 2. Métodos de verificación

Para comprobar el cumplimiento de los requisitos del sistema se utilizarán dos métodos de verificación:


**2.1. Método formal**

Consiste en realizar pruebas estructuradas mediante procedimientos, datos de entrada y resultados esperados, los cuales nos permitirán comprobar de manera objetiva si el sistema cumple con los requisitos establecidos.

Se plantea utilizar principalmente para la verificación de funcionalidades, permisos, validaciones, tiempos de respuesta, seguridad y comportamiento del sistema.

**2.2.  Método informal**

Se realizarán revisiones visuales, documentales u observaciones del funcionamiento del sistema, sin requerir necesariamente casos de prueba.

Se plantea utilizar para la evaluación de la claridad de la interfaz, facilidad de navegación, documentación y organización de las actividades de mantenimiento.

_____

### 3. Verificación de requisitos funcionales

La verificación de los requisitos funcionales se realizará principalmente mediante el método formal. La numeración corresponde a los [RF 01 – RF 09](../../Requerimientos/05-requisitos-funcionales.md) finales. Las pruebas automatizadas (JUnit 5) están en [`src/test/java`](../../../src/test/java) y sus resultados, en [resultados-de-verificacion.md](resultados-de-verificacion.md).

| **ID** | **Método** | **Procedimiento de verificación** | **Criterio de aceptación** | **Prueba automatizada** |
|--|--|--|--|--|
| RF 01 | Formal | Registrar servidores públicos con datos válidos e inválidos (código no numérico, RFC inválido, campos vacíos, duplicados); modificar y eliminar con distintos roles. | Solo se aceptan datos válidos; solo la Directora administra usuarios. | `UsuarioControladorTest` |
| RF 02 | Formal | Iniciar sesión con credenciales correctas, incorrectas y vacías; ingresar con distintos roles. | El acceso se permite solo con credenciales válidas y cada rol ve solo sus funciones. | `UsuarioControladorTest`, `UsuarioVistaTest` |
| RF 03 | Formal | Evaluar a personal asignado y no asignado; intentar evaluarse a sí mismo, enviar con indicadores vacíos, enviar dos veces y modificar tras el envío. | Solo se evalúa a personal asignado; no hay duplicados ni modificaciones tras el envío. | `EvaluacionControladorTest` |
| RF 04 | Formal | Realizar la autoevaluación propia y la de otra persona; probar usuarios con menos y con al menos 6 meses de antigüedad. | Solo la persona elegible responde su propia autoevaluación. | `EvaluacionControladorTest` |
| RF 05 | Formal | Definir periodos de 30 y 31 días, con fin anterior al inicio, y acceder antes, durante y después del periodo. | El periodo no supera 30 días y solo se responde dentro de sus fechas. | `PeriodoEvaluacionControladorTest` |
| RF 06 | Formal / informal | Revisar que el esquema relacione evaluación, emisor, receptor, periodo, indicador y respuesta; registrar respuestas y consultarlas. | Las respuestas quedan asociadas correctamente y se conservan en el historial. | Revisión del esquema y de los repositorios |
| RF 07 | Formal | Consultar resultados con distintos roles; graficar datos válidos e inválidos; comparar evaluación vs. autoevaluación; consultar periodos anteriores. | Solo la Directora consulta; las gráficas y comparaciones usan datos válidos. | `ReporteControladorTest` |
| RF 08 | Formal | Generar reportes PDF y Excel y comparar sus datos con los registros originales. | Los archivos se generan sin alterar los registros. | Pendiente (sin implementación) |
| RF 09 | Formal | Recuperar la contraseña con datos correctos e incorrectos. | Solo se permite el cambio tras validar la identidad. | Pendiente (sin implementación) |

-----

### 4. Verificación de requisitos no funcionales.

La verificación de los requisitos no funcionales se realizará mediante pruebas técnicas, mediciones y revisiones documentales.

|**ID**|**Método de verificación**|**Procedimiento de verificación**|**Criterio de aceptación**|
|--|--|--|--|
|RNF01|Formal|Medir los tiempos de autenticación, navegación, guardado, consultas y generación de reportes.|Las operaciones no superan los tiempos establecidos: 3, 5 y 10 segundos, respectivamente.
|RNF02|Formal|Simular el acceso simultáneo de varios servidores públicos al sistema.|El sistema permite el acceso concurrente sin errores ni pérdida de información. |
|RNF03|Formal|Realizar pruebas con cuentas de diferentes roles y verificar los permisos disponibles.|Cada usuario accede únicamente a las funciones autorizadas para su rol.|
|RNF04|Formal|Probar las validaciones, el bloqueo de modificaciones después del envío y la recuperación de respaldos.|Los datos mantienen su integridad, las evaluaciones enviadas no pueden modificarse.
|RNF05|Informal|Realizar revisiones de la interfaz y evaluaciones con usuarios sobre la facilidad de navegación y comprensión.|La interfaz es clara, comprensible y facilita la realización de las actividades.|
|RNF06|Formal|Simular interrupciones de red o fallos del sistema durante las operaciones.|No se producen pérdidas ni duplicaciones de información.|
|RNF07|Formal|Consultar registros de evaluaciones de periodos anteriores.|La información histórica se conserva y está disponible para consulta.|
|RNF08|Formal|Monitorear la disponibilidad del sistema durante el periodo de evaluación.|El sistema mantiene una disponibilidad mínima del 99% considerando las condiciones de mantenimiento establecidas.|
|RNF09|Formal|Simular una falla interna y medir el tiempo necesario para restablecer el servicio.|El servicio se restablece en un máximo de 30 minutos.|
|RNF10|Formal|Revisar la documentación de mantenimiento, las responsabilidades y los registros de actividades técnicas y administrativas.|Las tareas de mantenimiento y operación cuentan con responsabilidades y procedimientos definidos.
|RNF11|Formal|Ejecutar pruebas en diferentes navegadores y comprobar la compatibilidad con la infraestructura de servidores de la fiscalía.|El sistema funciona correctamente en los entornos compatibles establecidos. 

----

### 5. Criterios generales y evidencias de verificación

**5.1. Criterios generales**

- Cada requisito deberá verificarse mediante el método establecido en su correspondiente matriz.
- Los resultados obtenidos deberán compararse con los criterios de aceptación definidos.
- Un requisito se considerará cumplido cuando las pruebas o revisiones demuestren que satisface las condiciones establecidas.
- Si se identifican incumplimientos, deberán registrarse para su corrección y posterior verificación.

**5.2. Evidencias de verificación**

Como evidencia del proceso de verificación se podrán utilizar:

- Capturas de pantalla del funcionamiento del sistema.
- Resultados de ejecución de casos de prueba.
- Registros de tiempos de respuesta y disponibilidad.
- Evidencias de pruebas de acceso y permisos.
- Registros de respaldos y recuperación de información.