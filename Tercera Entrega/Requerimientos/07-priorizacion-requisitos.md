# Priorización de requisitos (versión final)

Priorización basada en la técnica **MoSCoW**, considerando la **importancia** del requisito para el objetivo del producto y sus **dependencias** (qué debe existir antes para que funcione):

* 🟢 **Must have:** núcleo operativo; sin ellos el sistema no funciona.
* 🟡 **Should have:** necesarios para el flujo normal, pero dependen del núcleo.
* 🔴 **Could have:** secundarios; pueden implementarse en fases posteriores.

---

## Requisitos funcionales

| Prioridad | Requisito | Depende de | Justificación |
| :---: | :--- | :--- | :--- |
| 🟢 Must | **RF 02:** Autenticación y control de acceso | — | Es la base de todo el sistema. Sin autenticación y roles, ningún módulo es seguro. |
| 🟢 Must | **RF 01:** Registro y administración de usuarios | RF 02 | Se necesitan usuarios registrados con rol antes de aplicar cualquier evaluación. |
| 🟢 Must | **RF 03:** Aplicación de evaluación de desempeño | RF 01, RF 02 | Es el objetivo central del software. |
| 🟢 Must | **RF 06:** Almacenamiento de respuestas e historial | RF 03 | Garantiza que la información no se pierda y mantenga su integridad. |
| 🟡 Should | **RF 04:** Aplicación de autoevaluación | RF 02, RF 06 | Complementa la evaluación principal y reutiliza su lógica. |
| 🟡 Should | **RF 05:** Control del periodo de evaluación | RF 03 | Importante para la operación, aunque al inicio podría controlarse de forma manual. |
| 🟡 Should | **RF 07:** Consulta de resultados | RF 06 | Clave para la toma de decisiones, pero requiere evaluaciones concluidas. |
| 🔴 Could | **RF 08:** Generación, exportación e impresión de reportes | RF 07 | Los datos ya se consultan en pantalla; PDF y Excel pueden dejarse para después. |
| 🔴 Could | **RF 09:** Recuperación de credenciales | RF 02 | En una primera versión el administrador puede restablecer contraseñas manualmente. |

## Requisitos no funcionales

| Prioridad | RNF | Justificación |
| :---: | :--- | :--- |
| 🟢 Must | RNF 03, RNF 04, RNF 06 | Seguridad e integridad: la información es confidencial y regulada. |
| 🟡 Should | RNF 01, RNF 05, RNF 07, RNF 08, RNF 10 | Necesarios para una buena operación durante el periodo de evaluación. |
| 🔴 Could | RNF 02, RNF 09, RNF 11 | Dependen de la infraestructura de la Fiscalía; se verifican al desplegar. |

---

## Fases de implementación

1. **Fase 1 (Producto mínimo viable):** RF 01, RF 02, RF 03, RF 06 + RNF de seguridad e integridad.
2. **Fase 2 (Operación completa):** RF 04, RF 05 y RF 07.
3. **Fase 3 (Optimización y cierre):** RF 08 y RF 09.

## Relación con lo implementado

La implementación de la tercera entrega siguió esta priorización: las validaciones de los requisitos **Must** y **Should** (RF 01 – RF 05 y RF 07) están en los controladores, y la persistencia (RF 06) en los repositorios JPA. Los requisitos **Could** (RF 08 y RF 09) quedaron modelados en las clases `Reporte` y `Usuario`, sin pantalla. El detalle está en la [tabla de trazabilidad](../Diseño/Verificación/trazabilidad.md).
