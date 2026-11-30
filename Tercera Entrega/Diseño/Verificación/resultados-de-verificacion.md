# Resultados de la verificación

## 1. Pruebas automatizadas (método formal)

Las pruebas están en [`src/test/java`](../../../src/test/java) y se ejecutan con:

```bash
mvn test
```

**Entorno:** Apache Maven 3.9.11, Java 21, JUnit 5 (incluido en `spring-boot-starter-test`). No requieren base de datos.

**Resultado:** `Tests run: 21, Failures: 0, Errors: 0, Skipped: 0` — **BUILD SUCCESS**.

| Clase de prueba | Requisitos | Casos | Resultado |
| :--- | :--- | :---: | :---: |
| `controlador.UsuarioControladorTest` | RF 01, RF 02, RNF 03 | 6 | ✅ 6/6 |
| `controlador.EvaluacionControladorTest` | RF 03, RF 04, RNF 04 | 5 | ✅ 5/5 |
| `controlador.PeriodoEvaluacionControladorTest` | RF 05 | 3 | ✅ 3/3 |
| `controlador.ReporteControladorTest` | RF 06, RF 07, RNF 03 | 4 | ✅ 4/4 |
| `vista.UsuarioVistaTest` | RF 02 | 3 | ✅ 3/3 |
| **Total** | | **21** | **✅ 21/21** |

### Detalle de los casos

| Prueba | Qué comprueba |
| :--- | :--- |
| `codigoEmpleadoNumerico` | El código de empleado acepta solo dígitos (RF 01). |
| `rfcSinHomoclave` | El RFC sin homoclave es alfanumérico de 9 o 10 caracteres (RF 01). |
| `datosRegistroCompletos` | El registro rechaza campos obligatorios vacíos (RF 01). |
| `credencialesObligatorias` | Usuario y contraseña son obligatorios (RF 02). |
| `accesoPorRol` | Solo la Directora administra usuarios y consulta resultados (RF 02, RNF 03). |
| `modificarEliminar` | Modificar o eliminar exige rol de Directora e id válido (RF 01). |
| `asignacionJerarquica` | Solo se evalúa a personal asignado y distinto del evaluador (RF 03). |
| `autoevaluacionPropia` | La autoevaluación es solo de la propia persona (RF 04). |
| `antiguedadMinima` | Solo participa personal con ≥ 6 meses (RF 03, RF 04). |
| `evaluacionUnicaYBloqueada` | Una evaluación por asignación y sin cambios tras el envío (RF 03, RNF 04). |
| `envioCompleto` | No se envía con indicadores vacíos ni dos veces (RF 03). |
| `periodoMaximo30Dias` | El periodo admite 30 días y rechaza 31 (RF 05). |
| `finAnteriorAInicio` | Rechaza fechas invertidas o vacías (RF 05). |
| `fechaDentroDelPeriodo` | Solo se evalúa dentro del periodo vigente (RF 05). |
| `accesoResultados` | Solo la Directora consulta resultados (RF 07, RNF 03). |
| `datosGrafica` | Las gráficas rechazan valores negativos, NaN o vacíos (RF 07). |
| `comparacion` | La comparación evaluación vs. autoevaluación exige valores válidos (RF 07). |
| `historial` | Solo la Directora consulta el historial (RF 06, RF 07). |
| `muestraLogin` | La vista de inicio de sesión usa la plantilla `login` (RF 02). |
| `rfcInvalido` | Un RFC inválido muestra un mensaje de error (RF 02). |
| `contrasenaVacia` | Una contraseña vacía muestra un mensaje de error (RF 02). |

## 2. Revisiones (método informal)

| Revisión | Resultado |
| :--- | :--- |
| Compilación con `mvn compile` | ✅ Compila. Se detectó que `UsuarioVista.java` no se compilaba por estar fuera de `src/main/java`; se corrigió (ver [uso de MVC](../uso-de-mvc.md#correcciones-realizadas-en-esta-revisión)). |
| Esquema de base de datos vs. diagrama de clases | ✅ Las 6 tablas corresponden a las clases del diagrama v2, con relaciones emisor/receptor y ponderación. |
| Modelo Java vs. diagrama de clases v2 | 🟨 Faltan `DirectoraAdministracion`, `ServidorPublico`, emisor/receptor en `Evaluacion` y `ponderacion` en `Indicador` (ver [diferencias](../diagrama-de-clases.md#diferencias-con-el-código-entregado)). |
| Roles en código vs. base de datos | 🟨 Los controladores comparan `tipoUsuario` con `"Directora de Administración"`, mientras que el esquema SQL admite `directora_administracion`. Deben unificarse antes de conectar el inicio de sesión con la base de datos. |

## 3. Incumplimientos registrados para corrección

1. Comparar el RFC y la contraseña con la base de datos en `UsuarioVista.procesarLogin()` (RF 02).
2. Guardar la contraseña cifrada (RNF 04).
3. Unificar los valores de `tipoUsuario` entre controladores y esquema SQL.
4. Implementar los reportes PDF / Excel (RF 08) y la recuperación de credenciales (RF 09).
5. Ejecutar las pruebas de RNF 01, 02, 05, 06, 08, 09 y 11 con el sistema desplegado.
