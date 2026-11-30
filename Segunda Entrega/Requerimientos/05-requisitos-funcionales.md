# Requisitos funcionales

Conjunto reorganizado de requisitos funcionales (RF) de la segunda entrega. Los 12 RF de la primera entrega se agruparon en 9 RF; cada uno tiene su historia de usuario ([historias-de-usuario.md](historias-de-usuario.md)) y su caso de uso ([casos-de-uso.md](casos-de-uso.md)).


| ID y Nombre | Descripción | Categoría / Rol | Entradas y Validaciones clave | Salidas y Resultados |
| :--- | :--- | :--- | :--- | :--- |
| **RF 01: Registro y Administración de Usuarios** | Permite al administrador registrar, modificar, consultar y dar de baja a los servidores públicos participantes. | Gestión de Usuarios (Administrador) | • Datos personales, nombre, código de empleado numérico, RFC alfanumérico sin homoclave, cargo, puesto, área, usuario y contraseña.<br>• Valida antigüedad mínima de 6 meses. | • Confirmación de registro.<br>• Información del usuario registrado.<br>• Mensajes de error en datos inválidos. |
| **RF 02: Autenticación y Control de Acceso** | Permite el ingreso mediante credenciales y limita las funciones según el rol asignado, asegurando la privacidad. | Seguridad / Control de Acceso | • Usuario y contraseña.<br>• Valida campos obligatorios y verifica credenciales contra registros activos. | • **Directora:** Acceso a gestión, consultas, gráficas y reportes.<br>• **Demás usuarios:** Acceso exclusivo a su evaluación y autoevaluación. |
| **RF 03: Aplicación de Evaluación de Desempeño** | Permite que los directores y jefes evalúen al personal a su cargo según la jerarquía establecida conforme a los indicadores. | Evaluaciones | • Identificación de evaluador y evaluado, respuestas e indicadores.<br>• Permite guardar borradores y bloquea modificaciones tras el envío. | • Confirmación del registro correcto de la evaluación. |
| **RF 04: Aplicación de Autoevaluación** | Permite que cada servidor público califique su propio desempeño mediante el cuestionario e indicadores institucionales. | Autoevaluación | • Verificación de elegibilidad del usuario (antigüedad y rol activo).<br>• Registro de respuestas del cuestionario. | • Confirmación de envío de la autoevaluación y bloqueo de modificaciones posteriores. |
| **RF 05: Control del Periodo de Evaluación** | Limita la disponibilidad de las evaluaciones y autoevaluaciones al periodo establecido por la Institución (máximo 30 días). | Control Temporal | • Fechas de inicio y cierre configuradas por el administrador.<br>• Permite reingresos para completar borradores pendientes. | • Bloqueo automático de registros al finalizar el plazo e avisos informativos. |
| **RF 06: Almacenamiento de Respuestas e Historial** | Almacena de forma persistente las respuestas y asociaciones, conservando un registro histórico auditable desde la puesta en marcha. | Almacenamiento y Persistencia | • Transacciones seguras asociando evaluador, evaluado, tipo y fecha.<br>• Regla de integridad ante errores de red o almacenamiento. | • Historial de procesos y conservación de registros institucionales (Aviso de Privacidad y reglamentos). |
| **RF 07: Consulta de Resultados** | Permite a la Directora de Administración consultar los resultados consolidados y detallados del proceso de evaluación. | Consulta de Resultados (Directora) | • Criterios de consulta institucionales definidos y filtros autorizados. | • Tablas, gráficas de barras, de pastel, comparativos y sábanas de resultados. |
| **RF 08: Generación de Reportes en PDF y Excel** | Permite procesar y exportar los resultados asegurando la integridad de la información original en el servidor. | Reportes (Directora) | • Datos almacenados en el servidor institucional (la exportación no altera los originales). | • Archivos estructurados y descargables en formatos **PDF** y **Excel** para la Directora de Administración. |
| **RF 09: Recuperación de Credenciales** | Permite que un usuario restablezca su contraseña después de validar su identidad. | Seguridad / Control de Acceso | • Código de empleado y RFC sin homoclave para validar la identidad.<br>• Nueva contraseña que cumpla las reglas de seguridad. | • Confirmación del cambio de contraseña.<br>• Mensaje de error si los datos no coinciden con un usuario registrado. |

## Relación con la primera entrega

| RF (2ª entrega) | RF de la 1ª entrega que agrupa | Cambio principal |
|---|---|---|
| RF 01 | RF 01, RF 05 | La validación de antigüedad se integra al registro de usuarios. |
| RF 02 | RF 02, RF 12 | Las validaciones de campos obligatorios se integran a la autenticación. |
| RF 03 | RF 03 | Se agregan los borradores y el bloqueo tras el envío. |
| RF 04 | RF 04 | Sin cambios de fondo. |
| RF 05 | RF 06 | Sin cambios de fondo. |
| RF 06 | RF 07 | Se agrega la regla de integridad ante errores. |
| RF 07 | RF 08 | Sin cambios de fondo. |
| RF 08 | RF 09, RF 10 | Generación, exportación e impresión se unen en un solo requisito. |
| RF 09 | RF 11 | Sin cambios de fondo. |
