package controlador;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

/** Verificación de RF 07 (consulta de resultados), RF 08 (reportes) y RNF 03. */
class ReporteControladorTest {

    private final ReporteControlador controlador = new ReporteControlador();
    private static final String DIRECTORA = "Directora de Administración";

    @Test
    @DisplayName("RF 07 / RNF 03: solo la Directora consulta resultados")
    void accesoResultados() {
        assertTrue(controlador.validarAccesoResultados(DIRECTORA));
        assertFalse(controlador.validarAccesoResultados("Jefe de área"));
        assertTrue(controlador.validarConsultaResultados("R-01", DIRECTORA));
        assertFalse(controlador.validarConsultaResultados("", DIRECTORA));
    }

    @Test
    @DisplayName("RF 07: las gráficas solo usan datos numéricos válidos")
    void datosGrafica() {
        assertTrue(controlador.validarDatosGrafica(new double[] {4.5, 3.0, 5.0}));
        assertFalse(controlador.validarDatosGrafica(new double[] {4.5, -1.0}));
        assertFalse(controlador.validarDatosGrafica(new double[] {Double.NaN}));
        assertFalse(controlador.validarDatosGrafica(new double[] {}));
    }

    @Test
    @DisplayName("RF 07: comparación evaluación vs. autoevaluación")
    void comparacion() {
        assertTrue(controlador.validarComparacion(4.2, 3.8));
        assertFalse(controlador.validarComparacion(4.2, Double.NaN));
    }

    @Test
    @DisplayName("RF 06 / RF 07: el historial solo lo consulta la Directora")
    void historial() {
        assertTrue(controlador.validarResultadoHistorico("R-2025", DIRECTORA));
        assertFalse(controlador.validarResultadoHistorico("R-2025", "Servidor público"));
    }
}
