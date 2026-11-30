# Requisitos no funcionales (versión final)

Los **requisitos no funcionales (RNF)** definen los atributos de calidad y las restricciones técnicas del sistema para el proceso de evaluaciones y autoevaluaciones de la **Fiscalía General del Estado de Yucatán (FGE)**. Cada RNF tiene un identificador, una categoría (ISO/IEC 25010) y una **métrica** que permite verificarlo. El procedimiento para verificar cada uno está en el [plan de verificación](../Diseño/Verificación/plan-de-verificacion.md).

| ID | Categoría | Criterio | Descripción | Métrica de verificación |
| :--- | :--- | :--- | :--- | :--- |
| **RNF 01** | Rendimiento | Tiempos de respuesta | Autenticación, navegación y guardado rápidos; consultas y reportes en tiempos acotados. | ≤ 3 s autenticación, navegación y guardado; ≤ 5 s consultas; ≤ 10 s reportes PDF/Excel. |
| **RNF 02** | Rendimiento | Concurrencia | Soporte de acceso simultáneo de los servidores públicos evaluados. | ≥ 100 usuarios simultáneos sin superar los tiempos de RNF 01. |
| **RNF 03** | Seguridad | Control de acceso | Autenticación con credenciales y roles (Directora: gestión y resultados; demás usuarios: solo sus evaluaciones). | 100 % de los accesos sin permiso son rechazados. |
| **RNF 04** | Seguridad | Integridad y normativa | Validación de datos, bloqueo de cambios tras el envío, respaldos y cumplimiento del Aviso de Privacidad y reglamentos. | 0 evaluaciones enviadas modificadas; contraseñas almacenadas cifradas. |
| **RNF 05** | Usabilidad | Interfaz intuitiva | Pantallas claras, accesibles y alineadas a la identidad gráfica institucional. | Un usuario sin capacitación completa su autoevaluación en ≤ 10 min. |
| **RNF 06** | Fiabilidad | Tolerancia a fallos | Conservación de datos y prevención de duplicados o pérdidas ante fallas de red o del sistema. | 0 registros perdidos o duplicados en pruebas de interrupción. |
| **RNF 07** | Fiabilidad | Historial | Preservación y disponibilidad del registro histórico de evaluaciones. | 100 % de los procesos anteriores consultables. |
| **RNF 08** | Disponibilidad | Tiempo en servicio | Disponibilidad durante el periodo de evaluación; mantenimientos fuera de horario. | ≥ 99 % del horario laboral durante el periodo. |
| **RNF 09** | Disponibilidad | Recuperación | Restablecimiento del servicio ante fallos internos. | ≤ 30 minutos. |
| **RNF 10** | Mantenibilidad | Modularidad y gestión de mantenimiento | Arquitectura MVC; mantenimiento técnico a cargo de desarrollo y tareas operativas a cargo del administrador. | Código separado en paquetes Modelo, Vista y Controlador; corrección de fallos críticos en ≤ 24 h. |
| **RNF 11** | Portabilidad | Compatibilidad | Arquitectura web multinavegador y compatible con la infraestructura de servidores de la Fiscalía, incluida la exportación a PDF y Excel. | Funciona en Chrome, Edge y Firefox (versión vigente y 2 anteriores). |
