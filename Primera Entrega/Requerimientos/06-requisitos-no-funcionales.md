# 3.3 Requisitos no funcionales

Los requisitos no funcionales (RNF) definen los atributos de calidad que deberá cumplir el SEDFGEY. Cada RNF se identifica con una **categoría** (según el modelo de calidad ISO/IEC 25010) y una **métrica de verificación** que permite medir o comprobar su cumplimiento.

## Resumen

| ID | Categoría | Requisito | Métrica / criterio de verificación | Método de verificación |
|---|---|---|---|---|
| RNF 01 | Rendimiento | Tiempo de respuesta de operaciones comunes | ≤ 3 s para iniciar sesión, navegar entre pantallas y guardar respuestas, en el 95 % de las peticiones. | Prueba de rendimiento midiendo tiempos en la red institucional. |
| RNF 02 | Rendimiento | Tiempo de consultas y reportes | ≤ 5 s para consultas de resultados; ≤ 10 s para generar un reporte PDF/Excel. | Prueba de rendimiento con datos de un proceso completo. |
| RNF 03 | Rendimiento | Concurrencia | Soportar al menos 100 usuarios simultáneos sin superar los tiempos de RNF 01. | Prueba de carga con usuarios simulados. |
| RNF 04 | Seguridad | Autenticación y control de acceso por rol | 100 % de los intentos de acceso a funciones o resultados sin permiso son rechazados. | Pruebas de acceso con cada tipo de usuario. |
| RNF 05 | Seguridad | Protección de contraseñas | Las contraseñas se almacenan cifradas con un algoritmo de hash seguro (p. ej. bcrypt); 0 contraseñas en texto plano en la base de datos. | Revisión de la base de datos y del código. |
| RNF 06 | Seguridad | Acceso restringido a la red institucional | 0 accesos exitosos desde fuera de la red de la Fiscalía. | Prueba de acceso desde una red externa. |
| RNF 07 | Seguridad | Cierre de sesión por inactividad | La sesión se cierra tras 15 minutos sin actividad. | Prueba manual cronometrada. |
| RNF 08 | Fiabilidad | Integridad de las respuestas | 0 evaluaciones duplicadas o perdidas ante fallas de red; una operación fallida no se presenta como registrada. | Pruebas simulando cortes de conexión durante el envío. |
| RNF 09 | Fiabilidad | Respaldos | Respaldo automático diario de la base de datos; restauración verificada al menos una vez por periodo de evaluación. | Revisión de bitácora de respaldos y prueba de restauración. |
| RNF 10 | Disponibilidad | Disponibilidad durante el periodo de evaluación | ≥ 99 % del horario laboral durante los 30 días del periodo. | Monitoreo del servicio (tiempo activo / tiempo total). |
| RNF 11 | Disponibilidad | Tiempo de recuperación | Restablecer el servicio en ≤ 30 minutos ante una falla interna. | Simulación de falla y medición del tiempo de recuperación. |
| RNF 12 | Usabilidad | Facilidad de uso | Un usuario sin capacitación completa una autoevaluación en ≤ 10 minutos; ≥ 80 % de satisfacción en encuesta. | Prueba con usuarios y encuesta. |
| RNF 13 | Usabilidad | Identidad institucional | La interfaz usa los colores, tipografía y logotipo del modelo proporcionado por la Fiscalía. | Revisión visual (lista de cotejo). |
| RNF 14 | Mantenibilidad | Arquitectura modular y documentada | Arquitectura en capas (MVC) y documentación técnica actualizada; corrección de fallos críticos en ≤ 24 h. | Revisión de código y de documentación. |
| RNF 15 | Portabilidad | Compatibilidad con navegadores | Funciona en Chrome, Edge y Firefox (versión vigente y 2 anteriores) a partir de 1366×768 px. | Pruebas en cada navegador. |
| RNF 16 | Portabilidad | Independencia de plataforma | Ejecución en Linux y Windows Server sin cambios de código; configuración por variables de entorno. | Despliegue de prueba en ambos sistemas operativos. |
| RNF 17 | Legal | Cumplimiento normativo | El sistema muestra el Aviso de Privacidad y respeta el Reglamento del Servicio Profesional de Carrera y el Reglamento Interior de la Fiscalía. | Revisión documental (relacionado con RE 20). |

---

## 3.3.1 Rendimiento (RNF 01 – RNF 03)

El sistema deberá responder de forma ágil para que los servidores públicos completen sus evaluaciones sin demoras, incluso cuando muchos usuarios ingresan al mismo tiempo durante el periodo de evaluación.

- **RNF 01:** las operaciones de inicio de sesión, navegación y guardado deberán completarse en un máximo de 3 segundos en el 95 % de las peticiones.
- **RNF 02:** las consultas de resultados deberán completarse en un máximo de 5 segundos y la generación de reportes PDF o Excel en un máximo de 10 segundos.
- **RNF 03:** el sistema deberá soportar al menos 100 usuarios conectados de forma simultánea sin degradar los tiempos de respuesta anteriores.

## 3.3.2 Seguridad (RNF 04 – RNF 07)

La información de las evaluaciones es confidencial, por lo que el sistema deberá proteger el acceso y los datos almacenados.

- **RNF 04:** el sistema deberá autenticar a cada usuario y limitar sus funciones de acuerdo con su rol (ver RE 03, RE 04 y RE 17).
- **RNF 05:** las contraseñas deberán almacenarse cifradas mediante un algoritmo de hash seguro.
- **RNF 06:** el sistema solo deberá ser accesible desde la red institucional de la Fiscalía.
- **RNF 07:** la sesión deberá cerrarse automáticamente después de 15 minutos de inactividad.

## 3.3.3 Fiabilidad (RNF 08 – RNF 09)

- **RNF 08:** el sistema deberá garantizar que ninguna evaluación se pierda o se duplique ante fallas de red o del servidor. Si una operación no se completa, el sistema deberá informarlo y no mostrarla como registrada (ver RF 12).
- **RNF 09:** el sistema deberá realizar respaldos automáticos diarios de la base de datos y permitir su restauración.

## 3.3.4 Disponibilidad (RNF 10 – RNF 11)

- **RNF 10:** el sistema deberá estar disponible al menos el 99 % del horario laboral durante el periodo de evaluación. Los mantenimientos programados deberán hacerse fuera de ese periodo.
- **RNF 11:** ante una falla interna, el servicio deberá restablecerse en un máximo de 30 minutos.

## 3.3.5 Usabilidad (RNF 12 – RNF 13)

- **RNF 12:** la interfaz deberá ser sencilla y clara para usuarios de 20 a 60 años sin formación técnica; un usuario sin capacitación deberá poder completar una autoevaluación en un máximo de 10 minutos.
- **RNF 13:** el diseño visual deberá apegarse al modelo proporcionado por la Fiscalía (colores, tipografía, distribución y logotipo).

## 3.3.6 Mantenibilidad (RNF 14)

El sistema deberá estar diseñado y estructurado de forma modular y documentada para facilitar su soporte, corrección de incidentes, actualización de componentes y adaptación a futuras normativas de la Fiscalía General del Estado de Yucatán, minimizando el impacto en la operación continua.

### Tipos de mantenimiento

- **Correctivo:** el sistema deberá facilitar la detección, diagnóstico y resolución de errores en la lógica de negocio o en el almacenamiento de datos, permitiendo desplegar correcciones en un plazo máximo de 24 horas tras la notificación de un fallo crítico durante el periodo de evaluación.
- **Preventivo:** el sistema deberá permitir la depuración de archivos temporales, la revisión de bitácoras de auditoría y la optimización de índices de la base de datos de forma periódica.
- **Adaptativo y evolutivo:** la arquitectura deberá permitir incorporar nuevas métricas de desempeño, adecuarse a reformas del Reglamento del Servicio Profesional de Carrera e integrar nuevos catálogos de puestos o departamentos sin reestructurar todo el código fuente.

### Roles y responsabilidades de mantenimiento

| Rol | Responsabilidades |
|---|---|
| Equipo de desarrollo / Soporte TI | Modificación del código fuente, parches de seguridad, optimización de consultas, actualización de librerías y respaldos a nivel servidor. |
| Administrador del sistema (Dirección de Administración) | Tareas operativas sin modificar código: activar o desactivar periodos de evaluación, gestionar roles, asignar dependencias jerárquicas y parametrizar catálogos. |
| Usuarios finales | Notificar inconsistencias por los canales de soporte de la institución. |

### Periodicidad y ventanas de mantenimiento

- **Semanal:** revisión de bitácoras de errores, monitoreo de almacenamiento y del estado de los servicios.
- **Mensual:** estadísticas de acceso, evaluación de tiempos de respuesta de reportes y revisión de la integridad de los respaldos.
- **Mantenimiento programado:** fuera del horario laboral y fuera de los 30 días del periodo de evaluación, con aviso institucional de al menos 48 horas.

### Estándares de modularidad y documentación

- El código se organizará en una arquitectura en capas (Modelo–Vista–Controlador) que desacople la interfaz, la lógica de negocio y el acceso a datos.
- Se mantendrán manuales técnicos (arquitectura, diccionario de datos, despliegue) y manuales de usuario para evaluadores y administradores.
- El código incluirá comentarios en módulos críticos y seguirá convenciones estándar de Java.

## 3.3.7 Portabilidad (RNF 15 – RNF 16)

El sistema deberá contar con una arquitectura web estandarizada que garantice su correcta visualización, ejecución y posible migración entre los servidores y navegadores empleados en la Fiscalía.

### Lado del cliente (RNF 15)

- Funcionamiento uniforme en Google Chrome, Microsoft Edge y Mozilla Firefox, en su versión vigente y hasta dos versiones anteriores.
- Interfaz basada en estándares web abiertos (HTML5, CSS3 y JavaScript), sin plugins que requieran instalación local.
- Diseño adaptable a resoluciones de escritorio y laptops institucionales (mínimo 1366×768 píxeles).

### Lado del servidor (RNF 16)

- **Plataforma:** desarrollo en Java 21 con Maven como gestor de dependencias (ver `pom.xml`), ejecutable en Linux (Ubuntu Server, Red Hat) y Windows Server.
- **Base de datos:** acceso mediante capas de abstracción estándar (JDBC/JPA), de modo que el esquema pueda migrarse entre motores relacionales compatibles (p. ej. MySQL o MariaDB) sin reescribir la lógica.
- **Configuración:** credenciales, rutas y llaves se manejarán mediante variables de entorno, separadas del código.
- **Despliegue:** la aplicación deberá poder empaquetarse (p. ej. en un contenedor Docker) para trasladarla entre servidores de la Fiscalía con reconfiguración mínima.

## 3.3.8 Requisitos legales (RNF 17)

El sistema deberá considerar las disposiciones del Aviso de Privacidad, el Reglamento del Servicio Profesional de Carrera y el Reglamento Interior de la Fiscalía General del Estado de Yucatán en lo que resulte aplicable al proceso de evaluación (ver RE 20).
