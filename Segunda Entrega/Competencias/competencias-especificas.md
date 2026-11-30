# Competencias específicas

Relación de las competencias de egreso de la Licenciatura en Ingeniería de Software con el desarrollo del SEDFGEY.

El presente documento describe cómo se vinculan las **4 competencias de egreso** de la Licenciatura en Ingeniería de Software con el desarrollo, gestión y enfoque de nuestro proyecto del **Sistema de Evaluación del Desempeño de la Fiscalía General del Estado de Yucatán (SEDFGEY)**.

## Resumen de las 4 Competencias de Egreso

* **1. Desarrollo de Software:** Consiste en desarrollar productos de software de calidad (de pequeña a gran escala) aplicando técnicas, herramientas, métodos y procedimientos mediante un enfoque sistemático, disciplinado y cuantificable.
* **2. Mantenimiento de Software:** Se enfoca en mantener productos de software heredados en diferentes dominios de aplicación, optimizando los recursos humanos, materiales, económicos y de tiempo, y atendiendo las necesidades de la organización.
* **3. Administración de los Procesos de Software:** Implica administrar los procesos de desarrollo, mantenimiento, calidad y configuración del software mediante un enfoque sistemático, disciplinado y cuantificable, optimizando recursos y con apego a la ética profesional.
* **4. Innovación en Ingeniería de Software:** Trata sobre elaborar propuestas de mejora en el desarrollo, mantenimiento y administración de los procesos de software utilizando fundamentos matemáticos, ingenieriles, de las ciencias computacionales y de la propia disciplina.

## Relación con el Proyecto

| Competencia de Egreso | Aplicación en el Proyecto | Enfoque |
| :--- | :--- | :--- |
| **1. Desarrollo de Software** | El sistema se está construyendo desde cero utilizando **Java 21 y Maven** como una aplicación web independiente; en esta entrega se modelaron las clases en UML y se implementó el paquete `modelo` orientada a la FGE de Yucatán, estructurando la lógica para gestionar el registro de usuarios, validaciones numéricas de códigos de empleado y RFCs sin homoclave. | Se contempla la creación de un producto de software confiable que soporta múltiples niveles de acceso y permite a los directores de área evaluar a jefes de área, a estos últimos evaluar al personal administrativo y operativo, y a los servidores públicos realizar su autoevaluación de forma sistemática y disciplinada. |
| **2. Mantenimiento de Software** | Dado que opera bajo normativas institucionales específicas (como el Reglamento del Servicio Profesional de Carrera y restricciones de red interna), los cambios y reglas de negocio tienden a ser estables y controlados. | Se construye una base limpia y modular en Java para que futuras modificaciones en los formularios, periodos de evaluación de 30 días o criterios institucionales se implementen optimizando el tiempo y sin desestabilizar la operación de la dependencia. |
| **3. Administración de los Procesos de Software** | Para coordinar al equipo de **6 integrantes**, se implementó una estrategia de trabajo basada en un **tablero de GitHub Projects** con un issue por tarea, asegurando una distribución equitativa de tareas y aportaciones similares entre todos. | Se aplican rigurosamente buenas prácticas de control de versiones (uso de ramas y Pull Requests orientados a la *Segunda Entrega*), optimizando los recursos del equipo con total apego a la ética profesional y al manejo confidencial de la información conforme al Aviso de Privacidad. |
| **4. Innovación en Ingeniería de Software** | Al arrancar la codificación oficial en esta **Segunda Entrega**, la innovación radica en transformar un proceso de evaluación tradicional en una herramienta digital estructurada y centralizada para la institución. | Se emplean fundamentos de las ciencias computacionales y de la ingeniería de software para proponer una solución tecnológica amigable que apoya el seguimiento del desempeño laboral en relación con los objetivos de la Fiscalía, facilitando su transición digital. |