# Uso del patrón MVC (segunda entrega)

El sistema se organiza con el patrón **Modelo–Vista–Controlador**. En esta entrega el uso del patrón es **parcial**: se implementó la capa **Modelo** y se definió la estructura de paquetes para las demás capas.

```mermaid
flowchart LR
    V["Vista<br/>(pantallas web)<br/><i>planeada</i>"] -->|acciones del usuario| C["Controlador<br/>(validaciones y flujo)<br/><i>planeado</i>"]
    C -->|crea y actualiza| M["Modelo<br/>src/main/java/modelo<br/><b>implementado</b>"]
    M -->|datos| C
    C -->|datos para mostrar| V
```

| Capa | Paquete | Estado en la 2ª entrega | Contenido |
| :--- | :--- | :--- | :--- |
| **Modelo** | [`src/main/java/modelo`](../../src/main/java/modelo) | ✅ Implementado | 7 clases del [diagrama de clases](diagrama-de-clases.md): `Usuario`, `Administrador`, `Evaluacion`, `PeriodoEvaluacion`, `Indicador`, `Respuesta`, `Reporte`, con sus atributos y métodos. |
| **Controlador** | `src/main/java/controlador` | ⏳ Planeado | Validaciones de RF 01 – RF 05: formatos de código y RFC, antigüedad, periodo de 30 días, bloqueo tras el envío. |
| **Vista** | `src/main/java/vista` + plantillas HTML | ⏳ Planeado | Pantallas de inicio de sesión, evaluación, autoevaluación y resultados. |
| **Acceso a datos** | `src/main/java/repositorio` | ⏳ Planeado | Persistencia en base de datos (RF 06). |

El proyecto se construye con **Java 21 y Maven** ([`pom.xml`](../../pom.xml)). Los controladores, las vistas y el acceso a datos se implementan en la tercera entrega.
