package controlador;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

/** Verificación de RF 03 (evaluación), RF 04 (autoevaluación) y RNF 04 (integridad). */
class EvaluacionControladorTest {

    private final EvaluacionControlador controlador = new EvaluacionControlador();

    @Test
    @DisplayName("RF 03: el evaluador solo evalúa a personal asignado distinto de él mismo")
    void asignacionJerarquica() {
        assertTrue(controlador.validarAsignacion("100", "200", true));
        assertFalse(controlador.validarAsignacion("100", "200", false));
        assertFalse(controlador.validarAsignacion("100", "100", true));
    }

    @Test
    @DisplayName("RF 04: la autoevaluación solo la realiza el propio servidor público")
    void autoevaluacionPropia() {
        assertTrue(controlador.validarAutoEvaluacion("200", "200"));
        assertFalse(controlador.validarAutoEvaluacion("200", "300"));
    }

    @Test
    @DisplayName("RF 03 / RF 04: solo participa personal con antigüedad mínima de 6 meses")
    void antiguedadMinima() {
        assertTrue(controlador.validarAntiguedad(6));
        assertTrue(controlador.validarAntiguedad(24));
        assertFalse(controlador.validarAntiguedad(5));
    }

    @Test
    @DisplayName("RF 03 / RNF 04: una evaluación por asignación y bloqueo tras el envío")
    void evaluacionUnicaYBloqueada() {
        assertTrue(controlador.validarEvaluacionUnica(false));
        assertFalse(controlador.validarEvaluacionUnica(true));
        assertTrue(controlador.validarModificacion(false));
        assertFalse(controlador.validarModificacion(true));
    }

    @Test
    @DisplayName("RF 03: no se envía con indicadores sin responder ni dos veces")
    void envioCompleto() {
        assertTrue(controlador.validarEnvio(new String[] {"4", "5", "3"}, false));
        assertFalse(controlador.validarEnvio(new String[] {"4", "", "3"}, false));
        assertFalse(controlador.validarEnvio(new String[] {"4", "5", "3"}, true));
        assertFalse(controlador.validarEnvio(new String[] {}, false));
    }
}
