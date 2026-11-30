# Diagramas de secuencia

Complementan la especificación de los requisitos funcionales mostrando cómo colaboran las clases del [diagrama de clases](diagrama-de-clases.md).

## RF 02 — Inicio de sesión y control de acceso

```mermaid
sequenceDiagram
    actor U as Servidor público
    participant V as Pantalla de inicio de sesión
    participant S as Sistema
    participant US as Usuario
    U->>V: Captura usuario y contraseña
    V->>V: Validar campos obligatorios (RF 12)
    alt Campos vacíos
        V-->>U: "Captura usuario y contraseña"
    else Campos completos
        V->>S: iniciarSesion(usuario, contrasena)
        S->>US: Buscar usuario y comparar contrasenaHash
        alt Credenciales válidas
            US-->>S: tipoUsuario
            S-->>V: Opciones según el rol
            V-->>U: Página principal
        else Credenciales inválidas
            S-->>V: Error de autenticación
            V-->>U: "Usuario o contraseña incorrectos"
        end
    end
```

## RF 03 — Evaluación de desempeño

```mermaid
sequenceDiagram
    actor J as Jefe de área
    participant S as Sistema
    participant P as PeriodoEvaluacion
    participant US as Usuario
    participant E as Evaluacion
    participant R as Respuesta
    J->>S: Abrir "Evaluaciones"
    S->>P: estaVigente()
    alt Periodo no vigente
        P-->>S: false
        S-->>J: "El periodo de evaluación no está activo"
    else Periodo vigente
        S->>US: obtenerEvaluacionesAsignadas()
        US->>US: cumpleAntiguedad() de cada evaluado
        US-->>S: Personal asignado elegible
        S-->>J: Lista de evaluados
        J->>S: Responder indicadores y enviar
        S->>E: estaBloqueada()
        alt Ya enviada
            E-->>S: true
            S-->>J: "Esta evaluación ya fue enviada"
        else Pendiente
            loop Por cada indicador
                S->>R: validar() y guardar
            end
            S->>E: enviar()
            E-->>S: estado = ENVIADA
            S-->>J: Confirmación de registro
        end
    end
```
