# Uso del patrón MVC (tercera entrega)

El sistema se implementó con **Spring Boot 3** (Java 21, Maven) siguiendo el patrón **Modelo–Vista–Controlador**, con una capa adicional de **acceso a datos** y una base de datos **MySQL**.

```mermaid
flowchart LR
    U(["👤 Usuario"]) -->|"GET/POST /login"| V
    subgraph Vista["Vista"]
        V["vista.UsuarioVista<br/>templates/login.html"]
    end
    subgraph Controlador["Controlador"]
        C1["UsuarioControlador"]
        C2["EvaluacionControlador"]
        C3["PeriodoEvaluacionControlador"]
        C4["ReporteControlador"]
    end
    subgraph Modelo["Modelo (entidades JPA)"]
        M["Usuario · Administrador · Evaluacion<br/>PeriodoEvaluacion · Indicador · Respuesta · Reporte"]
    end
    subgraph Datos["Acceso a datos"]
        R["repositorio.*Repository<br/>(Spring Data JPA)"]
    end
    DB[("MySQL<br/>sedfgey")]
    V -->|valida datos| C1
    C1 & C2 & C3 & C4 -.->|reglas sobre| M
    R -->|persiste| M
    R <--> DB
```

| Capa | Paquete / archivo | Contenido | Estado |
| :--- | :--- | :--- | :--- |
| **Modelo** | [`src/main/java/modelo`](../../src/main/java/modelo) | 7 entidades JPA (`@Entity`) con atributos, getters y setters. | ✅ |
| **Vista** | [`src/main/java/vista/UsuarioVista.java`](../../src/main/java/vista/UsuarioVista.java), [`templates/login.html`](../../src/main/resources/templates/login.html) | Pantalla de inicio de sesión con mensajes de error. | ✅ inicio de sesión; ⏳ demás pantallas |
| **Controlador** | [`src/main/java/controlador`](../../src/main/java/controlador) | Validaciones de RF 01 – RF 07: formatos, roles, antigüedad, periodo, asignación, envío único, datos de gráficas. | ✅ |
| **Acceso a datos** | [`src/main/java/repositorio`](../../src/main/java/repositorio) | 6 interfaces `JpaRepository` con consultas por RFC, código, rol, área, etc. | ✅ |
| **Base de datos** | [`esquema-de-bd.sql`](esquema-de-bd.sql), [`application.properties`](../../src/main/resources/application.properties) | 6 tablas con llaves foráneas; conexión a `jdbc:mysql://localhost:3306/sedfgey`. | ✅ |

## Cómo ejecutar

1. Crear la base de datos con [`esquema-de-bd.sql`](esquema-de-bd.sql) en MySQL.
2. Ajustar usuario y contraseña en `src/main/resources/application.properties`.
3. Ejecutar `mvn spring-boot:run` y abrir `http://localhost:8080/login`.
4. Ejecutar las pruebas con `mvn test` (no requieren base de datos).

## Correcciones realizadas en esta revisión

| Problema | Corrección |
| :--- | :--- |
| `UsuarioVista.java` estaba en `src/main/Vista`, fuera de `src/main/java`, por lo que **Maven no la compilaba** y la capa Vista no formaba parte de la aplicación. | Se movió a `src/main/java/vista/UsuarioVista.java` (coincide con su `package vista`). |
| `LoginController` y `UsuarioVista` atendían la misma ruta `GET /login`; al compilar ambas, Spring falla por mapeo ambiguo. | Se eliminó `LoginController`; `UsuarioVista` atiende `GET /` y `GET/POST /login`. |
| El formulario de `login.html` no tenía `method`, `action` ni `name` en los campos, por lo que nunca llegaba a `procesarLogin()`. | Se agregaron `method="post"`, `th:action="@{/login}"`, `name="rfc"`, `name="contrasena"` y los mensajes `error` / `mensaje`. |
| `application.properties` apuntaba a `fiscalia_db`, pero el script crea `sedfgey`. | Se cambió la URL a `sedfgey`. |
