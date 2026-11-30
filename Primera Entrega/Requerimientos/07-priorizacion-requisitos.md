# Priorización de requisitos

## Método utilizado

Se combinaron dos técnicas:

1. **Matriz importancia–factibilidad:** cada requisito funcional se calificó del 1 al 5 en:
   - **Importancia (I):** valor para el cliente y para el objetivo del producto (5 = sin él el sistema no cumple su propósito).
   - **Factibilidad (F):** facilidad de implementarlo con los conocimientos, tiempo y tecnología del equipo (5 = muy factible).
   - **Puntaje = I × F** (máximo 25).
2. **MoSCoW:** con base en el puntaje, en las dependencias entre requisitos y en la prioridad que el cliente asignó a cada RE (Alta/Esencial, Media/Deseado, Baja/Opcional en [03-requisitos-especificos.md](03-requisitos-especificos.md)), cada RF se clasificó como:
   - **Must have (Debe):** núcleo sin el cual el sistema no funciona.
   - **Should have (Debería):** necesario para la operación completa, pero depende del núcleo.
   - **Could have (Podría):** deseable; puede posponerse si falta tiempo.
   - **Won't have (No en esta versión):** fuera del alcance inicial.

## Análisis de requisitos funcionales

| RF | Requisito | RE relacionados | Prioridad del cliente | I | F | I × F | MoSCoW | Justificación |
|---|---|---|---|:-:|:-:|:-:|---|---|
| RF 02 | Autenticación y control de acceso | RE 03, RE 04 | Alta | 5 | 5 | 25 | **Must** | Base de todo el sistema; sin roles no se protege ningún módulo. Técnica conocida por el equipo. |
| RF 01 | Registro y administración de usuarios | RE 01, RE 02, RE 05, RE 18 | Alta | 5 | 5 | 25 | **Must** | Sin usuarios registrados no se puede evaluar a nadie. CRUD sencillo. |
| RF 03 | Aplicación de evaluación de desempeño | RE 06, RE 08 | Alta | 5 | 4 | 20 | **Must** | Razón de ser del producto. La asignación jerárquica añade complejidad. |
| RF 07 | Almacenamiento de respuestas e historial | RE 12, RE 16 | Alta | 5 | 4 | 20 | **Must** | Sin persistencia confiable las evaluaciones no tienen valor. |
| RF 04 | Aplicación de autoevaluación | RE 07 | Alta | 4 | 5 | 20 | **Must** | Parte del proceso institucional; reutiliza la lógica de RF 03. |
| RF 12 | Mensajes de error y validaciones | RE 18, RE 19 | Alta | 4 | 5 | 20 | **Must** | Evita datos inválidos desde el inicio; bajo costo. |
| RF 05 | Validación de antigüedad | RE 09 | Alta | 4 | 5 | 20 | **Should** | Regla institucional simple (fecha de ingreso ≥ 6 meses); depende de RF 01. |
| RF 06 | Control del periodo de evaluación | RE 10, RE 11 | Media | 4 | 4 | 16 | **Should** | Necesario para operar, aunque al inicio el periodo podría controlarse manualmente. |
| RF 08 | Consulta de resultados | RE 13, RE 14, RE 15, RE 17 | Media / Baja | 5 | 3 | 15 | **Should** | Clave para la Directora, pero requiere evaluaciones concluidas. Gráficas y comparativos aumentan la complejidad. |
| RF 09 | Generación de reportes | RE 13, RE 14 | Media | 3 | 3 | 9 | **Could** | Los resultados ya se ven en pantalla (RF 08); PDF/Excel requieren librerías adicionales. |
| RF 10 | Impresión y exportación | RE 13, RE 17 | Media | 3 | 3 | 9 | **Could** | Complemento de RF 09. |
| RF 11 | Recuperación de credenciales | RE 03, RE 19 | — | 2 | 3 | 6 | **Could** | En una primera versión el administrador puede restablecer contraseñas manualmente. |
| — | Notificaciones, nuevos roles, integración con otros sistemas | — | — | 2 | 2 | 4 | **Won't** | Registradas como evolución previsible, fuera del alcance inicial. |

### Matriz importancia–factibilidad

```mermaid
quadrantChart
    title Importancia vs. factibilidad de los RF
    x-axis Baja factibilidad --> Alta factibilidad
    y-axis Baja importancia --> Alta importancia
    quadrant-1 Hacer primero
    quadrant-2 Planear con cuidado
    quadrant-3 Posponer
    quadrant-4 Ganancias rápidas
    RF01: [0.92, 0.95]
    RF02: [0.95, 0.92]
    RF03: [0.75, 0.9]
    RF04: [0.9, 0.75]
    RF05: [0.88, 0.7]
    RF06: [0.72, 0.68]
    RF07: [0.7, 0.88]
    RF08: [0.5, 0.9]
    RF09: [0.48, 0.55]
    RF10: [0.52, 0.52]
    RF11: [0.55, 0.3]
    RF12: [0.85, 0.72]
```

## Priorización de requisitos no funcionales

| Prioridad | RNF | Justificación |
|---|---|---|
| **Must** | RNF 04, RNF 05, RNF 06 (Seguridad), RNF 08 (Integridad), RNF 17 (Legal) | La información es confidencial y está regulada; un fallo aquí invalida el sistema. |
| **Should** | RNF 01, RNF 02 (Rendimiento), RNF 10, RNF 11 (Disponibilidad), RNF 12, RNF 13 (Usabilidad), RNF 14 (Mantenibilidad) | Necesarios para una buena operación durante el periodo de evaluación. |
| **Could** | RNF 03 (Concurrencia ≥ 100), RNF 07, RNF 09, RNF 15, RNF 16 | Dependen de la infraestructura de la Fiscalía; se verificarán al desplegar. |

## Fases de implementación propuestas

1. **Fase 1 – Producto mínimo viable:** RF 01, RF 02, RF 03, RF 04, RF 07, RF 12 + RNF de seguridad e integridad.
2. **Fase 2 – Operación completa:** RF 05, RF 06, RF 08.
3. **Fase 3 – Optimización:** RF 09, RF 10, RF 11.
